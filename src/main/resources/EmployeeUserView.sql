CREATE OR REPLACE VIEW EmployeeUserView AS
SELECT
	e.id AS id,
    e.name AS name,
    e.email AS email,
    e.job AS job,
    e.salary AS salary,
    u.username AS username,
    u.password AS password,
    e.hire_date AS hire_date
FROM
	Employees e
INNER JOIN
	Users u ON e.id = u.employee_id;
