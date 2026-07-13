package com.a2n.notification_service.config;

import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Declarables;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.core.TopicExchange;


@Configuration
public class RabbitMQConfig {

    //Direct Exchange type
    @Value("${app.rabbitmq.exchange.direct}")
    private String exchangeName;

    @Value("${app.rabbitmq.queue.email}")
    private String emailQueue;

    @Value("${app.rabbitmq.queue.sms}")
    private String smsQueue;

    @Value("${app.rabbitmq.queue.push}")
    private String pushQueue;

    @Value("${app.rabbitmq.routing-key.email}")
    private String emailRoutingKey;

    @Value("${app.rabbitmq.routing-key.sms}")
    private String smsRoutingKey;

    @Value("${app.rabbitmq.routing-key.push}")
    private String pushRoutingKey;

    // Topic Exchange type
    @Value("${app.rabbitmq.exchange.topic}")
    private String topicExchangeName;

    @Value("${app.rabbitmq.queue.topic-email}")
    private String topicEmailQueue;

    @Value("${app.rabbitmq.queue.topic-sms}")
    private String topicSmsQueue;

    @Value("${app.rabbitmq.queue.topic-audit}")
    private String topicAuditQueue;

    @Value("${app.rabbitmq.routing-key.topic-email}")
    private String topicEmailRoutingKey;

    @Value("${app.rabbitmq.routing-key.topic-sms}")
    private String topicSmsRoutingKey;

    @Value("${app.rabbitmq.routing-key.topic-audit}")
    private String topicAuditRoutingKey;

    //Direct Exchange type
    @Bean
    DirectExchange directExchange() {
        return new DirectExchange(exchangeName);
    }

    @Bean
    Queue emailQueue() {
        return new Queue(emailQueue, true);
    }

    @Bean
    Queue smsQueue() {
        return new Queue(smsQueue, true);
    }

    @Bean
    Queue pushQueue() {
        return new Queue(pushQueue, true);
    }


    //Topic Exchange type
    @Bean
    TopicExchange topicExchange() {
        return new TopicExchange(topicExchangeName);
    }
    @Bean
    Queue topicEmailQueue() {
        return new Queue(topicEmailQueue, true);
    }

    @Bean
    Queue topicSmsQueue() {
        return new Queue(topicSmsQueue, true);
    }

    @Bean
    Queue topicAuditQueue() {
        return new Queue(topicAuditQueue, true);
    }

    //Direct Exchange type
    @Bean
    Declarables bindings() {

        return new Declarables(

                BindingBuilder
                        .bind(emailQueue())
                        .to(directExchange())
                        .with(emailRoutingKey),

                BindingBuilder
                        .bind(smsQueue())
                        .to(directExchange())
                        .with(smsRoutingKey),

                BindingBuilder
                        .bind(pushQueue())
                        .to(directExchange())
                        .with(pushRoutingKey)

        );

    }

    //Topic Exchange type
    @Bean
    Declarables topicBindings() {

        return new Declarables(

                BindingBuilder
                        .bind(topicEmailQueue())
                        .to(topicExchange())
                        .with(topicEmailRoutingKey),

                BindingBuilder
                        .bind(topicSmsQueue())
                        .to(topicExchange())
                        .with(topicSmsRoutingKey),

                BindingBuilder
                        .bind(topicAuditQueue())
                        .to(topicExchange())
                        .with(topicAuditRoutingKey)

        );

    }

    @Bean
    public MessageConverter messageConverter() {
        return new JacksonJsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory,
                                         MessageConverter messageConverter) {

        RabbitTemplate rabbitTemplate = new RabbitTemplate( connectionFactory);
        rabbitTemplate.setMessageConverter(messageConverter);

        return rabbitTemplate;
    }


    /* Spring 3.0.* version Beans@Bean

    public MessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory,
                                         MessageConverter messageConverter) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(messageConverter);
        return rabbitTemplate;
    }*/
}

