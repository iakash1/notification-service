package com.a2n.notification_service.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.a2n.notification_service.producer.NotificationProducer;
import com.a2n.notification_service.dto.NotificationRequest;

@RestController
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationProducer producer;

    @PostMapping
    public ResponseEntity<String> publish(
            @RequestBody NotificationRequest request) {

        producer.publish(request);

        return ResponseEntity.ok("Notification Published Successfully");
    }

    @PostMapping("/topic")
    public ResponseEntity<String> publishTopic(
            @RequestBody NotificationRequest request){

        producer.publishTopic(request);

        return ResponseEntity.ok("Published to Topic Exchange");

    }

}