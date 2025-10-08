package com.example.Zynk.DAO;

import com.example.Zynk.Entity.ChatRoom;
import com.example.Zynk.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChatRoomDAO extends JpaRepository<ChatRoom,Long> {
    List<ChatRoom> findByCreatedBy(User user);

}
