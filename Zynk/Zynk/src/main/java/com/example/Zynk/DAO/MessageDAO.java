package com.example.Zynk.DAO;

import com.example.Zynk.Entity.Message;
import com.example.Zynk.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageDAO extends JpaRepository<Message,Long> {
    List<Message> findBySenderAndReceiver(User sender, User receiver);
    List<Message> findByReceiver(User receiver);
    List<Message> findBySender(User sender);
}
