# TrustNet Android

## Chạy API kết nối Neon

Cần Node.js 22 và PostgreSQL trên Neon. Trong thư mục `server`, sao chép `.env.example` thành `.env` và đặt `NEON_CONNECTION_STRING`. Biến này chỉ dùng trên server.

```powershell
cd server
npm ci
node --env-file=.env index.mjs --migrate
npm start
```

Mặc định API lắng nghe trên `127.0.0.1:8787`. Kiểm tra bằng `GET /health`. Migration thêm mật khẩu, phiên và chủ sở hữu lịch sử. Dữ liệu lịch sử cũ chưa có chủ sở hữu được giữ lại và không hiển thị trong tài khoản. Tài khoản cũ chưa có mật khẩu cần luồng đặt lại mật khẩu trước khi đăng nhập.

Để khách đăng ký trên điện thoại, triển khai dịch vụ trong `server/` với URL HTTPS, chạy migration trên Neon và kiểm tra `GET /health`. Đặt `TRUSTNET_API_URL` thành URL dịch vụ đó trước khi build APK. `127.0.0.1` chỉ dùng khi chạy API cục bộ và chuyển tiếp cổng qua ADB.

## Chạy Android

Nhánh `android` giữ mã nguồn và bản build Android riêng. Cấu hình mặc định dùng API HTTPS `https://trustnet-ios.netlify.app/api`, cùng backend Neon với bản iPhone. Khi test trên điện thoại thật, không dùng địa chỉ `10.0.2.2` của máy giả lập. Sau khi đổi URL API, cần build và cài lại APK; APK cũ không tự nhận cấu hình mới.

Mở thư mục gốc bằng Android Studio với Gradle 9.3.1 và SDK 36.1. Trình giả lập dùng `http://10.0.2.2:8787`. Với thiết bị qua USB, chạy `adb reverse tcp:8787 tcp:8787`, đặt `TRUSTNET_API_URL=http://127.0.0.1:8787` trong `.env` ở thư mục gốc rồi build lại. Bản phát hành cần URL HTTPS của API và thông tin ký release. Dùng `gradle testDebugUnitTest assembleDebug` để test và build.

Nhập khóa Gemini trong Cá nhân để bật phân tích trong phiên hiện tại. Khi thử nghiệm cục bộ có thể đặt `GEMINI_API_KEY` trong `.env` Android. Khóa cấu hình lúc build có thể đọc được từ APK, vì vậy hãy để trống khi phân phối. Ứng dụng ưu tiên Gemini 2.5 Flash-Lite, dùng 3.1 Flash-Lite khi khóa không có quyền dùng 2.5.

TrustCheck phân tích dấu hiệu từ link, tin nhắn, số điện thoại và ảnh. TrustAI sàng lọc ảnh và video tối đa 10 MB. Hai chức năng này không xác thực chủ sở hữu tên miền hay nguồn gốc nội dung.


## Triển khai bản web trên Netlify

Import repo này vào Netlify, chọn nhánh production `main` và giữ Base directory ở gốc repo. `netlify.toml` xuất bản thư mục `web/` và gắn Node.js Function vào `/api/*`.

Netlify cài dependency từ `package.json` và `package-lock.json` ở gốc repo, rồi chạy `npm run build`. Dependency `pg` phải nằm ở gốc để được đóng gói cùng Function; chỉ cài trong `server/` sẽ làm API lỗi `ERR_MODULE_NOT_FOUND` khi khởi động. Cấu hình `external_node_modules = ["pg"]` giữ nguyên gói PostgreSQL trong artifact của Function.

1. Đặt `NEON_CONNECTION_STRING` và `GEMINI_API_KEY` trong Environment variables với phạm vi Functions. Dùng thông tin mới nếu giá trị cũ từng được chia sẻ.
2. Áp dụng `server/schema.sql` trên branch Neon muốn dùng, hoặc chạy `node --env-file=.env index.mjs --migrate` từ thư mục `server/` sau khi cài dependency. Kiểm tra schema và sao lưu trước khi chạy trên dữ liệu hiện có.
3. Deploy và mở `/api/health` để kiểm tra Neon. Thử đăng ký, đăng nhập, phân tích bằng Gemini và mở lịch sử từ một phiên đăng nhập khác.

Tệp lớn hơn 10 MiB bị loại khi chọn. Với Gemini dùng chung qua Netlify, kích thước tệp tối đa là 4 MB để chừa chỗ cho Base64 và JSON. Gemini dùng khóa cá nhân gọi trực tiếp từ trình duyệt và vẫn nhận tệp đến 10 MiB.
