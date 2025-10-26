Local Problem Reporter - Ready-to-deploy Maven WAR
===================================================

What this package includes:
- A simple Java/JSP/Servlet Maven web application.
- User registration and login (simple password storage - plain text for demo).
- Submit problem reports (title, description, location).
- Admin panel to view and update status of reports.
- MySQL DB connection via DBUtil.

Setup instructions:
1. Install MySQL and create a database. Example:
   - CREATE DATABASE local_problem_db;
   - Run the SQL script included: sql/schema.sql

2. Update DB credentials in src/main/java/com/example/utils/DBUtil.java
   (URL, USER, PASS) to match your MySQL setup.

3. Build WAR:
   cd local-problem-reporter
   mvn clean package

4. Deploy:
   - Copy target/local-problem-reporter.war to Tomcat's webapps directory and start Tomcat.
   - Visit http://localhost:8080/local-problem-reporter/

Notes / Next steps:
- This is a starter template. For production, implement:
  - Password hashing (bcrypt), input validation, CSRF protection.
  - File/image upload handling (store on disk or S3).
  - Use connection pooling (HikariCP).
  - Add frontend styling and better UX.
