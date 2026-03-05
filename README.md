# Student Information System (SIS)

Ứng dụng web Java EE đơn giản theo đề thi **Enterprise Application Development in Java EE**.

## 1. Công nghệ

- Java 8+
- Servlet/JSP, JSTL
- Maven
- MySQL 5.7/8.x
- Tomcat 8.5/9/10 (chạy ở chế độ Servlet 3.x)

## 2. Chuẩn bị database

1. Mở MySQL client (MySQL Workbench, DBeaver, dòng lệnh, ...).
2. Chạy file `database.sql` trong thư mục gốc project:

```sql
SOURCE /path/to/EAD Exam/database.sql;
```

3. Mặc định tài khoản kết nối trong `DBUtil` là:

- URL: `jdbc:mysql://localhost:3306/sis`
- User: `root`
- Password: rỗng

Nếu khác, sửa lại trong file `src/main/java/com/example/sis/util/DBUtil.java`.

## 3. Build & deploy

1. Mở terminal tại thư mục `EAD Exam` và chạy:

```bash
mvn clean package
```

2. Lấy file `target/sis.war` deploy vào Tomcat (webapps) hoặc cấu hình artifact trong IntelliJ/NetBeans.
3. Khởi động Tomcat, truy cập:

`http://localhost:8080/sis/`

## 4. Chức năng

- Thêm sinh viên (`+ Student`).
- Thêm điểm cho sinh viên theo môn (`+ Score`).
- Hiển thị danh sách điểm như hình đề bài: Student Id, Student Name, Subject Name, Score1, Score2, Credit, Grade.
- Grade được tính theo công thức: `0.3 * score1 + 0.7 * score2` với bảng quy đổi:
  - 8.0 đến 10: A
  - 6.0 đến 7.9: B
  - 4.0 đến 5.9: D
  - Nhỏ hơn 4.0: F

