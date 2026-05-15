package com.session02_bai3;

public class PhanTich_GiaiThich {
}


// --- 1. Vai trò của HTTP Status Codes ---
// Là bộ quy chuẩn giao tiếp giúp Client biết ngay trạng thái xử lý của Server (ví dụ: 200, 400, 500)
// Giúp API vững chắc vì Client biết cách phản ứng chuẩn xác mà không cần bóc đọc dữ liệu bên trong.

// --- 2. Trả về null vs 404 NOT_FOUND ---
// Trả về null: Server dễ hiểu lầm là 200 OK (thành công nhưng data rỗng), Client lấy data ra dùng sẽ bị crash app (NullPointerException).
// Trả về 404 (ResponseEntity): Báo lỗi chuẩn xác, Client nhận được mã sẽ ngưng đọc data và hiển thị thông báo an toàn cho người dùng.

// --- 3. Jackson Dataformat XML & Content Negotiation ---
// Mặc định Spring Boot chỉ biết đóng gói dữ liệu thành JSON.
// Phải có Jackson XML làm "thợ phiên dịch" thì Server mới biết cách chuyển Java Object thành định dạng XML khi Client yêu cầu.



