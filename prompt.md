Hãy đóng vai trò Solution Architect chuyên về Spring Boot, Distributed Systems và High-Scale Notification Platform.

Bối cảnh:
Tôi đang xây dựng Notification Service cho hệ thống thương mại điện tử. Khi có chương trình khuyến mãi, hệ thống cần gửi Email và SMS đến khoảng 1.000.000 người dùng.

Yêu cầu nghiệp vụ:
- API tạo chiến dịch phải phản hồi dưới 2 giây.
- Không được gửi Email/SMS đồng bộ trong request.
- Hệ thống phải có khả năng Retry khi gửi thất bại.
- Hỗ trợ mở rộng theo chiều ngang (Horizontal Scaling).
- Công nghệ hiện tại: Java 17, Spring Boot 3.x, PostgreSQL.
- Khối lượng gửi có thể tăng gấp 10 lần trong tương lai.

Nhiệm vụ:

Bước 1 - Multiple Options
Hãy đề xuất ít nhất 3 phương án kiến trúc khác nhau:

Phương án A:
- Spring @Async + ThreadPoolTaskExecutor

Phương án B:
- Message Queue (RabbitMQ)

Phương án C:
- Event Streaming (Apache Kafka)

Có thể đề xuất thêm phương án khác nếu phù hợp.

Bước 2 - Trade-offs Analysis
Lập bảng so sánh chi tiết giữa các phương án theo các tiêu chí:

- Độ phức tạp triển khai
- Hiệu năng
- Khả năng mở rộng
- Retry/Dead Letter Queue
- Độ tin cậy
- Chi phí vận hành
- Khả năng xử lý 1 triệu thông báo
- Khả năng xử lý 10 triệu thông báo

Bước 3 - What-if Scenarios
Phân tích các tình huống sau:

What if #1:
Nếu có 1 triệu email cần gửi trong vòng 5 phút?

What if #2:
Nếu SMTP Provider bị lỗi trong 30 phút?

What if #3:
Nếu số lượng người dùng tăng từ 1 triệu lên 10 triệu?

What if #4:
Nếu Notification Service bị restart giữa quá trình gửi?

What if #5:
Nếu một chiến dịch gửi thất bại 20% số lượng email?

Bước 4 - Recommendation
Đề xuất kiến trúc tối ưu nhất cho doanh nghiệp.

Giải thích:
- Vì sao chọn giải pháp đó.
- Khi nào không nên chọn giải pháp đó.
- Lộ trình nâng cấp trong tương lai.

Bước 5 - Reference Implementation
Sau khi hoàn thành phân tích, sinh sơ đồ kiến trúc và mã nguồn Spring Boot mẫu minh họa Producer, Consumer và Retry Mechanism.

Không viết code ngay.
Hãy hoàn thành toàn bộ phần phân tích trước rồi mới sinh code.