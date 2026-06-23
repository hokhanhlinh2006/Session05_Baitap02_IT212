//@Component
//@RequiredArgsConstructor
//public class EmailConsumer {
//
//    private final EmailService emailService;
//
//    @RabbitListener(queues = "notification.email.queue")
//    public void process(Long campaignId) {
//
//        try {
//            emailService.sendCampaign(campaignId);
//
//        } catch (Exception ex) {
//
//            throw new AmqpRejectAndDontRequeueException(
//                    ex.getMessage()
//            );
//        }
//    }
//}