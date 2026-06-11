# Chương Trình Quản Lý Thư Viện Sách (Java Swing & SQLite JDBC)

## Giới thiệu

Chương trình quản lý thư viện sách được xây dựng bằng Java Swing cho giao diện người dùng và SQLite JDBC để tương tác với cơ sở dữ liệu SQLite. Ứng dụng cung cấp đầy đủ các chức năng CRUD (Create, Read, Update, Delete) cho quản lý sách, cùng với một bộ lọc tìm kiếm động và thanh trạng thái chi tiết.

![all](images/001.png)

---

## Yêu Cầu Hệ Thống

* **Java Development Kit (JDK):** Phiên bản **21** hoặc mới hơn.
* **Hệ điều hành:** Hỗ trợ đa nền tảng (Windows, macOS, Linux).

---

## Hướng Dẫn Cài Đặt & Khởi Chạy

### Cách 1: Chạy trực tiếp qua Script tự động (Không cần cài Maven/Gradle)

* **Trên Windows:**
  Nhấp đúp chuột vào file `run.bat` (hoặc mở CMD tại thư mục và gõ `run.bat`).
* **Trên macOS / Linux:**
  Mở Terminal tại thư mục dự án và chạy:
  ```bash
  ./run.sh
  ```

*Hệ thống sẽ tự động tải các file thư viện `.jar` cần thiết vào thư mục `lib/` cục bộ, biên dịch tất cả mã nguồn sang thư mục `bin/` và chạy dự án.*

### Cách 2: Chạy thông qua IDE (IntelliJ IDEA, VS Code, NetBeans)

1. Mở IDE của bạn và chọn **Open** hoặc **Import** thư mục dự án (IDE sẽ tự động nhận diện file `pom.xml` để tải thư viện).
2. Mở file [Main.java](src/main/java/com/ptit/Main.java).
3. Nhấp chọn biểu tượng **Run** để chạy trực tiếp ứng dụng.
