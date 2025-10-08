package com.example.Zynk.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "chatroom_members",
        uniqueConstraints = {@UniqueConstraint(columnNames = {"chatroom_id", "user_id"})})
    public class ChatRoomMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many members belong to one chatroom
    @ManyToOne
    @JoinColumn(name = "chatroom_id", nullable = false)
    private ChatRoom chatRoom;

    // Many memberships belong to one user
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // =========================
    // Constructors
    // =========================
    public ChatRoomMember() {}

    public ChatRoomMember(ChatRoom chatRoom, User user) {
        this.chatRoom = chatRoom;
        this.user = user;
    }

    // =========================
    // Getters and Setters
    // =========================
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ChatRoom getChatRoom() {
        return chatRoom;
    }

    public void setChatRoom(ChatRoom chatRoom) {
        this.chatRoom = chatRoom;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "ChatRoomMember{" +
                "id=" + id +
                ", chatRoom=" + chatRoom +
                ", user=" + user +
                '}';
    }
}
