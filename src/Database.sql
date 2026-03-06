CREATE DATABASE  sms_db;
USE sms_db;

INSERT INTO students (first_name, last_name, email, phone, date_of_birth, department, course, gpa, status)
VALUES
('Arjun',   'Sharma',   'arjun.sharma@example.com',   '+919876543210', '2002-05-15', 'Computer Science',    'B.Tech CSE',  8.7, 'ACTIVE'),
('Priya',   'Reddy',    'priya.reddy@example.com',    '+919876543211', '2001-08-22', 'Electronics',         'B.Tech ECE',  7.9, 'ACTIVE'),
('Rahul',   'Verma',    'rahul.verma@example.com',    '+919876543212', '2000-03-10', 'Mechanical',          'B.Tech MECH', 6.5, 'INACTIVE'),
('Sneha',   'Patil',    'sneha.patil@example.com',    '+919876543213', '2002-11-30', 'Computer Science',    'B.Tech CSE',  9.1, 'ACTIVE'),
('Karan',   'Mehta',    'karan.mehta@example.com',    '+919876543214', '2001-06-18', 'Civil',               'B.Tech CIVIL',5.8, 'ACTIVE'),
('Anjali',  'Singh',    'anjali.singh@example.com',   '+919876543215', '2000-01-25', 'Computer Science',    'M.Tech CSE',  8.3, 'GRADUATED'),
('Vikram',  'Nair',     'vikram.nair@example.com',    '+919876543216', '2003-09-05', 'Electronics',         'B.Tech ECE',  7.2, 'ACTIVE'),
('Pooja',   'Iyer',     'pooja.iyer@example.com',     '+919876543217', '2002-04-14', 'Information Tech',    'B.Tech IT',   8.0, 'ACTIVE'),
('Rohit',   'Gupta',    'rohit.gupta@example.com',    '+919876543218', '2001-12-20', 'Mechanical',          'B.Tech MECH', 6.9, 'INACTIVE'),
('Divya',   'Kumar',    'divya.kumar@example.com',    '+919876543219', '2003-07-08', 'Information Tech',    'B.Tech IT',   9.4, 'ACTIVE');


SELECT * FROM students;