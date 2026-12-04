package com.karoai.task.entity;

import com.karoai.user.entity.User;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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

    
}
