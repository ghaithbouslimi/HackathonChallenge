package com.nird.nird.repository;


import com.nird.nird.entity.Contribution;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContributionRepository extends JpaRepository<Contribution, Long> {
    // Custom queries can be added here if needed
}
