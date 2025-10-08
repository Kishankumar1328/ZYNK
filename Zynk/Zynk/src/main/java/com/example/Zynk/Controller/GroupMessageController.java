package com.example.Zynk.Controller;

import com.example.Zynk.DAO.ChatRoomDAO;
import com.example.Zynk.DAO.ChatRoomMemberDAO;
import com.example.Zynk.DAO.GroupMessageDAO;
import com.example.Zynk.DAO.UserDAO;
import com.example.Zynk.Entity.ChatRoom;
import com.example.Zynk.Entity.ChatRoomMember;
import com.example.Zynk.Entity.GroupMessage;
import com.example.Zynk.Entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/group-messages")
public class GroupMessageController {

    @Autowired
    private GroupMessageDAO groupMessageDAO;

    @Autowired
    private ChatRoomDAO chatRoomDAO;

    @Autowired
    private UserDAO userDAO;

    @Autowired
    private ChatRoomMemberDAO chatRoomMemberDAO;

    // Send a message to a group chat
    @PostMapping("/send")
    public ResponseEntity<?> sendGroupMessage(@RequestParam Long chatRoomId,
                                              @RequestParam Long senderId,
                                              @RequestParam String content) {
        try {
            // Validate chatroom exists
            ChatRoom chatRoom = chatRoomDAO.findById(chatRoomId)
                    .orElseThrow(() -> new RuntimeException("ChatRoom not found"));

            // Validate sender exists
            User sender = userDAO.findById(senderId)
                    .orElseThrow(() -> new RuntimeException("Sender not found"));

            // Check if sender is a member of the chatroom
            Optional<ChatRoomMember> membership = chatRoomMemberDAO.findByChatRoomAndUser(chatRoom, sender);
            if (membership.isEmpty()) {
                return ResponseEntity.badRequest().body("User is not a member of this chatroom");
            }

            // Create and save the group message
            GroupMessage groupMessage = new GroupMessage(chatRoom, sender, content);
            GroupMessage savedMessage = groupMessageDAO.save(groupMessage);

            return ResponseEntity.ok(savedMessage);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error sending message: " + e.getMessage());
        }
    }

    // Get all messages in a chatroom
    @GetMapping("/chatroom/{chatRoomId}")
    public ResponseEntity<?> getMessagesByChatRoom(@PathVariable Long chatRoomId) {
        try {
            ChatRoom chatRoom = chatRoomDAO.findById(chatRoomId)
                    .orElseThrow(() -> new RuntimeException("ChatRoom not found"));

            List<GroupMessage> messages = groupMessageDAO.findByChatRoomOrderByTimestampAsc(chatRoom);
            return ResponseEntity.ok(messages);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error retrieving messages: " + e.getMessage());
        }
    }

    // Get recent messages in a chatroom (with pagination)
    @GetMapping("/chatroom/{chatRoomId}/recent")
    public ResponseEntity<?> getRecentMessages(@PathVariable Long chatRoomId,
                                               @RequestParam(defaultValue = "50") int limit) {
        try {
            ChatRoom chatRoom = chatRoomDAO.findById(chatRoomId)
                    .orElseThrow(() -> new RuntimeException("ChatRoom not found"));

            Pageable pageable = PageRequest.of(0, limit);
            List<GroupMessage> messages = groupMessageDAO.findRecentMessagesByChatRoom(chatRoom);

            // Limit the results manually since we're using a custom query
            List<GroupMessage> limitedMessages = messages.size() > limit ?
                    messages.subList(0, limit) : messages;

            return ResponseEntity.ok(limitedMessages);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error retrieving recent messages: " + e.getMessage());
        }
    }

    // Get messages after a specific timestamp
    @GetMapping("/chatroom/{chatRoomId}/since")
    public ResponseEntity<?> getMessagesSince(@PathVariable Long chatRoomId,
                                              @RequestParam String timestamp) {
        try {
            ChatRoom chatRoom = chatRoomDAO.findById(chatRoomId)
                    .orElseThrow(() -> new RuntimeException("ChatRoom not found"));

            LocalDateTime since = LocalDateTime.parse(timestamp);
            List<GroupMessage> messages = groupMessageDAO.findByChatRoomAndTimestampAfter(chatRoom, since);

            return ResponseEntity.ok(messages);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error retrieving messages: " + e.getMessage());
        }
    }

    // Search messages in a chatroom
    @GetMapping("/chatroom/{chatRoomId}/search")
    public ResponseEntity<?> searchMessages(@PathVariable Long chatRoomId,
                                            @RequestParam String query) {
        try {
            ChatRoom chatRoom = chatRoomDAO.findById(chatRoomId)
                    .orElseThrow(() -> new RuntimeException("ChatRoom not found"));

            List<GroupMessage> messages = groupMessageDAO
                    .findByChatRoomAndContentContainingIgnoreCase(chatRoom, query);

            return ResponseEntity.ok(messages);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error searching messages: " + e.getMessage());
        }
    }

    // Get message count for a chatroom
    @GetMapping("/chatroom/{chatRoomId}/count")
    public ResponseEntity<?> getMessageCount(@PathVariable Long chatRoomId) {
        try {
            ChatRoom chatRoom = chatRoomDAO.findById(chatRoomId)
                    .orElseThrow(() -> new RuntimeException("ChatRoom not found"));

            long count = groupMessageDAO.countByChatRoom(chatRoom);
            return ResponseEntity.ok(count);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error getting message count: " + e.getMessage());
        }
    }

    // Get all messages sent by a specific user
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getMessagesByUser(@PathVariable Long userId) {
        try {
            User user = userDAO.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            List<GroupMessage> messages = groupMessageDAO.findBySender(user);
            return ResponseEntity.ok(messages);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error retrieving user messages: " + e.getMessage());
        }
    }

    // Delete a message (only by sender or chatroom creator)
    @DeleteMapping("/{messageId}")
    public ResponseEntity<?> deleteMessage(@PathVariable Long messageId,
                                           @RequestParam Long userId) {
        try {
            GroupMessage message = groupMessageDAO.findById(messageId)
                    .orElseThrow(() -> new RuntimeException("Message not found"));

            User user = userDAO.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            // Check if user is the sender or the chatroom creator
            boolean canDelete = message.getSender().getId().equals(userId) ||
                    message.getChatRoom().getCreatedBy().getId().equals(userId);

            if (!canDelete) {
                return ResponseEntity.badRequest().body("You don't have permission to delete this message");
            }

            groupMessageDAO.delete(message);
            return ResponseEntity.ok("Message deleted successfully");

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error deleting message: " + e.getMessage());
        }
    }
}