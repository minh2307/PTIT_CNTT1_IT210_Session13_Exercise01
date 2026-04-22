hibernate.dialect:
Xác định loại DB
* Quyết định:
* Cú pháp SQL
* Mapping kiểu dữ liệu
* Cách generate query
  * Thiếu → Hibernate không build được → app crash
spring.jpa.hibernate.ddl-auto:
* Điều khiển tự động tạo/cập nhật schema DB
Dựa trên:
* @Entity
* @Table
* @Column
Sinh:
CREATE TABLE
ALTER TABLE