package com.Ss9.Ex4;

public class PhanTich {
// Phân tích 2 giải pháp:

// Giải pháp 1: Dùng thẻ <input type="hidden"> (Client-side state)
// Cách hoạt động:
// Khi người dùng nhấn "Tiếp", dữ liệu của Bước 1 được lưu vào các thẻ hidden trong form của Bước 2
// Dữ liệu được truyền qua lại giữa các view thông qua request (POST/GET)

// Ưu điểm:
// Không tốn bộ nhớ server
// Không lo tràn RAM vì server không lưu gì

// Nhược điểm:
// Bảo mật kém
// Người dùng có thể F12 sửa dữ liệu trước khi submit
// Form dài sẽ làm HTML cồng kềnh

// Giải pháp 2: Dùng @SessionAttributes (Server-side state)
// Cách hoạt động:
// Sử dụng annotation @SessionAttributes trong Controller
// Dữ liệu từ Bước 1 được lưu vào session trên server
// Đến bước cuối thì lấy từ session để lưu DB

// Ưu điểm:
// Bảo mật tốt hơn
// Người dùng không thể can thiệp dữ liệu
// Code sạch và chuyên nghiệp hơn

// Nhược điểm:
// Tốn RAM server nếu nhiều user
// Session bị treo nếu user bỏ dở

// Lời khuyên:
// Nên kết hợp thêm các cách tối ưu:

// 1. Time-out Session:
// Giảm thời gian tồn tại (10-15 phút)
// Server tự dọn session rác

// 2. Database tạm (Draft):
// Lưu dữ liệu vào bảng Draft với status = 'pending'
// Hoàn tất thì update thành 'completed'
// Giải pháp này xử lý tốt khi nhiều user

// So sánh chi tiết:

// 1. Bảo mật:
// Hidden Input: Thấp, dễ bị sửa bằng F12
// Session: Cao, dữ liệu nằm ở server

// 2. Độ phức tạp:
// Hidden Input: Dễ code nhưng khó quản lý khi nhiều field
// Session: Code sạch hơn, quản lý object tốt hơn

// 3. RAM server:
// Hidden Input: Không ảnh hưởng
// Session: Có thể gây tràn RAM nếu nhiều user

// Kết luận:
// Nên dùng @SessionAttributes nếu ưu tiên bảo mật

// Giải pháp tốt nhất:
// Kết hợp Session + Database Draft
// Vừa an toàn vừa tránh tràn RAM
// Có thể tiếp tục dữ liệu nếu user quay lại
}
