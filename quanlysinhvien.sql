create database demojava2;
go
use demojava2
CREATE TABLE sinh_vien (
    id INT IDENTITY(1,1) PRIMARY KEY,
    ho_ten NVARCHAR(100) NOT NULL,
    ngay_sinh DATE NOT NULL,
    dia_chi NVARCHAR(255)
);
go
INSERT INTO sinh_vien (ho_ten, ngay_sinh, dia_chi)
VALUES 
    (N'Nguyễn Văn An', '2003-05-15', N'Hà Nội'),
    (N'Trần Thị Bình', '2002-08-20', N'TP.HCM'),
    (N'Lê Văn Cường', '2003-11-10', N'Đà Nẵng');
	go