package com.karoai.task.entity;

import java.time.LocalDateTime;

import com.karoai.user.entity.User;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity 
@Table (
    name = "categories",
    uniqueConstraints = @UniqueConstraint (
        columnNames = {"user_id", "name"}
    )
)
public class Category {
    
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne (fetch =  FetchType.LAZY, optional = false)
    @JoinColumn (name="user_id",nullable = false)
    private User user;

    @Column (nullable = false, length = 100)
    private String name;

    @Column (length = 20)
    private String color;

    private LocalDateTime createdAt;

    @PrePersist 
    protected void onCreate(){
        createdAt= LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
