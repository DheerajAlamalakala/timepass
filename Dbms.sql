-- 1. Create EMP table
CREATE TABLE EMP (
  EMPNO  NUMBER(6),
  ENAME  VARCHAR2(20),
  JOB    VARCHAR2(10),
  MGRID  NUMBER(6),
  DEPTNO NUMBER(3),
  SAL    NUMBER(7,2)
);

-- 2. Add nullable numeric commission column
ALTER TABLE EMP ADD (COMMISSION NUMBER(7,2));

-- 3. Modify JOB column size
ALTER TABLE EMP MODIFY (JOB VARCHAR2(20));

-- 4. Create DEPT table with primary key
CREATE TABLE DEPT (
  DEPTNO NUMBER(3) PRIMARY KEY,
  DNAME  VARCHAR2(10),
  LOC    VARCHAR2(10)
);

-- 5. Add primary key and foreign key on EMP
ALTER TABLE EMP ADD CONSTRAINT pk_emp PRIMARY KEY (EMPNO);
ALTER TABLE EMP ADD CONSTRAINT fk_emp_dept FOREIGN KEY (DEPTNO) REFERENCES DEPT(DEPTNO);

-- 6. Add check constraint EMPNO > 100
ALTER TABLE EMP ADD CONSTRAINT chk_empno_gt_100 CHECK (EMPNO > 100);

-- 7. NOT NULL on SAL with default 5000
ALTER TABLE EMP MODIFY (SAL NUMBER(7,2) DEFAULT 5000 NOT NULL);

-- 8. Add DOB and DOJ, then drop DOJ
ALTER TABLE EMP ADD (DOB DATE, DOJ DATE);
ALTER TABLE EMP DROP COLUMN DOJ;

-- 9. Copy to EMP1 and EMP2, drop EMP1, truncate EMP2
CREATE TABLE EMP1 AS SELECT * FROM EMP;
CREATE TABLE EMP2 AS SELECT * FROM EMP;
DROP TABLE EMP1;
TRUNCATE TABLE EMP2;
-- 1. Insert 5 records into DEPT
INSERT INTO DEPT VALUES (10, 'ACCOUNTING', 'NEW YORK');
INSERT INTO DEPT VALUES (20, 'RESEARCH', 'DALLAS');
INSERT INTO DEPT VALUES (30, 'SALES', 'CHICAGO');
INSERT INTO DEPT VALUES (40, 'OPERATIONS', 'BOSTON');
INSERT INTO DEPT VALUES (50, 'HR', 'AUSTIN');

-- 2. Insert 11 records into EMP (sample rows)
INSERT INTO EMP (EMPNO, ENAME, JOB, MGRID, DEPTNO, SAL, COMMISSION, DOB)
VALUES (101, 'SMITH', 'CLERK', 106, 20, 800, NULL, TO_DATE('17-12-1980', 'DD-MM-YYYY'));
-- Repeat with distinct EMPNO (> 100) and valid DEPTNO for all 11 rows

-- 3. Set commission to 1000 for clerks
UPDATE EMP
SET COMMISSION = 1000
WHERE UPPER(JOB) = 'CLERK';

-- 4. Delete employees whose job is Admin
DELETE FROM EMP
WHERE UPPER(JOB) = 'ADMIN';

-- 5. Delete DEPT rows where DEPTNO = 10 (remove referencing EMP rows first if FK exists)
DELETE FROM DEPT
WHERE DEPTNO = 10;
-- 1. Sort by salary descending
SELECT * FROM EMPLOYEES ORDER BY SALARY DESC;

-- 2. Department 30 employees
SELECT * FROM EMPLOYEES WHERE DEPARTMENT_ID = 30;

-- 3. Unique department numbers
SELECT DISTINCT DEPARTMENT_ID FROM EMPLOYEES;

-- 4. Name, salary, and 15% raise labeled pay_hike
SELECT FIRST_NAME, SALARY, SALARY * 1.15 AS pay_hike FROM EMPLOYEES;

-- 5. Salary between 5000 and 7500
SELECT * FROM EMPLOYEES WHERE SALARY BETWEEN 5000 AND 7500;

-- 6. Department 10 or 20 sorted alphabetically by name
SELECT * FROM EMPLOYEES
WHERE DEPARTMENT_ID IN (10, 20)
ORDER BY FIRST_NAME ASC;

-- 7. Employees with no commission
SELECT FIRST_NAME FROM EMPLOYEES WHERE COMMISSION_PCT IS NULL;

-- 8. 5-character names starting with 'S'
SELECT * FROM EMPLOYEES WHERE FIRST_NAME LIKE 'S____';

-- 9. Joining date in 1998
SELECT HIRE_DATE FROM EMPLOYEES
WHERE HIRE_DATE >= TO_DATE('01-01-1998', 'DD-MM-YYYY')
  AND HIRE_DATE <  TO_DATE('01-01-1999', 'DD-MM-YYYY');

-- 10. Salary strictly between 5000 and 6000
SELECT FIRST_NAME FROM EMPLOYEES WHERE SALARY > 5000 AND SALARY < 6000;
-- 1. Total records
SELECT COUNT(*) FROM EMPLOYEES;

-- 2. Total and average salary
SELECT SUM(SALARY), AVG(SALARY) FROM EMPLOYEES;

-- 3. Max and min salary with aliases
SELECT MAX(SALARY) AS max_salary, MIN(SALARY) AS min_salary FROM EMPLOYEES;

-- 4. Number of unique departments
SELECT COUNT(DISTINCT DEPARTMENT_ID) FROM EMPLOYEES;

-- 5. Job-wise sum, avg, max, min salary
SELECT JOB_ID, SUM(SALARY), AVG(SALARY), MAX(SALARY), MIN(SALARY)
FROM EMPLOYEES
GROUP BY JOB_ID;

-- 6. Max salary per department where max > 2000
SELECT DEPARTMENT_ID, MAX(SALARY)
FROM EMPLOYEES
GROUP BY DEPARTMENT_ID
HAVING MAX(SALARY) > 2000;

-- 7. Job-wise stats in dept 10 with avg > 1000, ordered by sum desc
SELECT JOB_ID, SUM(SALARY), AVG(SALARY), MAX(SALARY), MIN(SALARY)
FROM EMPLOYEES
WHERE DEPARTMENT_ID = 10
GROUP BY JOB_ID
HAVING AVG(SALARY) > 1000
ORDER BY SUM(SALARY) DESC;
-- 1. Employee name concatenated with employee ID
SELECT FIRST_NAME || ' - ' || EMPLOYEE_ID AS name_id FROM EMPLOYEES;

-- 2. First half uppercase, second half lowercase
SELECT SUBSTR(FIRST_NAME, 1, FLOOR(LENGTH(FIRST_NAME)/2)) ||
       LOWER(SUBSTR(FIRST_NAME, FLOOR(LENGTH(FIRST_NAME)/2) + 1)) AS mixed_case
FROM EMPLOYEES;

-- 3. Full month name of 14-OCT-09
SELECT TO_CHAR(TO_DATE('14-OCT-09', 'DD-MON-RR'), 'MONTH') AS month_name FROM DUAL;

-- 4. Hire date formatted as dd-mm-yy
SELECT TO_CHAR(HIRE_DATE, 'dd-mm-yy') AS formatted_hire_date FROM EMPLOYEES;

-- 5. Date two months after hire date
SELECT ADD_MONTHS(HIRE_DATE, 2) AS plus_two_months FROM EMPLOYEES;

-- 6. Last date of the month for 05-OCT-09
SELECT LAST_DAY(TO_DATE('05-OCT-09', 'DD-MON-RR')) AS last_day_oct FROM DUAL;

-- 7. Hire date rounded by month and by year
SELECT ROUND(HIRE_DATE, 'MONTH') AS round_month,
       ROUND(HIRE_DATE, 'YEAR')  AS round_year
FROM EMPLOYEES;

-- 8. Commission or 'No Commission'
SELECT NVL(TO_CHAR(COMMISSION_PCT), 'No Commission') AS comm_status FROM EMPLOYEES;
-- 1. Third highest paid employee salary
SELECT MAX(SALARY) AS third_highest_sal
FROM EMPLOYEES
WHERE SALARY < (
  SELECT MAX(SALARY) FROM EMPLOYEES
  WHERE SALARY < (SELECT MAX(SALARY) FROM EMPLOYEES)
);

-- 2. Salary > min company salary and job title starts with 'I' (via JOBS table)
SELECT E.FIRST_NAME, E.SALARY
FROM EMPLOYEES E
JOIN JOBS J ON E.JOB_ID = J.JOB_ID
WHERE E.SALARY > (SELECT MIN(SALARY) FROM EMPLOYEES)
  AND J.JOB_TITLE LIKE 'I%';

-- 3. Employees earning more than ANY employee in department 30
SELECT *
FROM EMPLOYEES
WHERE SALARY > ANY (
  SELECT SALARY FROM EMPLOYEES WHERE DEPARTMENT_ID = 30
);

-- 4. Same job as 'Jones' and salary >= 'Ford'
SELECT *
FROM EMPLOYEES
WHERE JOB_ID = (SELECT JOB_ID FROM EMPLOYEES WHERE LAST_NAME = 'Jones')
  AND SALARY >= (SELECT SALARY FROM EMPLOYEES WHERE LAST_NAME = 'Ford');

-- 5. Salary greater than max salary of departments 20 and 30
SELECT FIRST_NAME
FROM EMPLOYEES
WHERE SALARY > (
  SELECT MAX(SALARY) FROM EMPLOYEES WHERE DEPARTMENT_ID IN (20, 30)
);

-- 6. Max salary of departments where max salary > 9000
SELECT DEPARTMENT_ID, MAX(SALARY) AS max_sal
FROM EMPLOYEES
GROUP BY DEPARTMENT_ID
HAVING MAX(SALARY) > 9000;

-- 7. Create EMPLOYEE table like EMPLOYEES and insert rows using SELECT
CREATE TABLE EMPLOYEE AS SELECT * FROM EMPLOYEES WHERE 1 = 0;
INSERT INTO EMPLOYEE SELECT * FROM EMPLOYEES;

-- 8. Create MANAGER table from EMPLOYEES with only managers
CREATE TABLE MANAGER AS
SELECT *
FROM EMPLOYEES
WHERE EMPLOYEE_ID IN (
  SELECT DISTINCT MANAGER_ID FROM EMPLOYEES WHERE MANAGER_ID IS NOT NULL
);
-- 1. Left outer join of EMPLOYEES and DEPARTMENTS
SELECT E.*, D.DEPARTMENT_NAME, D.MANAGER_ID AS DEPT_MGR, D.LOCATION_ID
FROM EMPLOYEES E
LEFT OUTER JOIN DEPARTMENTS D
  ON E.DEPARTMENT_ID = D.DEPARTMENT_ID;

-- 2. Full outer join for employee name and department name
SELECT E.FIRST_NAME, D.DEPARTMENT_NAME
FROM EMPLOYEES E
FULL OUTER JOIN DEPARTMENTS D
  ON E.DEPARTMENT_ID = D.DEPARTMENT_ID;

-- 3. Employee name, salary, and manager's name (self-join)
SELECT E.FIRST_NAME AS EMP_NAME, E.SALARY, M.FIRST_NAME AS MGR_NAME
FROM EMPLOYEES E
LEFT JOIN EMPLOYEES M
  ON E.MANAGER_ID = M.EMPLOYEE_ID;

-- 4. Employee details and department info for every department (even with no employees)
SELECT E.FIRST_NAME, E.JOB_ID, E.EMPLOYEE_ID, D.DEPARTMENT_NAME, L.CITY
FROM EMPLOYEES E
RIGHT OUTER JOIN DEPARTMENTS D
  ON E.DEPARTMENT_ID = D.DEPARTMENT_ID
LEFT JOIN LOCATIONS L
  ON D.LOCATION_ID = L.LOCATION_ID;

-- 5. Employees who draw the same salary
SELECT E1.*
FROM EMPLOYEES E1
WHERE EXISTS (
  SELECT 1 FROM EMPLOYEES E2
  WHERE E1.SALARY = E2.SALARY AND E1.EMPLOYEE_ID <> E2.EMPLOYEE_ID
);

-- 6. Employees who did not change their job at least once (Set Operator)
SELECT EMPLOYEE_ID FROM EMPLOYEES
MINUS
SELECT EMPLOYEE_ID FROM JOB_HISTORY;

-- 7. Employees whose current JOB_ID matches a previous one (Set Operator)
SELECT EMPLOYEE_ID, JOB_ID FROM EMPLOYEES
INTERSECT
SELECT EMPLOYEE_ID, JOB_ID FROM JOB_HISTORY;

-- 8. Current and previous job details (Set Operator)
SELECT EMPLOYEE_ID, JOB_ID, DEPARTMENT_ID, 'CURRENT' AS RECORD_TYPE FROM EMPLOYEES
UNION
SELECT EMPLOYEE_ID, JOB_ID, DEPARTMENT_ID, 'PREVIOUS' AS RECORD_TYPE FROM JOB_HISTORY;
-- 1. View for department 10 with WITH CHECK OPTION
CREATE OR REPLACE VIEW V_EMP_DEPT10 AS
SELECT EMPLOYEE_ID, FIRST_NAME, SALARY, DEPARTMENT_ID
FROM EMPLOYEES
WHERE DEPARTMENT_ID = 10
WITH CHECK OPTION;

-- 2. Read-only view of employee name and department name
CREATE OR REPLACE VIEW V_EMP_DEPT_RO AS
SELECT E.FIRST_NAME, D.DEPARTMENT_NAME
FROM EMPLOYEES E
JOIN DEPARTMENTS D ON E.DEPARTMENT_ID = D.DEPARTMENT_ID
WITH READ ONLY;

-- 3. Display all user views
SELECT VIEW_NAME, TEXT FROM USER_VIEWS;

-- 4. DML on views
INSERT INTO V_EMP_DEPT10 (EMPLOYEE_ID, FIRST_NAME, SALARY, DEPARTMENT_ID)
VALUES (999, 'Alex', 4500, 10);

UPDATE V_EMP_DEPT10 SET SALARY = 4800 WHERE EMPLOYEE_ID = 999;
DELETE FROM V_EMP_DEPT10 WHERE EMPLOYEE_ID = 999;
-- Sequence and Index examples
CREATE SEQUENCE EMP_SEQ START WITH 1000 INCREMENT BY 1 NOCACHE;
CREATE INDEX IDX_EMP_SAL ON EMPLOYEES(SALARY);

-- 1. Retrieve employee name, hire date, and job by input number
SET SERVEROUTPUT ON;
DECLARE
  v_empno EMPLOYEES.EMPLOYEE_ID%TYPE := &emp_id;
  v_name  EMPLOYEES.FIRST_NAME%TYPE;
  v_hire  EMPLOYEES.HIRE_DATE%TYPE;
  v_job   EMPLOYEES.JOB_ID%TYPE;
BEGIN
  SELECT FIRST_NAME, HIRE_DATE, JOB_ID
  INTO v_name, v_hire, v_job
  FROM EMPLOYEES
  WHERE EMPLOYEE_ID = v_empno;

  DBMS_OUTPUT.PUT_LINE(v_name || ' | ' || v_hire || ' | ' || v_job);
END;
/

-- 2. Calculate tax of employee
DECLARE
  v_empno EMPLOYEES.EMPLOYEE_ID%TYPE := &emp_id;
  v_sal   EMPLOYEES.SALARY%TYPE;
  v_tax   NUMBER(10,2);
BEGIN
  SELECT SALARY INTO v_sal FROM EMPLOYEES WHERE EMPLOYEE_ID = v_empno;

  IF v_sal > 10000 THEN
    v_tax := v_sal * 0.20;
  ELSIF v_sal >= 5000 THEN
    v_tax := v_sal * 0.10;
  ELSE
    v_tax := 0;
  END IF;

  DBMS_OUTPUT.PUT_LINE('Tax: ' || v_tax);
END;
/

-- 3. Top ten employees by salary using a cursor
DECLARE
  CURSOR c_top10 IS
    SELECT EMPLOYEE_ID, FIRST_NAME, SALARY
    FROM (
      SELECT EMPLOYEE_ID, FIRST_NAME, SALARY
      FROM EMPLOYEES
      ORDER BY SALARY DESC NULLS LAST
    )
    WHERE ROWNUM <= 10;
BEGIN
  FOR r IN c_top10 LOOP
    DBMS_OUTPUT.PUT_LINE(r.EMPLOYEE_ID || ' - ' || r.FIRST_NAME || ' - ' || r.SALARY);
  END LOOP;
END;
/

-- 4. Add 1000 to commission where salary < 2000
BEGIN
  UPDATE EMPLOYEES
  SET COMMISSION_PCT = NVL(COMMISSION_PCT, 0) + 1000
  WHERE SALARY < 2000;
END;
/
SAVEPOINT sp1;
UPDATE EMPLOYEES SET SALARY = SALARY + 500 WHERE DEPARTMENT_ID = 10;
ROLLBACK TO sp1;
COMMIT;
-- 1. Trigger showing old and new employee name after update
CREATE OR REPLACE TRIGGER TRG_EMP_NAME_AUDIT
AFTER UPDATE OF FIRST_NAME ON EMPLOYEES
FOR EACH ROW
BEGIN
  DBMS_OUTPUT.PUT_LINE('Old: ' || :OLD.FIRST_NAME || ' -> New: ' || :NEW.FIRST_NAME);
END;
/

-- 2. Procedure to insert, update, and delete in EMPLOYEES
CREATE OR REPLACE PROCEDURE PROC_MANAGE_EMP (
  p_mode   IN VARCHAR2,
  p_id     IN EMPLOYEES.EMPLOYEE_ID%TYPE,
  p_name   IN EMPLOYEES.FIRST_NAME%TYPE DEFAULT NULL,
  p_email  IN EMPLOYEES.EMAIL%TYPE DEFAULT NULL,
  p_hire   IN EMPLOYEES.HIRE_DATE%TYPE DEFAULT SYSDATE,
  p_job    IN EMPLOYEES.JOB_ID%TYPE DEFAULT NULL,
  p_sal    IN EMPLOYEES.SALARY%TYPE DEFAULT NULL
) IS
BEGIN
  IF UPPER(p_mode) = 'INSERT' THEN
    INSERT INTO EMPLOYEES (EMPLOYEE_ID, FIRST_NAME, EMAIL, HIRE_DATE, JOB_ID, SALARY)
    VALUES (p_id, p_name, p_email, p_hire, p_job, p_sal);
  ELSIF UPPER(p_mode) = 'UPDATE' THEN
    UPDATE EMPLOYEES SET SALARY = NVL(p_sal, SALARY), FIRST_NAME = NVL(p_name, FIRST_NAME)
    WHERE EMPLOYEE_ID = p_id;
  ELSIF UPPER(p_mode) = 'DELETE' THEN
    DELETE FROM EMPLOYEES WHERE EMPLOYEE_ID = p_id;
  END IF;
END;
/

-- 3. Function returning total salary for a department
CREATE OR REPLACE FUNCTION FUNC_DEPT_TOTAL_SAL (
  p_dept_id IN EMPLOYEES.DEPARTMENT_ID%TYPE
) RETURN NUMBER IS
  v_total NUMBER := 0;
BEGIN
  SELECT NVL(SUM(SALARY), 0)
  INTO v_total
  FROM EMPLOYEES
  WHERE DEPARTMENT_ID = p_dept_id;

  RETURN v_total;
END;
/
-- 1. Predefined exception (NO_DATA_FOUND)
DECLARE
  v_name EMPLOYEES.FIRST_NAME%TYPE;
BEGIN
  SELECT FIRST_NAME INTO v_name FROM EMPLOYEES WHERE EMPLOYEE_ID = -1;
  DBMS_OUTPUT.PUT_LINE(v_name);
EXCEPTION
  WHEN NO_DATA_FOUND THEN
    DBMS_OUTPUT.PUT_LINE('No employee found with that ID.');
END;
/

-- 2. User-defined exception
DECLARE
  e_low_salary EXCEPTION;
  v_sal EMPLOYEES.SALARY%TYPE := 1200;
BEGIN
  IF v_sal < 2000 THEN
    RAISE e_low_salary;
  END IF;
EXCEPTION
  WHEN e_low_salary THEN
    DBMS_OUTPUT.PUT_LINE('Salary is below minimum threshold.');
END;
/

-- 3a. Package Specification
CREATE OR REPLACE PACKAGE PKG_EMP_OPS AS
  PROCEDURE add_emp(
    p_id EMPLOYEES.EMPLOYEE_ID%TYPE,
    p_name EMPLOYEES.FIRST_NAME%TYPE,
    p_email EMPLOYEES.EMAIL%TYPE,
    p_job EMPLOYEES.JOB_ID%TYPE,
    p_sal EMPLOYEES.SALARY%TYPE
  );
  PROCEDURE upd_sal(p_id EMPLOYEES.EMPLOYEE_ID%TYPE, p_sal EMPLOYEES.SALARY%TYPE);
  PROCEDURE del_emp(p_id EMPLOYEES.EMPLOYEE_ID%TYPE);
  FUNCTION get_emp_name(p_id EMPLOYEES.EMPLOYEE_ID%TYPE) RETURN VARCHAR2;
END PKG_EMP_OPS;
/

-- 3b. Package Body
CREATE OR REPLACE PACKAGE emp_package
AS
    PROCEDURE insert_emp(
        p_id NUMBER,
        p_fname VARCHAR2,
        p_lname VARCHAR2,
        p_job VARCHAR2,
        p_manager NUMBER,
        p_dept NUMBER,
        p_sal NUMBER
    );
    PROCEDURE update_emp(
        p_id NUMBER,
        p_fname VARCHAR2,
        p_lname VARCHAR2,
        p_job VARCHAR2,
        p_sal NUMBER
    );
    PROCEDURE delete_emp(
        p_id NUMBER
    );
    PROCEDURE retrieve_emp(
        p_id NUMBER
    );
END emp_package;
/
Output:-
Package created.

package body
CREATE OR REPLACE PACKAGE BODY emp_package
AS
-- INSERT PROCEDURE
PROCEDURE insert_emp(
    p_id NUMBER,
    p_fname VARCHAR2,
    p_lname VARCHAR2,
    p_job VARCHAR2,
    p_manager NUMBER,
    p_dept NUMBER,
    p_sal NUMBER
)
IS
BEGIN
    INSERT INTO employees
    VALUES(p_id, p_fname, p_lname, p_job,
           p_manager, p_dept, p_sal);
    DBMS_OUTPUT.PUT_LINE('Record Inserted');
END insert_emp;


-- UPDATE PROCEDURE
PROCEDURE update_emp(
    p_id NUMBER,
    p_fname VARCHAR2,
    p_lname VARCHAR2,
    p_job VARCHAR2,
    p_sal NUMBER
)
IS
BEGIN
    UPDATE employees
    SET first_name = p_fname,
        last_name = p_lname,
        job = p_job,
        salary = p_sal
    WHERE employee_id = p_id;
    DBMS_OUTPUT.PUT_LINE('Record Updated');

END update_emp;


-- DELETE PROCEDURE
PROCEDURE delete_emp(
    p_id NUMBER
)
IS
BEGIN
    DELETE FROM employees
    WHERE employee_id = p_id;
    DBMS_OUTPUT.PUT_LINE('Record Deleted');
END delete_emp;


-- RETRIEVE PROCEDURE
PROCEDURE retrieve_emp(
    p_id NUMBER
)
IS
    v_fname employees.first_name%TYPE;
    v_lname employees.last_name%TYPE;
    v_job employees.job%TYPE;
    v_sal employees.salary%TYPE;
BEGIN
    SELECT first_name, last_name, job, salary
    INTO v_fname, v_lname, v_job, v_sal
    FROM employees
    WHERE employee_id = p_id;
    DBMS_OUTPUT.PUT_LINE('First Name: ' || v_fname);
    DBMS_OUTPUT.PUT_LINE('Last Name: ' || v_lname);
    DBMS_OUTPUT.PUT_LINE('Job: ' || v_job);
    DBMS_OUTPUT.PUT_LINE('Salary: ' || v_sal);
EXCEPTION

    WHEN NO_DATA_FOUND THEN
        DBMS_OUTPUT.PUT_LINE('Employee Not Found');
END retrieve_emp;
END emp_package;
/
Output:-
Package body created.

Type
SET SERVEROUTPUT ON;

EXEC emp_package.insert_emp(
    9001, 'RAVI', 'KUMAR',
    'CLERK', 7839, 10, 25000
);
 Output: - Record Inserted
PL/SQL procedure successfully completed.

EXEC emp_package.update_emp(
    9001, 'RAMESH', 'KUMAR',
    'MANAGER', 30000
);
Output: - Record Updated
PL/SQL procedure successfully completed.

EXEC emp_package.retrieve_emp(9001);
Output:- First Name: RAMESH
Last Name: KUMAR
Job: MANAGER
Salary: 30000

PL/SQL procedure successfully completed.

EXEC emp_package.delete_emp(9001);
Output:-
Record Deleted
PL/SQL procedure successfully completed.
