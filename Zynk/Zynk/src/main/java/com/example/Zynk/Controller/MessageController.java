package com.example.Zynk.Controller;

import com.example.Zynk.DAO.MessageDAO;
import com.example.Zynk.DAO.UserDAO;
import com.example.Zynk.Entity.Message;
import com.example.Zynk.Entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/messages")
public class MessageController {

    @Autowired
    private MessageDAO messageDAO;

    @Autowired
    private UserDAO userDAO;

    // Send a message
    @PostMapping("/send")
    public Message sendMessage(@RequestParam Long senderId,
                               @RequestParam Long receiverId,
                               @RequestParam String content) {
        User sender = userDAO.findById(senderId).orElseThrow(() -> new RuntimeException("Sender not found"));
        User receiver = userDAO.findById(receiverId).orElseThrow(() -> new RuntimeException("Receiver not found"));

        Message message = new Message(sender, receiver, content);
        return messageDAO.save(message);
    }

    // Get messages sent by a user
    @GetMapping("/sent/{userId}")
    public List<Message> getSentMessages(@PathVariable Long userId) {
        User sender = userDAO.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        return messageDAO.findBySender(sender);
    }

    // Get messages received by a user
    @GetMapping("/received/{userId}")
    public List<Message> getReceivedMessages(@PathVariable Long userId) {
        User receiver = userDAO.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        return messageDAO.findByReceiver(receiver);
    }

    // Get conversation between two users
    @GetMapping("/conversation")
    public List<Message> getConversation(@RequestParam Long user1Id,
                                         @RequestParam Long user2Id) {
        User user1 = userDAO.findById(user1Id).orElseThrow(() -> new RuntimeException("User not found"));
        User user2 = userDAO.findById(user2Id).orElseThrow(() -> new RuntimeException("User not found"));

        List<Message> conv1 = messageDAO.findBySenderAndReceiver(user1, user2);
        List<Message> conv2 = messageDAO.findBySenderAndReceiver(user2, user1);

        conv1.addAll(conv2);

        // Sort by timestamp for proper conversation flow
        conv1.sort((m1, m2) -> m1.getTimestamp().compareTo(m2.getTimestamp()));

        return conv1;
    }
}
