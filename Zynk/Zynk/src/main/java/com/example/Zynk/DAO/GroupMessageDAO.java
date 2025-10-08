package com.example.Zynk.DAO;

import com.example.Zynk.Entity.ChatRoom;
import com.example.Zynk.Entity.GroupMessage;
import com.example.Zynk.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface GroupMessageDAO extends JpaRepository<GroupMessage, Long> {

    // Find all messages in a specific chatroom
    List<GroupMessage> findByChatRoom(ChatRoom chatRoom);

    // Find all messages sent by a specific user
    List<GroupMessage> findBySender(User sender);

    // Find messages in a chatroom ordered by timestamp
    List<GroupMessage> findByChatRoomOrderByTimestampAsc(ChatRoom chatRoom);

    // Find messages in a chatroom after a specific timestamp
    List<GroupMessage> findByChatRoomAndTimestampAfter(ChatRoom chatRoom, LocalDateTime timestamp);

    // Find recent messages (last N messages) in a chatroom
    @Query("SELECT gm FROM GroupMessage gm WHERE gm.chatRoom = :chatRoom ORDER BY gm.timestamp DESC")
    List<GroupMessage> findRecentMessagesByChatRoom(@Param("chatRoom") ChatRoom chatRoom);

    // Count messages in a chatroom
    long countByChatRoom(ChatRoom chatRoom);

    // Find messages containing specific text
    List<GroupMessage> findByChatRoomAndContentContainingIgnoreCase(ChatRoom chatRoom, String searchText);
}