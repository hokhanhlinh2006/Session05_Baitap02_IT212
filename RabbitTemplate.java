//@RestController
//@RequiredArgsConstructor
//@RequestMapping("/campaigns")
//public class CampaignController {
//
//    private final RabbitTemplate rabbitTemplate;
//
//    @PostMapping("/{campaignId}/send")
//    public ResponseEntity<String> sendCampaign(
//            @PathVariable Long campaignId) {
//
//        rabbitTemplate.convertAndSend(
//                "notification.exchange",
//                "notification.email",
//                campaignId
//        );
//
//        return ResponseEntity.accepted()
//                .body("Campaign queued successfully");
//    }
//}