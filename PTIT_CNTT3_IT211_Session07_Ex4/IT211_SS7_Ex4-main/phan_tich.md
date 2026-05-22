# Phân tích: So sánh chiến lược xử lý ngoại lệ

## 1. Đề xuất & So sánh hai chiến lược

| Tiêu chí | `@RestControllerAdvice` (Global Exception Handler) | `@AfterThrowing` (Spring AOP) |
| :--- | :--- | :--- |
| **Phạm vi hoạt động** | Tầng Web/Controller. Đón lõng các ngoại lệ văng ra từ Controller trước khi chúng bị biến thành trang báo lỗi (Whitelabel Error). | Bất cứ đâu (thường dùng ở tầng Service/Repository). Bắt ngay khoảnh khắc hàm thực thi ném ra ngoại lệ. |
| **Khả năng can thiệp đổi cấu trúc JSON trả về** | **Tuyệt vời.** Được thiết kế chuyên biệt để bọc (wrap) ngoại lệ thành các HTTP Response (chỉnh được cả HTTP Status Code và body JSON). | **Không thể.** AOP Aspect chỉ "nhìn thấy" ngoại lệ bay qua nó, chứ không trực tiếp quản lý luồng trả về HTTP của Spring Web. |
| **Khả năng ghi Log ngầm** | Có thể ghi log, nhưng không lấy được chi tiết ngữ cảnh của hàm nội bộ (như tham số đầu vào của hàm ở tầng Service). | **Tuyệt vời.** Lấy được chính xác tên hàm, class, tham số đầu vào (`JoinPoint.getArgs()`) gây ra lỗi để ghi log (Audit Log) cực kỳ chi tiết. |

---

## 2. Lựa chọn công cụ

Dựa vào bảng so sánh trên, sự kết hợp hoàn hảo để "vẹn cả đôi đường" là:

* **Dùng `@RestControllerAdvice` để làm HTTP Response:** Định dạng lại JSON báo lỗi chuẩn mực (`{"status": 404, "message": "Không tìm thấy"}`) và giấu nhẹm StackTrace (chi tiết mã nguồn) đi để bảo mật với phía Client.
* **Dùng `@AfterThrowing` để Audit Log:** Hoạt động ngầm ở tầng Service nội bộ. Khi một hàm nghiệp vụ văng lỗi, nó lập tức ghi lại toàn bộ bối cảnh (thời gian, tên hàm, tham số, nguyên nhân gốc rễ) vào file log để đội dev dễ dàng debug mà không làm "rác" code bằng các khối `try-catch` lồng nhau.