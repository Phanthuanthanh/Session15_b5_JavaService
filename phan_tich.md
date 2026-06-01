# Phần 1: Phân tích logic xây dựng RESTful API

Trong Spring Boot, bộ 3 annotation `@RestController`, `@RequestBody`, và `ResponseEntity` là xương sống để xây dựng các API giao tiếp bằng JSON chuẩn RESTful:

**1. `@RestController` (Bộ chuyển đổi JSON):**
* Về bản chất, nó là sự kết hợp của `@Controller` và `@ResponseBody`.
* Vai trò: Đánh dấu class này là một Controller chuyên xử lý API. Nó báo cho Spring biết rằng: "Mọi giá trị return từ các hàm trong class này không phải là tên của một trang HTML, mà hãy tự động serialize (chuyển đổi) nó thành chuỗi JSON rồi gửi thẳng về cho Client (Mobile/Web)".

**2. `@RequestBody` (Người hứng dữ liệu):**
* Vai trò: Bắt lấy phần thân (Body) của HTTP Request do Client gửi lên (thường là một cục JSON như `{"username": "a", "password": "b"}`) và tự động map (ép kiểu) dữ liệu đó vào một Object Java (DTO) tương ứng.
* Nhờ nó, dev không phải ngồi đọc từng dòng String JSON rồi tự parse thủ công bằng tay.

**3. `ResponseEntity` (Người kiểm soát luồng HTTP):**
* Vai trò: Đại diện cho toàn bộ một phản hồi HTTP (HTTP Response). Nó cho phép dev can thiệp sâu vào việc trả về:
    * **Status Code (Mã trạng thái):** Tự quyết định trả về 200 (OK), 201 (Created), 401 (Unauthorized), 409 (Conflict),... đúng theo quy tắc nghiệp vụ.
    * **Headers:** Gắn thêm các header tùy chỉnh (như Token).
    * **Body:** Chứa dữ liệu JSON trả về cho Client.
* Nếu chỉ return một Object bình thường, Spring mặc định trả về mã 200 OK. Nhưng dùng `ResponseEntity`, bạn có thể trả về các mã lỗi cụ thể một cách linh hoạt và chuyên nghiệp.