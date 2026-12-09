# CINEMODE

CINEMODE là ứng dụng đặt vé xem phim, gồm ứng dụng di động Flutter và API backend Spring Boot. Ứng dụng hỗ trợ duyệt phim, xem lịch chiếu, chọn ghế, quản lý tài khoản và voucher; backend cũng cung cấp các chức năng quản trị phim, lịch chiếu và doanh thu.

## Công nghệ

- **Ứng dụng:** Flutter / Dart, hỗ trợ Android, iOS, web và desktop theo các nền tảng Flutter trong dự án.
- **Backend:** Java 21, Spring Boot 3.5, Maven.
- **Cơ sở dữ liệu:** MySQL.

## Cấu trúc dự án

```text
.
├── be/
│   └── backend-springboot-moblie/   # Spring Boot API
├── fe/
│   └── home/                        # Ứng dụng Flutter
└── README.md
```

## Yêu cầu

- Flutter SDK có Dart **3.9 trở lên**.
- JDK **21**.
- MySQL.

Backend dùng Maven Wrapper đi kèm dự án nên không cần cài Maven riêng.

## Chạy backend

1. Tạo cơ sở dữ liệu MySQL, ví dụ `demo_mobile`.
2. Tạo tệp cục bộ `be/backend-springboot-moblie/src/main/resources/application.yaml`. Tệp này không được commit; điền thông tin môi trường của bạn:

   ```yaml
   server:
     port: 6969
     servlet:
       context-path: /mobile

   spring:
     datasource:
       url: ${DB_URL:jdbc:mysql://localhost:3306/demo_mobile}
       username: ${DB_USERNAME:root}
       password: ${DB_PASSWORD}
     jpa:
       hibernate:
         ddl-auto: update
     mail:
       host: smtp.gmail.com
       port: 587
       username: ${MAIL_USERNAME:}
       password: ${MAIL_PASSWORD:}
       properties:
         mail:
           smtp:
             auth: true
             starttls:
               enable: true

   jwt:
     signerKey: ${JWT_SIGNER_KEY}

   app:
     mail:
       from: ${MAIL_FROM:}
   ```

   Đặt các biến môi trường `DB_PASSWORD` và `JWT_SIGNER_KEY` trước khi chạy. Nếu dùng tính năng gửi email, cấu hình thêm `MAIL_USERNAME`, `MAIL_PASSWORD` và `MAIL_FROM`. Không dùng thông tin đăng nhập thật trong tệp được đưa lên Git.

3. Khởi động backend từ thư mục `be/backend-springboot-moblie`:

   ```bash
   # Windows PowerShell
   .\mvnw.cmd spring-boot:run

   # macOS / Linux
   ./mvnw spring-boot:run
   ```

API chạy tại `http://localhost:6969/mobile`.

### Dữ liệu mẫu

Sau lần khởi động đầu tiên để JPA tạo/cập nhật bảng, có thể nạp dữ liệu mẫu bằng script [insert_data.sql](be/backend-springboot-moblie/src/main/resources/sql/insert_data.sql) vào cơ sở dữ liệu `demo_mobile`. Script thêm các bản ghi mẫu; không chạy lặp lại trên cùng một cơ sở dữ liệu nếu chưa kiểm tra dữ liệu hiện có.

## Chạy ứng dụng Flutter

Từ thư mục `fe/home`:

```bash
flutter pub get
flutter run
```

Ứng dụng hiện cấu hình API mặc định tại máy chủ triển khai. Để kết nối backend đang chạy trên máy của bạn, cập nhật URL trong [dio_client.dart](fe/home/lib/api/dio_client.dart):

- Android Emulator: `http://10.0.2.2:6969/mobile`
- iOS Simulator hoặc web trên cùng máy: `http://localhost:6969/mobile`
- Thiết bị thật: dùng địa chỉ IP LAN của máy chạy backend, ví dụ `http://192.168.x.x:6969/mobile`; hai thiết bị cần cùng mạng.

## Kiểm tra

```bash
# Flutter
cd fe/home
flutter analyze
flutter test

# Backend (Windows PowerShell)
cd ..\..\be\backend-springboot-moblie
.\mvnw.cmd test
```

## Ghi chú

- Tệp cấu hình backend, thông tin xác thực, khóa ký JWT và khóa ký ứng dụng không nên đưa lên Git.
- Backend dùng cổng `6969` và context path `/mobile` theo cấu hình mặc định ở trên.