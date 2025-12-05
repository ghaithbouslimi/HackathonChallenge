package com.nird.nird.repository;

import com.nird.nird.entity.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizInterface extends JpaRepository<Quiz, Long> {
}
