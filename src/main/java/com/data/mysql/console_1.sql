
alter table customer
add column passWord varchar(50) not null ;

delimiter $$
create procedure login(
    userName varchar(100),
    passWord varchar(50)
)
begin
    select * from customer c where c.userName = userName and c.passWord=passWord limit 1;
end ;
delimiter $$
INSERT INTO customer (userName, passWord, phone, address, gender, email, role) VALUES
                                                                                   ('admin', 'admin123', '0123456789', '123 Admin St', 'Male', 'admin@example.com', 'ADMIN'),
                                                                                   ('user', 'user123', '0987654321', '456 User St', 'Female', 'user@example.com', 'USER');