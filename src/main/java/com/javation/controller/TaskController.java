package com.javation.controller;

import com.javation.service.TaskService;
import com.javation.view.TaskView;

import java.util.Scanner;

// Контроллер принимаемых от пользователя команд и их обработки. Вызывает сервис.
public class TaskController {
    private final TaskService service = new TaskService();
    private final TaskView view = new TaskView();

    public void start() {
        Scanner scanner = new Scanner(System.in);
        view.showHeader();

        while (true) {
            System.out.println("Enter Task Name (or 'list' to list all tasks, or 'exit' to exit): ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit")) break;
            if (input.equalsIgnoreCase("list")) {
                view.showTasks(service.getTasks());
            } else {
                service.addTask(input);
                System.out.println("Task added: " + input);
            }
        }
    }
}
