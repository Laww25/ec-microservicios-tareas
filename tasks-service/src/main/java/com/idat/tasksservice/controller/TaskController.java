package com.idat.tasksservice.controller;

import com.idat.tasksservice.client.NotificationClient;
import com.idat.tasksservice.model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final List<Task> tasks = new ArrayList<>();
    private final AtomicLong seq = new AtomicLong(1);

    private final NotificationClient notificationClient;

    public TaskController(NotificationClient notificationClient) {
        this.notificationClient = notificationClient;
    }

    @GetMapping
    public List<Task> getAll() {
        return tasks;
    }

    @PostMapping
    public Task create(@RequestBody Task task) {
        task.setId(seq.getAndIncrement());
        if (task.getStatus() == null) task.setStatus("PENDIENTE");
        tasks.add(task);

        // 👇 comunicación con notifications-service
        try {
            notificationClient.sendNotification("Se creó una tarea: " + task.getTitle());
        } catch (Exception e) {
            // Si falla, no se cae el flujo principal (se crea la tarea igual)
            System.out.println("No se pudo enviar notificación: " + e.getMessage());
        }

        return task;
    }
}