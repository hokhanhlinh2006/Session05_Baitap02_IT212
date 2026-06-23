//import java.util.Queue;
//
//@Configuration
//public class RabbitConfig {
//
//    @Bean
//    public Queue notificationQueue() {
//        return QueueBuilder
//                .durable("notification.email.queue")
//                .deadLetterExchange("notification.dlx")
//                .build();
//    }
//}