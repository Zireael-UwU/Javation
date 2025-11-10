package com.javation.model;

// Модель. Просто данные, без логики
public class Task {
    private final String taskTitle; // Заголовок задачи
    private boolean taskCompleted;  // Состояние выполнения задачи

    public Task(String taskTitle) { // Создание объекта: новая задача с заголовком
        this.taskTitle = taskTitle;
        this.taskCompleted = false;
    }

// Геттеры-сеттеры
    public String getTaskTitle() {
        return taskTitle;
    }
    public boolean isTaskCompleted() {
        return taskCompleted;
    }
    public void setTaskCompleted(boolean taskCompleted) {
        this.taskCompleted = taskCompleted;
    }

// Кастомный вывод
    @Override
    public String toString() {
        return (taskCompleted ? "[✓] " : "[ ] " + taskTitle);
    }
}
