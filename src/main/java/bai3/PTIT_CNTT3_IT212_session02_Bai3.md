### 1. Giải thích nguyên lý sinh lỗi ảo giác (Hallucination)
## Hallucination là gì?
Hallucination là hiện tượng AI tạo ra thông tin có vẻ hợp lý nhưng thực tế không chính xác hoặc không tồn tại.
Trong lập trình, hiện tượng này thường xuất hiện khi AI:
* Tự bịa ra tên hàm.
* Tự bịa ra lớp thư viện.
* Tự bịa ra API không tồn tại.
* Kết hợp sai các phương thức từ nhiều thư viện khác nhau.
## Nguyên nhân cốt lõi
Prompt đã chứa một giả định sai: "StringUtils.hasSpecialCharacters() tồn tại"
AI thường ưu tiên làm theo yêu cầu của người dùng hơn là kiểm chứng sự tồn tại của API.
Nếu prompt không yêu cầu xác minh tài liệu chính thức thì nguy cơ sinh mã nguồn sai sẽ rất cao.

### 2. Prompt tối ưu mới
Hãy viết một hàm Java kiểm tra xem một chuỗi đầu vào có chứa ký tự đặc biệt hay không.
Yêu cầu:
1. Chỉ sử dụng API chính thức của Java Standard Library hoặc các thư viện phổ biến đã được kiểm chứng.
2. Không được tự tạo hoặc sử dụng các phương thức chưa xác minh tồn tại.
3. Trước khi viết mã nguồn, hãy nêu rõ:
* Tên lớp.
* Tên phương thức được sử dụng.
* Thư viện chứa phương thức đó.
4. Giải thích ngắn gọn lý do lựa chọn API.
5. Chỉ sử dụng các API có trong tài liệu chính thức của Java hoặc Apache Commons.
6. Nếu sử dụng Regex, hãy giải thích ý nghĩa biểu thức chính quy.
7. Trích dẫn hoặc dẫn nguồn tài liệu chính thống chứng minh API được sử dụng thực sự tồn tại.
8. Sinh mã nguồn Java hoàn chỉnh nằm trong khối code markdown.