package com.example.demo;

public class Task {
    public Long id;
    public String title;
    public boolean done;

    public Task(Long id, String title) {
        this.id = id;
        this.title = title;
        this.done = false;
    }
}
