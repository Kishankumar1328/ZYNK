package com.example.Zynk.Controller;

import com.example.Zynk.DAO.ChatRoomDAO;
import com.example.Zynk.DAO.ChatRoomMemberDAO;
import com.example.Zynk.DAO.UserDAO;
import com.example.Zynk.Entity.ChatRoom;
import com.example.Zynk.Entity.ChatRoomMember;
import com.example.Zynk.Entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chatrooms")
public class ChatRoomController {

    @Autowired
    private ChatRoomDAO chatRoomDAO;

    @Autowired
    private ChatRoomMemberDAO chatRoomMemberDAO;

    @Autowired
    private UserDAO userDAO;

    // Create chatroom
    @PostMapping("/create")
    public ChatRoom createChatRoom(@RequestParam String name,
                                   @RequestParam Long creatorId) {
        User creator = userDAO.findById(creatorId).orElseThrow();

        ChatRoom chatRoom = new ChatRoom(name, creator);
        chatRoom = chatRoomDAO.save(chatRoom);

        // add creator as member
        ChatRoomMember member = new ChatRoomMember(chatRoom, creator);
        chatRoomMemberDAO.save(member);

        return chatRoom;
    }

    // Add user to chatroom
    @PostMapping("/{chatRoomId}/addUser")
    public String addUserToChatRoom(@PathVariable Long chatRoomId,
                                    @RequestParam Long userId) {
        ChatRoom chatRoom = chatRoomDAO.findById(chatRoomId).orElseThrow();
        User user = userDAO.findById(userId).orElseThrow();

        chatRoomMemberDAO.findByChatRoomAndUser(chatRoom, user)
                .ifPresent(m -> {
                    throw new RuntimeException("User already in chatroom!");
                });

        chatRoomMemberDAO.save(new ChatRoomMember(chatRoom, user));
        return "User added successfully";
    }

    // Get members of chatroom
    @GetMapping("/{chatRoomId}/members")
    public List<ChatRoomMember> getMembers(@PathVariable Long chatRoomId) {
        ChatRoom chatRoom = chatRoomDAO.findById(chatRoomId).orElseThrow();
        return chatRoomMemberDAO.findByChatRoom(chatRoom);
    }
}
