package com.idat.notificationsservice.controller;

import com.idat.notificationsservice.model.Notification;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final List<Notification> notifications = new ArrayList<>();
    private final AtomicLong seq = new AtomicLong(1);

    @GetMapping
    public List<Notification> getAll() {
        return notifications;
    }

    @PostMapping
    public Notification create(@RequestBody Notification notification) {
        notification.setId(seq.getAndIncrement());
        notifications.add(notification);
        return notification;
    }
}