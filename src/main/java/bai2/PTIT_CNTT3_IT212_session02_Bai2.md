Prompt tối ưu: Hãy viết một lớp Java tên VNPayPaymentService để hỗ trợ xử lý thanh toán trực tuyến thông qua VNPay.
Các yêu cầu bắt buộc:
1. Tuyệt đối không hardcode bất kỳ API Key, Secret Key hoặc thông tin nhạy cảm nào trong mã nguồn.
2. Sử dụng biến môi trường (Environment Variable) thông qua System.getenv() để nạp khóa bí mật VNPay.
3. Tên biến môi trường chứa khóa bí mật là VNPAY_HASH_SECRET.
4. Trước khi sử dụng khóa bí mật, phải kiểm tra giá trị nhận được từ biến môi trường:
* Nếu giá trị là null
* Hoặc chuỗi rỗng sau khi trim()
5. Thì phải ném ra ngoại lệ IllegalStateException với thông báo rõ ràng.
6. Thiết kế mã nguồn theo hướng dễ bảo trì, có tách riêng phần lấy cấu hình bảo mật.
7. Trả về mã nguồn Java hoàn chỉnh có đầy đủ constructor, method lấy Secret Key và ví dụ method xử lý thanh toán.
Không sử dụng bất kỳ khóa bí mật thực tế nào trong ví dụ.