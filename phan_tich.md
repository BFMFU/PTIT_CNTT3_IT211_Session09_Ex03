# Phân Tích: Tối Ưu Hiệu Năng Logging Với Parameterized Logging

## Tại sao Parameterized Logging Tối Ưu Hơn String Concatenation?

### 1. **Tránh Bị Evaluate Khi Log Level Không Kích Hoạt**
- **Cách sai (String Concatenation +):**
  ```java
  logger.debug("Bắt đầu cập nhật kho cho SP: " + productId + ", SL: " + qty);
  ```
  Ngay cả khi log level là INFO hoặc WARN (không in DEBUG), máy vẫn phải:
  - Tính toán phép cộng chuỗi
  - Tạo String object trong memory
  - Rồi mới biết rằng không cần in

- **Cách đúng (Parameterized Logging):**
  ```java
  logger.debug("Bắt đầu cập nhật kho cho SP: {}, SL: {}", productId, qty);
  ```
  Khi log level không kích hoạt, logger check nhanh và bỏ qua mà không tính toán tham số.

### 2. **Giảm Áp Lực Garbage Collector (GC)**
- String concatenation tạo ra nhiều String object tạm thời trong memory
- Với hàng trăm class, điều này dẫn đến:
  - Tăng GC pressure
  - GC pause time dài hơn
  - Hệ thống chậm đi

- Parameterized logging chỉ tạo một String duy nhất khi cần, giảm object tạm thời

### 3. **Tính Năng Lazy Evaluation**
- Logger framework (SLF4J/Logback) có cơ chế kiểm tra log level **trước khi** tính toán tham số
- Ví dụ: Nếu log level là INFO, thì DEBUG statements sẽ bị bỏ qua 100% mà không xử lý

### 4. **Hiệu Năng CPU**
```
String Concatenation: CPU phải thực hiện
- Gọi toString() cho từng object
- Tính toán độ dài chuỗi
- Cấp phát memory
- Sao chép từng ký tự
= Tốn CPU + Memory

Parameterized Logging: 
- Nếu log level không kích hoạt: Không làm gì cả ✓
- Nếu log level kích hoạt: Chỉ format khi cần ✓
= Tiết kiệm CPU + Memory
```

## Kết Luận
Sử dụng Parameterized Logging (`logger.info("...", var1, var2)`) thay vì String Concatenation (`logger.info("..." + var1 + var2)`) giúp:
- ✅ Giảm CPU usage
- ✅ Giảm memory allocation
- ✅ Giảm GC pause time
- ✅ Tăng tốc độ hệ thống
- ✅ Tuân theo DRY principle với @Slf4j annotation

