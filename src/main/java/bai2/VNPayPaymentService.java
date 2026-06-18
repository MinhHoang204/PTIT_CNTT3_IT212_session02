package bai2;

import java.util.Objects;

public class VNPayPaymentService {
    private static final String ENV_HASH_SECRET = "VNPAY_HASH_SECRET";
    /**
     * Lấy VNPay Secret Key từ Environment Variable
     */
    private String getHashSecret() {
        String secret = System.getenv(ENV_HASH_SECRET);

        if (secret == null || secret.trim().isEmpty()) {
            throw new IllegalStateException(
                    "VNPay Secret Key chưa được cấu hình. "
                            + "Vui lòng thiết lập biến môi trường: "
                            + ENV_HASH_SECRET
            );
        }
        return secret;
    }

    /**
     * Ví dụ xử lý tạo yêu cầu thanh toán
     */
    public String createPaymentRequest(
            String orderId,
            long amount,
            String orderDescription) {

        Objects.requireNonNull(orderId, "orderId không được null");
        Objects.requireNonNull(orderDescription, "orderDescription không được null");

        String hashSecret = getHashSecret();

        // TODO:
        // Sử dụng hashSecret để tạo chữ ký HMAC SHA512
        // theo tài liệu VNPay

        return String.format(
                "Payment Request Created - OrderId=%s, Amount=%d",
                orderId,
                amount
        );
    }

    public static void main(String[] args) {

        VNPayPaymentService service = new VNPayPaymentService();

        try {
            String result = service.createPaymentRequest(
                    "ORDER001",
                    500000,
                    "Thanh toan hoc phi"
            );

            System.out.println(result);

        } catch (IllegalStateException ex) {
            System.err.println("Lỗi cấu hình: " + ex.getMessage());
        }
    }
}