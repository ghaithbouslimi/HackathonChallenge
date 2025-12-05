package com.nird.nird.repository;

import com.nird.nird.entity.Test;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestRepository extends JpaRepository<Test, Long> {
    // Custom queries can be added here if needed
}
