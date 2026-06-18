### 1. Phân tích tại sao Phương án C là tối ưu nhất
Phương án C sử dụng đúng công cụ cho đúng loại công việc, giúp tối ưu hóa việc quản lý ngữ cảnh (Context Window)
và giảm thiểu tác động tiêu cực của việc chuyển đổi ngữ cảnh (Context Switching).
## Tác vụ 1: Viết tài liệu hướng dẫn sử dụng API (API Guide)
Công cụ được chọn: Web Chat (ChatGPT, Claude,...)
Lý do:
* API Guide là tài liệu thiên về mô tả nghiệp vụ và trình bày nội dung.
* Web Chat có khả năng xử lý ngôn ngữ tự nhiên tốt.
* Hỗ trợ tạo nội dung Markdown nhanh chóng.
* Có thể tổ chức tài liệu rõ ràng với các phần như:
   * Giới thiệu API
   * Endpoint
   * Request
   * Response
   * Ví dụ sử dụng
## Tác vụ 2: Refactor lớp Book trên nhiều tệp tin
Công cụ được chọn: Agentic/Repository-wide Assistant
Lý do:
Việc thay đổi lớp Book ảnh hưởng đến nhiều tệp:
* Book.java
* BookService.java
* BookController.java
* BookRepository.java
Các tệp này có mối liên kết và phụ thuộc lẫn nhau.
Agentic Assistant có khả năng:
* Phân tích toàn bộ mã nguồn dự án.
* Hiểu mối quan hệ giữa các lớp.
* Tìm tất cả vị trí bị ảnh hưởng.
* Cập nhật đồng bộ trên nhiều file.

### 2. Nhược điểm của Phương án A
Sử dụng Web Chat cho cả 3 tác vụ
## Nhược điểm 1: Context Switching cao
Lập trình viên phải liên tục:
* Sao chép code từ IDE.
* Dán vào Web Chat.
* Chờ phản hồi.
* Sao chép kết quả.
* Dán trở lại IDE.
## Nhược điểm 2: Thiếu ngữ cảnh dự án
Web Chat chỉ biết những gì được gửi vào.
Nếu bỏ sót một file liên quan, AI sẽ không thể đánh giá đầy đủ tác động của việc refactor.
## Nhược điểm 3: Không phù hợp với Quick Fix
Những lỗi nhỏ như thiếu dấu ; không cần sử dụng đến Web Chat.
Việc chuyển đổi môi trường cho các lỗi đơn giản là không hiệu quả.

### 3. Nhược điểm của Phương án B
## Nhược điểm 1: Không tối ưu cho viết tài liệu
Inline Assistant được thiết kế chủ yếu cho:
* Gợi ý mã nguồn.
* Hoàn thiện code.
* Sinh đoạn code ngắn.
## Nhược điểm 2: Hạn chế trong việc phân tích toàn bộ dự án
Inline Assistant thường chỉ tập trung vào:
* File hiện tại.
* Một phần nhỏ của dự án.
## Nhược điểm 3: Không tận dụng được công cụ chuyên biệt
Mỗi công cụ AI có thế mạnh riêng.
Việc dùng Inline Assistant cho tất cả tác vụ làm giảm hiệu quả tổng thể của quy trình phát triển phần mềm.