package com.a2n.notification_service.consumer;

import com.a2n.notification_service.dto.NotificationRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class AuditConsumer {

    @RabbitListener(queues = "${app.rabbitmq.queue.topic-audit}")
    public void consume(NotificationRequest notification){

        log.info("AUDIT -> {}", notification);

    }

}