package com.a2n.notification_service.producer;

import com.a2n.notification_service.dto.NotificationRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor
public class NotificationProducer {

    private final RabbitTemplate rabbitTemplate;

    private static final Set<String> VALID_TYPES = Set.of("email", "sms", "push");

    @Value("${app.rabbitmq.exchange.direct}")
    private String exchange;

    @Value("${app.rabbitmq.exchange.topic}")
    private String topicExchange;


    public void publish(NotificationRequest notification) {

        String routingKey = notification.getType().name().toLowerCase();

        if (!VALID_TYPES.contains(routingKey)) {
            throw new IllegalArgumentException(
                    "Invalid notification type: " + routingKey);
        }

        rabbitTemplate.convertAndSend(
                exchange,
                routingKey,
                notification
        );

        log.info("Message Published");
        log.info("Exchange    : {}", exchange);
        log.info("Routing Key : {}", routingKey);
        log.info("Payload     : {}", notification);
    }

    public void publishTopic(NotificationRequest notification) {

        String routingKey = "notification." +
                notification.getType().name().toLowerCase();

        rabbitTemplate.convertAndSend(
                topicExchange,
                routingKey,
                notification
        );

        log.info("Published to Topic Exchange");
        log.info("Routing Key : {}", routingKey);
    }
}