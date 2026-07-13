package com.a2n.notification_service.consumer;
import com.a2n.notification_service.dto.NotificationRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class EmailConsumer {

    @RabbitListener(queues = "${app.rabbitmq.queue.email}")
    public void consume(NotificationRequest notification) {

        log.info("========== EMAIL CONSUMER ==========");
        log.info("Notification Id : {}", notification.getNotificationId());
        log.info("Recipient       : {}", notification.getRecipient());
        log.info("Message         : {}", notification.getMessage());
        log.info("====================================");

        // EmailService.send(notification);

    }

    @RabbitListener(queues = "${app.rabbitmq.queue.topic-email}")
    public void consumeTopic(NotificationRequest notification){

        log.info("EMAIL TOPIC -> {}", notification);

    }
}