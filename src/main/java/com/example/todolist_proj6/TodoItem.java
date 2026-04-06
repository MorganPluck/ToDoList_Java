package com.example.todolist_proj6;
public class TodoItem {
    private final int id;
    private final String task;
    private final boolean completed;

    public TodoItem(int id, String task, boolean completed) {
        this.id = id;
        this.task = task;
        this.completed = completed;
    }

    public int getId() {
        return id;
    }

    public String getTask() {
        return task;
    }

    public boolean isCompleted() {
        return completed;
    }
}


