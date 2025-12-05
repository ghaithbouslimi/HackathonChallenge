package com.nird.nird.service;

import com.nird.nird.entity.Test;
import com.nird.nird.repository.TestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TestService {
    private final TestRepository testRepository;

    public TestService(TestRepository testRepository) {
        this.testRepository = testRepository;
    }

    // Create
    public Test createTest(Test test) {
        return testRepository.save(test);
    }

    // Read all
    public List<Test> getAllTests() {
        return testRepository.findAll();
    }

    // Read by ID
    public Test getTestById(Long id) {
        return testRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Test not found with id " + id));
    }

    // Update
    public Test updateTest(Long id, Test updatedTest) {
        Test test = getTestById(id);
        test.setTitle(updatedTest.getTitle());
        test.setDescription(updatedTest.getDescription());
        test.setCreatedBy(updatedTest.getCreatedBy());
        test.setQuizzes(updatedTest.getQuizzes());
        return testRepository.save(test);
    }

    // Delete
    public void deleteTest(Long id) {
        testRepository.deleteById(id);
    }
}
