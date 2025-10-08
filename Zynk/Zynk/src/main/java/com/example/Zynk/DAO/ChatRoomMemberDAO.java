package com.example.Zynk.DAO;

import com.example.Zynk.Entity.ChatRoom;
import com.example.Zynk.Entity.ChatRoomMember;
import com.example.Zynk.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ChatRoomMemberDAO  extends JpaRepository<ChatRoomMember,Long> {

    List<ChatRoomMember> findByChatRoom(ChatRoom chatRoom);
    List<ChatRoomMember>findByUser(User user);
    Optional<ChatRoomMember> findByChatRoomAndUser(ChatRoom chatRoom, User user);
}
