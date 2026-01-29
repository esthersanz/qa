package com.ester.demo.qa_springboot.task;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public Task create(String title) {
        return repo.save(new Task(title));
    }

    public List<Task> list() {
        return repo.findAll();
    }
}
