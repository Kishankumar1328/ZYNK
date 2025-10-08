package com.example.Zynk.Entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name="username",nullable = false,unique = true,length = 100)
    private String username;
    @Column(name="email",nullable = false,unique = true,length = 150)
    private String email;
    @Column(name="password",nullable = false)
    private String password;
    @Column(name="created_at",nullable = false,updatable = false)
    LocalDateTime created_at=LocalDateTime.now();

    public User() {

    }

    public User(String username, String email, String password, LocalDateTime created_at) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.created_at = created_at;
    }



    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDateTime getCreated_at() {
        return created_at;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", created_at=" + created_at +
                '}';
    }
}
