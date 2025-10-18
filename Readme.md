-- CREATE TABLE department(
-- 	dept_id SERIAL PRIMARY KEY,
-- 	dept_name VARCHAR(50) NOT NULL,
-- 	location VARCHAR(100)
-- );

-- create table employee(
-- 	emp_id serial primary key,
-- 	first_name varchar(50) not null,
-- 	last_name varchar(50) not null,
-- 	email varchar(100) unique,
-- 	salary decimal (10,2),
-- 	dept_id integer not null,
-- 	hire_date DATE DEFAULT CURRENT_DATE,

-- 	FOREIGN KEY(dept_id) REFERENCES department(dept_id)
-- 	ON DELETE RESTRICT
-- 	ON UPDATE CASCADE


-- );


-- INSERT into department(dept_name,location)
-- values(
-- 	('HR','Building A'),
-- 	('Eng','Building B')
-- );

-- INSERT INTO department (dept_name, location) VALUES
-- ('HR', 'Building A'),
-- ('Engineering', 'Building B'),
-- ('Sales', 'Building C'),
-- ('Marketing', 'Building A');

-- INSERT INTO employee (first_name,last_name,email,salary,dept_id)
-- values ('John', 'Doe', 'john.doe@company.com', 75000.00, 1),
-- ('Jane', 'Smith', 'jane.smith@company.com', 85000.00, 2),
-- ('Mike', 'Johnson', 'mike.j@company.com', 65000.00, 3),
-- ('Sarah', 'Wilson', 'sarah.w@company.com', 90000.00, 2),
-- ('Tom', 'Brown', 'tom.brown@company.com', 70000.00, 1);



select e.emp_id,e.first_name,e.last_name,e.salary,d.dept_name FROM employee e
Join department d  On e.dept_id = d.dept_id;
