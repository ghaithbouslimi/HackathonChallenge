package com.nird.nird.controllers;

import com.nird.nird.entity.Test;
import com.nird.nird.service.TestService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tests")
public class TestController {
    private final TestService testService;

    public TestController(TestService testService) {
        this.testService = testService;
    }

    // Create
    @PostMapping
    public Test createTest(@RequestBody Test test) {
        return testService.createTest(test);
    }

    // Read all
    @GetMapping
    public List<Test> getAllTests() {
        return testService.getAllTests();
    }

    // Read by ID
    @GetMapping("/{id}")
    public Test getTestById(@PathVariable Long id) {
        return testService.getTestById(id);
    }

    // Update
    @PutMapping("/{id}")
    public Test updateTest(@PathVariable Long id, @RequestBody Test test) {
        return testService.updateTest(id, test);
    }

    // Delete
    @DeleteMapping("/{id}")
    public void deleteTest(@PathVariable Long id) {
        testService.deleteTest(id);
    }
}
