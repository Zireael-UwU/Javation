package com.javation.service;

import com.javation.model.Task;
import com.javation.repository.TaskRepository;

import java.util.List;

// Сервис. Описывает бизнес логику. Использует репозиторий, но не знает о UI
public class TaskService {
    // Dependency Injection - внедрение зависимости для репозитория
    private final TaskRepository repository = new TaskRepository();

    // Метод сервиса - добавить задачу
    public void addTask(String title) {
        // Валидация бизнес-правил внутри метода
        if (title == null || title.isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        // Создание и сохранение модели
        repository.save(new Task(title));
    }

    // Получение всех задач
    public List<Task> getTasks() {
        return repository.findAll();
    }
}
