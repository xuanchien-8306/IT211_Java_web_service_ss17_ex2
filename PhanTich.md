# PHÂN TÍCH LỖI JWT AUTHENTICATION FILTER

## 1. Vấn đề trong mã nguồn

Trong phương thức `doFilterInternal()`, hệ thống thực hiện kiểm tra JWT như sau:

```java
if (StringUtils.hasText(jwt) && tokenProvider.validateToken(jwt, null))
```

Tuy nhiên, theo thiết kế thông thường của `JwtTokenProvider`, phương thức:

```java
validateToken(String token, UserDetails userDetails)
```

cần một đối tượng `UserDetails` hợp lệ để thực hiện các bước kiểm tra:

* Username trong token có khớp với username của người dùng hay không.
* Token có hết hạn hay không.
* Chữ ký (Signature) của token có hợp lệ hay không.

Ví dụ:

```java
return username.equals(userDetails.getUsername())
       && !isTokenExpired(token);
```

Trong đoạn mã lỗi, tham số thứ hai được truyền là:

```java
null
```

Khi đó:

```java
userDetails.getUsername()
```

không thể thực hiện được.

Điều này dẫn đến một trong hai trường hợp:

* `validateToken()` trả về `false`.
* Phát sinh `NullPointerException`.

Kết quả là điều kiện `if` không được thỏa mãn và Spring Security không thiết lập thông tin xác thực vào `SecurityContextHolder`.

---

## 2. Hậu quả

Do `SecurityContextHolder` không chứa Authentication hợp lệ:

```java
SecurityContextHolder.getContext().setAuthentication(...)
```

không được gọi.

Spring Security xem request là chưa xác thực và trả về:

```text
403 Forbidden
```

hoặc

```text
401 Unauthorized
```

mặc dù JWT gửi lên hoàn toàn hợp lệ.

---

## 3. Giải pháp

Quy trình đúng phải là:

1. Lấy JWT từ Header.
2. Trích xuất username từ JWT.
3. Tải UserDetails từ Database hoặc UserDetailsService.
4. Gọi:

```java
tokenProvider.validateToken(jwt, userDetails)
```

5. Nếu hợp lệ thì tạo Authentication.
6. Đưa Authentication vào SecurityContextHolder.

Sau khi SecurityContextHolder được thiết lập thành công, Spring Security sẽ nhận diện được người dùng và cho phép truy cập các API được bảo vệ.
