INSERT IGNORE INTO category (id, name) VALUES
(1,'Công nghệ thông tin'),
(2,'Khoa học máy tính'),
(3,'Kỹ thuật phần mềm');

INSERT IGNORE INTO course (id, name, image, credits, lecturer, category_id) VALUES
(1,'Lập trình Java','java.jpg',3,'TS. Nguyễn Văn A',1),
(2,'Cơ sở dữ liệu','database.jpg',3,'TS. Trần Thị B',1),
(3,'Mạng máy tính','network.jpg',3,'PGS. Lê Văn C',2),
(4,'Trí tuệ nhân tạo','ai.jpg',4,'GS. Phạm Thị D',2),
(5,'Phát triển Web','web.jpg',3,'TS. Hoàng Văn E',3),
(6,'Kiểm thử phần mềm','testing.jpg',2,'TS. Vũ Thị F',3),
(7,'An toàn thông tin','security.jpg',3,'PGS. Đặng Văn G',1),
(8,'Điện toán đám mây','cloud.jpg',3,'TS. Bùi Thị H',2),
(9,'Học máy','ml.jpg',4,'GS. Lý Văn I',2),
(10,'Thiết kế UI/UX','uiux.jpg',2,'TS. Trịnh Thị J',3),
(11,'DevOps','devops.jpg',3,'TS. Cao Văn K',3),
(12,'Lập trình di động','mobile.jpg',3,'TS. Mai Thị L',1);
