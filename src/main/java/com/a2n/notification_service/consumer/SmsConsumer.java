package com.a2n.notification_service.consumer;


import com.a2n.notification_service.dto.NotificationRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class SmsConsumer {

    @RabbitListener(queues = "${app.rabbitmq.queue.sms}")
    public void consume(NotificationRequest notification) {

        log.info("========== SMS CONSUMER ==========");
        log.info("Notification Id : {}", notification.getNotificationId());
        log.info("Recipient       : {}", notification.getRecipient());
        log.info("Message         : {}", notification.getMessage());
        log.info("==================================");

        // SmsService.send(notification);

    }

    @RabbitListener(queues = "${app.rabbitmq.queue.topic-sms}")
    public void consumeTopic(NotificationRequest notification){

        log.info("SMS TOPIC -> {}", notification);

    }
}