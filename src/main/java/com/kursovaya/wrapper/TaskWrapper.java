package com.kursovaya.wrapper;

public class TaskWrapper implements Runnable {
    Runnable task;
    private int id;
    private String description;
    public TaskWrapper(Runnable task, int id, String description) {
        this.task = task;
        this.id = id;
        this.description = description;
    }
    public String getDescription() {
        return description;
    }
    public int getId() {
        return id;
    }

    @Override
    public void run() {
        task.run();
    }
}
