package com.nird.nird.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "Tests")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Test {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;
    public String getDescription() {   // <-- This fixes your error
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @ManyToOne
    @JoinColumn(name = "created_by")
    private User createdBy;

    public User getCreatedBy() {   // <-- This fixes your error
        return createdBy;
    }

    public void setCreatedBy(User createdby) {
        this.createdBy = createdby;
    }

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();



    @OneToMany(mappedBy = "test", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Quiz> quizzes;
    public String getTitle() {   // <-- This fixes your error
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public List<Quiz> getQuizzes() {   // <-- This fixes your error
        return quizzes;
    }

    public void setQuizzes(List<Quiz> quizzes) {
        this.quizzes = quizzes;
    }

}