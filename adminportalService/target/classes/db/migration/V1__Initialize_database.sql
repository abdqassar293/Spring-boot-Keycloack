CREATE TABLE account
(
    msisdn     VARCHAR(20) PRIMARY KEY,
    email      VARCHAR(100) NOT NULL,
    password   VARCHAR(255) NOT NULL,
    first_name VARCHAR(50)  NOT NULL,
    last_name  VARCHAR(50)  NOT NULL,
    locked     BOOLEAN DEFAULT FALSE,
    user_type  VARCHAR(20)
);


INSERT INTO account (msisdn, email, password, first_name, last_name, locked, user_type)
VALUES ('0910000000', 'abd.kassar10@outlook.com', '1234', 'Abd', 'Kassar', FALSE, 'admin'),
       ('0910000002', 'user2@example.com', '1234', 'John', 'Doe', FALSE, 'customer'),
       ('0910000003', 'user3@example.com', '1234', 'Jane', 'Smith', FALSE, 'customer'),
       ('0910000004', 'user4@example.com', '1234', 'Mike', 'Williams', FALSE, 'customer'),
       ('0910000005', 'user5@example.com', '1234', 'Alice', 'Johnson', FALSE, 'customer'),
       ('0910000006', 'user6@example.com', '1234', 'Bob', 'Harris', FALSE, 'customer'),
       ('0910000007', 'user7@example.com', '1234', 'Charlie', 'Brown', FALSE, 'customer'),
       ('0910000008', 'user8@example.com', '1234', 'Emily', 'Clark', FALSE, 'customer'),
       ('0910000009', 'user9@example.com', '1234', 'Olivia', 'Miller', FALSE, 'customer'),
       ('0910000001', 'user1@example.com', '1234', 'Sophia', 'Garcia', FALSE, 'customer');