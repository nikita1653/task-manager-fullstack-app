package com.assignment.backend.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "tasks")
public class Task {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private String title;
    private String description;
    @ManyToOne @JoinColumn(name="owner_id", nullable=false) private User owner;
    private Instant createdAt = Instant.now();
    public Task() {}
    public Task(String title,String description,User owner){this.title=title;this.description=description;this.owner=owner;}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getTitle(){return title;} public void setTitle(String t){this.title=t;}
    public String getDescription(){return description;} public void setDescription(String d){this.description=d;}
    public User getOwner(){return owner;} public void setOwner(User o){this.owner=o;}
    public Instant getCreatedAt(){return createdAt;} public void setCreatedAt(Instant a){this.createdAt=a;}
}
