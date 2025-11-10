package com.javation.repository;

import com.javation.model.Task;

import java.util.ArrayList;
import java.util.List;

// Репозиторий. Только сохранение и извлечение объектов Task
public class TaskRepository {
    private final List<Task> tasks = new ArrayList<>(); // Внутреннее хранилище, память JVM

// Сохранение задачи (без валидации)
    public void save(Task task) {
        tasks.add(task);
    }

// Возвращение копии списка (во избежание конфликта изменения состояния)
    public List<Task> findAll() {
        return new ArrayList<>(tasks);
    }
}
