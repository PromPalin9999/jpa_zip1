# jpa_zip1 - Student & Course REST API

Bài tập Spring Boot + JPA: quản lý sinh viên, khóa học, đăng ký học.

## Yêu cầu
- Java 21
- Docker

- Khởi động MySQL (tự tạo database `student_db` và nạp dữ liệu mẫu từ `db/init.sql`):
```
docker compose up -d
```

Ứng dụng chạy tại `http://localhost:8080`.

Muốn nạp lại dữ liệu từ đầu: `docker compose down -v` rồi `docker compose up -d`.

## Cấu hình
- MySQL: `localhost:3307`, database `student_db`, user `root`, password `student123s`

## API

### Sinh viên
| Method | Endpoint | Mô tả |
|---|---|---|
| POST | `/api/students` | Thêm sinh viên |
| GET | `/api/students` | Lấy danh sách |
| GET | `/api/students/{id}` | Lấy theo ID |
| PUT | `/api/students/{id}` | Cập nhật |
| DELETE | `/api/students/{id}` | Xóa |
| GET | `/api/students/search` | Tìm kiếm động + phân trang |

Tham số của `/api/students/search` (đều không bắt buộc): `name`, `ageFrom`, `ageTo`, `emailDomain`, `page`, `size`, `sort`.
Ví dụ: `/api/students/search?name=john&ageFrom=18&ageTo=30&page=0&size=10&sort=name,asc`

### Khóa học
| Method | Endpoint | Mô tả |
|---|---|---|
| GET | `/api/courses` | Danh sách khóa học, có phân trang, lọc `durationGreaterThan` (tùy chọn) |
| GET | `/api/courses/count` | Đếm số khóa học |
| GET | `/api/courses/{courseId}/students` | Sinh viên của một khóa học |

Ví dụ: `/api/courses?page=0&size=5&sort=duration,desc`

### Đăng ký học
| Method | Endpoint | Mô tả |
|---|---|---|
| POST | `/api/students/{studentId}/courses` | Đăng ký nhiều khóa học (body: `[1,2,3]`) |
| GET | `/api/students/{studentId}/courses` | Khóa học của một sinh viên |
| POST | `/api/students/{studentId}/courses/{courseId}` | Đăng ký một khóa học |
| DELETE | `/api/students/{studentId}/courses/{courseId}` | Hủy đăng ký |