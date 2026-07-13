//package com.a2n.notification_service.consumer;
//
//import com.a2n.notification_service.dto.NotificationRequest;
//import org.springframework.amqp.rabbit.annotation.RabbitListener;
//import org.springframework.stereotype.Service;
//
//@Service
//public class MessageConsumer {
//
//    @RabbitListener(queues = "${app.rabbitmq.queue.name}")
//    public void consume(NotificationRequest notificationRequest){
//
//        System.out.println("Received Message");
//
//        System.out.println(notificationRequest);
//
//    }
//
//}