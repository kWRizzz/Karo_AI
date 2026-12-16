package com.karoai.task.entity;

import java.time.LocalDateTime;

import com.karoai.user.entity.User;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity 
@Table (
    name ="tasks",
    indexes = {
        @Index (name= "idx_task_user_status",
            columnList = "user_id, status"),
        @Index(
            name="idx_task_user_deadline",
            columnList = "user_id, deadline"
        )
    }
)
public class Task {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne (fetch = FetchType.LAZY, optional = false)
    @JoinColumn (name ="user_id",nullable = false)
    private User user;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn (name = "category_id")
    private Category category;

    @Column (nullable = false, length = 255)
    private  String title;

    @Column (columnDefinition = "TEXT")
    private String description;

    @Enumerated (EnumType.STRING)
    @Column (nullable=false, length = 20)
    private TaskPriority priority= TaskPriority.MEDIUM;

    @Enumerated (EnumType.STRING)
    @Column (nullable = false, length = 20)
    private TaskStatus status= TaskStatus.PENDING;

    @Enumerated(EnumType.STRING)
    @Column(name = "recurrence_type")
    private RecurrenceType recurrenceType;

    @Column(name = "recurrence_end_date")
    private LocalDateTime recurrenceEndDate;

    @Column(name = "next_occurrence_at")
    private LocalDateTime nextOccurrenceAt;

    private LocalDateTime startAt;
    private LocalDateTime deadline;
    private LocalDateTime completedAt;

    private Integer estimatedMinutes;
    private Integer actualMinutes=0;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist 
    protected void  onCreate(){
        createdAt= LocalDateTime.now();
    }

    @PreUpdate 
    protected void onUpdate(){
        updatedAt=LocalDateTime.now();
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

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TaskPriority getPriority() {
        return priority;
    }
    
    public void setPriority(TaskPriority priority) {
        this.priority = priority;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public LocalDateTime getStartAt() {
        return startAt;
    }
    
    public void setStartAt(LocalDateTime startAt) {
        this.startAt = startAt;
    }

    public LocalDateTime getDeadline() {
        return deadline;
    }
    
    public void setDeadline(LocalDateTime deadline) {
        this.deadline = deadline;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }

    public Integer getEstimatedMinutes() {
        return estimatedMinutes;
    }

    public void setEstimatedMinutes(Integer estimatedMinutes) {
        this.estimatedMinutes = estimatedMinutes;
    }

    public Integer getActualMinutes() {
        return actualMinutes;
    }

    public void setActualMinutes(Integer actualMinutes) {
        this.actualMinutes = actualMinutes;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }

}
