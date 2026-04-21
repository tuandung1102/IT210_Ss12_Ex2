# Phân tích quản lý Dependency trong Spring Boot

## 1. Vì sao không cần ghi version?

Trong Spring Boot, chúng ta thường KHÔNG cần ghi rõ version cho các thư viện thuộc hệ sinh thái Spring vì:

- Spring Boot sử dụng cơ chế **Dependency Management**
- Nó quản lý version tập trung thông qua:
    - spring-boot-dependencies (BOM - Bill of Materials)

## 2. Cách hoạt động

Khi thêm dependency như:
implementation 'org.springframework.boot:spring-boot-starter-web'

→ Spring Boot tự chọn version phù hợp cho:
- spring-web
- spring-core
- jackson
- tomcat
  ...

## 3. Lợi ích

- Tránh xung đột version (dependency conflict)
- Đảm bảo các thư viện tương thích với nhau
- Không cần nhớ version thủ công
- Dễ nâng cấp (chỉ cần đổi version Spring Boot)

=> Đây là điểm mạnh giúp Spring Boot đơn giản hóa việc quản lý thư viện.