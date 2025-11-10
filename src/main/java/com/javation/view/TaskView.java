package com.javation.view;

import com.javation.model.Task;

import java.util.List;

// Визуализация - только отображение результатов, без логики
public class TaskView {
    public void showHeader() {
        System.out.println("=== ToDo Manager ===");
    }

    public void showTasks(List<Task> taskList) {
        if (taskList.isEmpty()) {
            System.out.println("There is no tasks to show.");
            return;
        }
        for (Task t : taskList) {
            System.out.println(t);  // Вывод используя toString
        }
    }
}
