package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private List<Task> tasks = new ArrayList<>();
    private Long id = 1L;

    @GetMapping
    public List<Task> getTasks() {
        return tasks;
    }

    @PostMapping
    public Task addTask(@RequestParam String title) {
        Task task = new Task(id++, title);
        tasks.add(task);
        return task;
    }

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id) {
        tasks.removeIf(t -> t.id.equals(id));
        return "deleted";
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id,
                           @RequestParam(required = false) String title,
                           @RequestParam(required = false) Boolean done) {
        Task task = tasks.stream().filter(t -> t.id.equals(id)).findFirst().orElseThrow();
        if (title != null) {
            task.title = title;
        }
        if (done != null) {
            task.done = done;
        }
        return task;
    }
}
