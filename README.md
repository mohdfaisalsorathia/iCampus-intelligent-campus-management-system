================================================================================
              iCampus - COMPLETE PROJECT ANALYSIS DOCUMENT
================================================================================
Project Name    : iCampus (Intelligent Campus Management System)
Technology Stack: Java EE (Jakarta Servlet 6.0), JSP, MySQL, Apache Tomcat
IDE             : Eclipse
Build Type      : Dynamic Web Project
Database        : MySQL (schema: icampus)
JDBC Driver     : com.mysql.cj.jdbc.Driver
================================================================================


================================================================================
                      TABLE OF CONTENTS
================================================================================
1.  Project Overview & Purpose
2.  Project Architecture (MVC Pattern)
3.  Project Workflow (How the Application Works)
4.  User Roles & Their Features
5.  Folder / Package Structure
6.  What is DAO, Model, Servlet & Their Purpose
7.  OOPs Concepts Used in the Project
8.  DBMS Concepts Used in the Project
9.  All SQL Queries with Explanation & Purpose
10. Database Tables Identified from Queries
================================================================================


================================================================================
1. PROJECT OVERVIEW & PURPOSE
================================================================================

iCampus is a web-based College Campus Management System that helps manage the
day-to-day academic and administrative operations of a college/university.

The system supports FOUR types of users:
  - ADMIN       : Manages students, faculty, courses, timetable, bookings
  - FACULTY     : Views assigned courses, marks/edits attendance
  - STUDENT     : Enrolls in courses, views enrolled courses & attendance
  - CLUB_ADMIN  : Creates classroom booking requests, views request status

Key Features:
  - Role-based login and dashboard redirection
  - Student, Faculty, and Course CRUD operations
  - Course assignment to faculty with division mapping
  - Student enrollment in department-specific courses
  - Attendance marking, editing, and viewing with percentage calculation
  - Classroom timetable viewing
  - Classroom finder (find free rooms by date & time slot)
  - Club booking request system with admin approval/rejection & conflict detection


================================================================================
2. PROJECT ARCHITECTURE (MVC Pattern)
================================================================================

The project follows the MVC (Model-View-Controller) architecture:

  +-------------------+     +-------------------+     +-------------------+
  |   VIEW (JSP)      | <-- | CONTROLLER        | --> |   MODEL (Java)    |
  | (Presentation)    |     | (Servlet)         |     | (Data/Business)   |
  | login.jsp         |     | LoginServlet      |     | Student.java      |
  | adminDashboard.jsp|     | AddCourseServlet  |     | Faculty.java      |
  | viewStudents.jsp  |     | ViewStudentsServlet|    | Course.java       |
  | etc.              |     | etc.              |     |                   |
  +-------------------+     +-------------------+     +-------------------+
                                    |
                                    v
                            +-------------------+
                            |   DAO Layer        |
                            | (Database Access)  |
                            | StudentDAO.java    |
                            | FacultyDAO.java    |
                            | CourseDAO.java     |
                            | LoginDAO.java      |
                            +-------------------+
                                    |
                                    v
                            +-------------------+
                            |   UTILITY          |
                            | DBConnection.java  |
                            | (JDBC Connection)  |
                            +-------------------+
                                    |
                                    v
                            +-------------------+
                            |   MySQL Database   |
                            |   (icampus)        |
                            +-------------------+

Flow: User (Browser) -> JSP (View) -> Servlet (Controller) -> DAO -> DB
      DB -> DAO -> Servlet -> JSP (View) -> User (Browser)


================================================================================
3. PROJECT WORKFLOW (How the Application Works)
================================================================================

STEP 1: APPLICATION STARTUP
  - User accesses the application via browser
  - index.jsp redirects to login.jsp
  - Tomcat server processes the request

STEP 2: LOGIN PROCESS
  - User enters email + password on login.jsp
  - Form submits (POST) to LoginServlet (/login)
  - LoginServlet calls LoginDAO.validateUser(email, password)
  - LoginDAO runs SQL query against Users table
  - If valid, session is created with userEmail and userRole
  - User is redirected to role-specific dashboard:
      ADMIN    -> adminDashboard.jsp
      FACULTY  -> facultyDashboard.jsp
      STUDENT  -> studentDashboard.jsp
      CLUB_ADMIN -> clubDashboard.jsp
  - If invalid, redirected back to login.jsp with error

STEP 3: ADMIN WORKFLOW
  - Add Student    : adminDashboard -> addStudent.jsp -> POST /addStudent -> StudentDAO.addStudent() -> redirect /viewStudents
  - Add Faculty    : adminDashboard -> addFaculty.jsp -> POST /addFaculty -> FacultyDAO.addFaculty() -> redirect /viewFaculty
  - Add Course     : adminDashboard -> addCourse.jsp -> POST /addCourse -> CourseDAO.addCourse() -> redirect /viewCourses
  - View Students  : GET /viewStudents -> StudentDAO.getAllStudents() -> viewStudents.jsp
  - View Faculty   : GET /viewFaculty -> FacultyDAO.getAllFaculty() -> viewFaculty.jsp
  - View Courses   : GET /viewCourses -> CourseDAO.getAllCourses() -> viewCourses.jsp
  - Delete Student : GET /deleteStudent?id=X -> StudentDAO.deleteStudent() -> redirect /viewStudents
  - Delete Faculty : GET /deleteFaculty?id=X -> FacultyDAO.deleteFaculty() -> redirect /viewFaculty
  - Delete Course  : GET /deleteCourse?id=X -> CourseDAO.deleteCourse() -> redirect /viewCourses
  - Assign Course  : GET /assignCourse (load dropdowns) -> POST /assignCourse (insert into Teaches)
  - View Timetable : GET /viewTimetable -> loads classrooms + timetable grid -> timetable.jsp
  - Manage Bookings: GET /manageBookings -> loads all BookingRequests -> manageBookings.jsp
  - Approve Booking: GET /approveBooking?id=X -> conflict check -> UPDATE status='APPROVED'
  - Reject Booking : GET /rejectBooking?id=X -> UPDATE status='REJECTED'

STEP 4: FACULTY WORKFLOW
  - View Assigned Courses: GET /facultyCourses -> queries Teaches+Course+Division tables -> facultyCourses.jsp
  - Mark Attendance      : GET /markAttendance?c_id=X&division_id=Y -> loads enrolled students -> markAttendance.jsp
  - Submit Attendance    : POST /submitAttendance -> batch INSERT into Attendance table
  - Edit Attendance      : GET /editAttendance?c_id=X -> loads previous sessions -> editAttendanceSessions.jsp
  - Load Specific Session: GET /loadAttendance?c_id=X&date=Y&lectureNo=Z -> editAttendance.jsp
  - Update Attendance    : POST /updateAttendance -> batch UPDATE Attendance table

STEP 5: STUDENT WORKFLOW
  - Enroll in Course     : GET /enrollCourse -> loads department courses -> enrollCourse.jsp
                           POST /enrollCourse -> checks duplicate -> INSERT into Enrolls table
  - View Enrolled Courses: GET /viewEnrolledCourses -> queries Enrolls+Course+Faculty -> viewEnrolledCourses.jsp
  - View Attendance      : GET /viewAttendance -> calculates percentage per course -> viewAttendance.jsp

STEP 6: CLUB ADMIN WORKFLOW
  - Create Booking       : GET /createBooking -> loads classroom dropdown -> createBooking.jsp
                           POST /createBooking -> INSERT into BookingRequest table
  - View My Requests     : GET /viewMyRequests -> loads club's booking requests -> viewMyRequests.jsp

STEP 7: CLASSROOM FINDER (Available to all roles)
  - GET /classroomFinder -> loads time slots -> classroomFinder.jsp
  - POST /findClassroom -> finds rooms NOT in Timetable or ClassroomBooking -> availableClassrooms.jsp
  - GET /bookClassroom -> INSERT into ClassroomBooking table

STEP 8: LOGOUT
  - GET /logout -> session.invalidate() -> redirect to login.jsp


================================================================================
4. USER ROLES & THEIR FEATURES
================================================================================

+------------------+-----------------------------------------------+
| ROLE             | FEATURES                                      |
+------------------+-----------------------------------------------+
| ADMIN            | - Add/View/Delete Students                    |
|                  | - Add/View/Delete Faculty                     |
|                  | - Add/View/Delete Courses                     |
|                  | - Assign Courses to Faculty                   |
|                  | - View Timetable                              |
|                  | - Manage Booking Requests (Approve/Reject)    |
|                  | - Classroom Finder                            |
+------------------+-----------------------------------------------+
| FACULTY          | - View Assigned Courses                       |
|                  | - Mark Attendance                             |
|                  | - Edit Attendance                             |
|                  | - Classroom Finder                            |
+------------------+-----------------------------------------------+
| STUDENT          | - Enroll in Courses                           |
|                  | - View Enrolled Courses                       |
|                  | - View Attendance Report                      |
|                  | - Classroom Finder                            |
+------------------+-----------------------------------------------+
| CLUB_ADMIN       | - Create Classroom Booking Request             |
|                  | - View My Booking Requests                    |
|                  | - Classroom Finder                            |
+------------------+-----------------------------------------------+


================================================================================
5. FOLDER / PACKAGE STRUCTURE
================================================================================

iCampus_final/
├── src/main/java/com/college/
│   ├── model/               <-- POJO / JavaBean classes
│   │   ├── Student.java
│   │   ├── Faculty.java
│   │   └── Course.java
│   │
│   ├── dao/                 <-- Data Access Object (database operations)
│   │   ├── LoginDAO.java
│   │   ├── StudentDAO.java
│   │   ├── FacultyDAO.java
│   │   ├── CourseDAO.java
│   │   └── TestStudentDAO.java
│   │
│   ├── servlet/             <-- Controller classes (handle HTTP requests)
│   │   ├── LoginServlet.java
│   │   ├── LogoutServlet.java
│   │   ├── AddStudentServlet.java
│   │   ├── AddFacultyServlet.java
│   │   ├── AddCourseServlet.java
│   │   ├── ViewStudentsServlet.java
│   │   ├── ViewFacultyServlet.java
│   │   ├── ViewCoursesServlet.java
│   │   ├── DeleteStudentServlet.java
│   │   ├── DeleteFacultyServlet.java
│   │   ├── DeleteCourseServlet.java
│   │   ├── AssignCourseServlet.java
│   │   ├── EnrollCourseServlet.java
│   │   ├── ViewEnrolledCoursesServlet.java
│   │   ├── FacultyCoursesServlet.java
│   │   ├── MarkAttendanceServlet.java
│   │   ├── SubmitAttendanceServlet.java
│   │   ├── EditAttendanceServlet.java
│   │   ├── LoadAttendanceServlet.java
│   │   ├── UpdateAttendanceServlet.java
│   │   ├── StudentAttendanceServlet.java
│   │   ├── ViewTimetableServlet.java
│   │   ├── ClassroomFinderPageServlet.java
│   │   ├── FindClassroomServlet.java
│   │   ├── BookClassroomServlet.java
│   │   ├── CreateBookingServlet.java
│   │   ├── AdminBookingServlet.java
│   │   ├── ApproveBookingServlet.java
│   │   ├── RejectBookingServlet.java
│   │   └── ViewMyRequestsServlet.java
│   │
│   └── util/                <-- Utility classes
│       ├── DBConnection.java
│       └── TestConnection.java
│
├── src/main/webapp/
│   ├── WEB-INF/
│   │   ├── web.xml          <-- Deployment descriptor (servlet mappings)
│   │   └── lib/             <-- JAR libraries (MySQL connector, etc.)
│   ├── css/
│   │   └── style.css        <-- Stylesheet
│   ├── includes/
│   │   ├── header.jsp       <-- Common header
│   │   └── sidebar.jsp      <-- Common sidebar navigation
│   ├── index.jsp
│   ├── login.jsp
│   ├── adminDashboard.jsp
│   ├── facultyDashboard.jsp
│   ├── studentDashboard.jsp
│   ├── clubDashboard.jsp
│   └── ... (27 JSP files total)
│
└── web.xml                  <-- 29 Servlet-to-URL mappings


================================================================================
6. WHAT IS DAO, MODEL, SERVLET & THEIR PURPOSE
================================================================================

---------- 6.1 MODEL (com.college.model) ----------

WHAT IS A MODEL?
  A Model class (also called POJO - Plain Old Java Object or JavaBean) is a
  simple Java class that represents a real-world entity. It contains:
    - Private fields (variables) to store data
    - A default (no-arg) constructor
    - Parameterized constructor(s)
    - Public getter and setter methods for each field

PURPOSE:
  - To carry/transfer data between different layers (Servlet <-> DAO <-> JSP)
  - Acts as a blueprint/template for database table rows
  - Each object of a Model class represents ONE ROW from the database table

OUR MODEL CLASSES:
  1. Student.java  -> Represents the Student table
     Fields: sId, name, email, deptId, divisionId, deptName, divisionName
     
  2. Faculty.java  -> Represents the Faculty table
     Fields: fId, name, email, deptId, deptName
     
  3. Course.java   -> Represents the Course table
     Fields: cId, name, deptId, deptName

EXAMPLE:
  Student student = new Student("John", "john@email.com", 1, 2);
  // This object holds one student's data, ready to be inserted into DB


---------- 6.2 DAO (com.college.dao) - Data Access Object ----------

WHAT IS DAO?
  DAO stands for Data Access Object. It is a design pattern that separates
  the database logic from the business logic. A DAO class contains methods
  that perform CRUD (Create, Read, Update, Delete) operations on the
  database using JDBC (Java Database Connectivity).

PURPOSE:
  - To keep all SQL queries and database interaction code in ONE dedicated place
  - To separate "how data is stored" from "how data is used"
  - Makes the code cleaner, maintainable, and testable
  - If we change the database (e.g., MySQL to PostgreSQL), we only change DAO

OUR DAO CLASSES:
  1. LoginDAO.java
     - validateUser(email, password) -> Returns the user's role or null
     
  2. StudentDAO.java
     - addStudent(Student) -> Inserts a new student
     - getAllStudents() -> Returns List<Student> with dept+division names (JOIN)
     - deleteStudent(id) -> Deletes a student by ID
     
  3. FacultyDAO.java
     - addFaculty(Faculty) -> Inserts faculty + creates Users record (Transaction)
     - getAllFaculty() -> Returns List<Faculty> with dept name (JOIN)
     - deleteFaculty(id) -> Deletes faculty + Users record (Transaction)
     
  4. CourseDAO.java
     - addCourse(Course) -> Inserts a new course
     - getAllCourses() -> Returns List<Course> with dept name (JOIN)
     - deleteCourse(id) -> Deletes a course by ID

HOW DAO WORKS (Example Flow):
  Servlet calls: StudentDAO dao = new StudentDAO();
                 List<Student> students = dao.getAllStudents();
  DAO internally: Opens connection -> Runs SQL -> Maps ResultSet to List -> Returns


---------- 6.3 SERVLET (com.college.servlet) - Controller ----------

WHAT IS A SERVLET?
  A Servlet is a Java class that runs on a web server (Tomcat) and handles
  HTTP requests (GET and POST) from the browser. It acts as the CONTROLLER
  in the MVC pattern - it receives requests, processes them (using DAO/Model),
  and sends responses (usually redirecting to a JSP page).

PURPOSE:
  - To receive and process HTTP requests from the user's browser
  - To act as the middleman between the View (JSP) and Model (DAO)
  - To control the flow of the application (which page to show, what data to send)
  - To manage sessions (login state, user role)

HOW SERVLETS WORK:
  1. User clicks a link or submits a form in the browser
  2. Browser sends an HTTP request (GET or POST) to a URL (e.g., /viewStudents)
  3. web.xml or @WebServlet annotation maps the URL to the correct Servlet class
  4. Servlet's doGet() or doPost() method is called
  5. Servlet interacts with DAO to get/save data
  6. Servlet sets data as request attributes
  7. Servlet forwards request to JSP page (or redirects to another URL)
  8. JSP page renders the data and sends HTML back to browser

OUR SERVLETS (29 total):
  AUTHENTICATION:
    - LoginServlet       (/login)          - Handles login form submission
    - LogoutServlet      (/logout)         - Invalidates session

  STUDENT CRUD:
    - AddStudentServlet  (/addStudent)     - Adds new student (POST)
    - ViewStudentsServlet(/viewStudents)   - Lists all students (GET)
    - DeleteStudentServlet(/deleteStudent) - Deletes a student (GET)

  FACULTY CRUD:
    - AddFacultyServlet  (/addFaculty)     - Adds new faculty + user (POST)
    - ViewFacultyServlet (/viewFaculty)    - Lists all faculty (GET)
    - DeleteFacultyServlet(/deleteFaculty) - Deletes faculty + user (GET)

  COURSE MANAGEMENT:
    - AddCourseServlet   (/addCourse)      - Adds new course (POST)
    - ViewCoursesServlet (/viewCourses)    - Lists all courses (GET)
    - DeleteCourseServlet(/deleteCourse)   - Deletes a course (GET)
    - AssignCourseServlet(/assignCourse)   - Assigns faculty to course+division

  ENROLLMENT:
    - EnrollCourseServlet    (/enrollCourse)        - Student enrolls in course
    - ViewEnrolledCoursesServlet(/viewEnrolledCourses) - Student views enrolled courses

  ATTENDANCE:
    - FacultyCoursesServlet  (/facultyCourses)      - Faculty views assigned courses
    - MarkAttendanceServlet  (/markAttendance)       - Loads students for marking
    - SubmitAttendanceServlet(/submitAttendance)     - Saves attendance (batch INSERT)
    - EditAttendanceServlet  (/editAttendance)       - Lists sessions for editing
    - LoadAttendanceServlet  (/loadAttendance)       - Loads a specific session
    - UpdateAttendanceServlet(/updateAttendance)     - Updates attendance (batch UPDATE)
    - StudentAttendanceServlet(/viewAttendance)      - Student views attendance report

  TIMETABLE:
    - ViewTimetableServlet   (/viewTimetable)        - Shows classroom timetable grid

  CLASSROOM FINDER:
    - ClassroomFinderPageServlet(/classroomFinder)   - Loads time slot dropdown
    - FindClassroomServlet   (/findClassroom)        - Finds available classrooms
    - BookClassroomServlet   (/bookClassroom)        - Books a classroom slot

  BOOKING MANAGEMENT:
    - CreateBookingServlet   (/createBooking)        - Club admin creates booking
    - AdminBookingServlet    (/manageBookings)        - Admin views all bookings
    - ApproveBookingServlet  (/approveBooking)        - Admin approves a booking
    - RejectBookingServlet   (/rejectBooking)         - Admin rejects a booking
    - ViewMyRequestsServlet  (/viewMyRequests)        - Club admin views own requests


---------- 6.4 UTILITY (com.college.util) ----------

WHAT IS THE UTILITY LAYER?
  The Utility layer contains helper classes used across the project.

DBConnection.java:
  - PURPOSE: Provides a centralized, reusable method to get a JDBC Connection
  - Uses a static method getConnection() so any DAO can call:
      Connection conn = DBConnection.getConnection();
  - Contains the database URL, username, password as private static final constants
  - Loads the MySQL JDBC driver using Class.forName()
  - Returns a java.sql.Connection object


================================================================================
7. OOPs CONCEPTS USED IN THE PROJECT
================================================================================

---------- 7.1 CLASSES AND OBJECTS ----------
CONCEPT: A class is a blueprint; an object is an instance of that class.
USED IN:
  - Student, Faculty, Course are classes. Objects are created like:
      Student student = new Student("John", "john@email.com", 1, 2);
      CourseDAO dao = new CourseDAO();
  - Every Servlet class is instantiated by Tomcat as an object.

---------- 7.2 ENCAPSULATION ----------
CONCEPT: Wrapping data (fields) and methods together in a class, and restricting
         direct access to data using private access modifier + public getters/setters.
USED IN:
  - ALL Model classes use ENCAPSULATION:
      private int sId;                // private field
      public int getSId() { return sId; }    // public getter
      public void setSId(int sId) { this.sId = sId; }  // public setter
  - DBConnection uses private static final for URL, USER, PASSWORD
  - Fields are NEVER accessed directly from outside; always through getters/setters

---------- 7.3 INHERITANCE ----------
CONCEPT: A child class inherits properties and methods from a parent class using 'extends'.
USED IN:
  - ALL 29 Servlet classes extend HttpServlet:
      public class LoginServlet extends HttpServlet { ... }
  - HttpServlet provides doGet(), doPost(), service() etc.
  - Our servlets OVERRIDE these methods (see Polymorphism below)
  - Inheritance hierarchy: LoginServlet -> HttpServlet -> GenericServlet -> Object

---------- 7.4 POLYMORPHISM (Method Overriding) ----------
CONCEPT: A subclass provides its own implementation of a method defined in the parent class.
USED IN:
  - Every Servlet overrides doGet() and/or doPost() from HttpServlet:
      @Override
      protected void doGet(HttpServletRequest request, HttpServletResponse response)
              throws ServletException, IOException {
          // our custom code here
      }
  - Tomcat calls the generic service() method, which internally dispatches to
    our overridden doGet() or doPost() depending on the HTTP method.

---------- 7.5 ABSTRACTION ----------
CONCEPT: Hiding complex implementation details and showing only the essential features.
USED IN:
  - HttpServlet is an ABSTRACT class (partially). We don't need to know how Tomcat
    handles socket connections, HTTP parsing etc. We just override doGet()/doPost().
  - DBConnection.getConnection() abstracts away the complexity of JDBC connection
    creation. DAOs just call it and get a Connection object.
  - DAO layer abstracts the database operations. Servlets don't write SQL queries;
    they just call dao.addStudent(student) without knowing the query details.
  - The Servlet API itself is an abstraction over raw HTTP protocol handling.

---------- 7.6 CONSTRUCTORS ----------
CONCEPT: Special methods called when an object is created. Can be default (no-arg)
         or parameterized.
USED IN:
  - Default constructor (no-arg):
      public Student() {}         // Used when creating object and setting values via setters
  - Parameterized constructor:
      public Student(String name, String email, int deptId, int divisionId) {
          this.name = name;
          this.email = email;
          this.deptId = deptId;
          this.divisionId = divisionId;
      }
  - Constructor Overloading (multiple constructors in same class) is present
    in Student, Faculty, and Course classes.

---------- 7.7 PACKAGES ----------
CONCEPT: Organizing related classes into named groups (folders) to avoid naming
         conflicts and improve code structure.
USED IN:
  - com.college.model    -> Model/POJO classes
  - com.college.dao      -> Data Access Object classes
  - com.college.servlet  -> Servlet/Controller classes
  - com.college.util     -> Utility/Helper classes

---------- 7.8 ACCESS MODIFIERS ----------
CONCEPT: Keywords that set the visibility/access level of classes, fields, methods.
USED IN:
  - private   : All model fields (private int sId;)
  - public    : All getter/setter methods, class declarations
  - protected : doGet() and doPost() methods in servlets
  - static    : DBConnection.getConnection() - can be called without creating object
  - final     : private static final String URL (constant, cannot be changed)

---------- 7.9 'this' KEYWORD ----------
CONCEPT: Refers to the current object instance.
USED IN:
  - In constructors and setters:
      this.name = name;  // distinguishes field from parameter

---------- 7.10 STATIC MEMBERS ----------
CONCEPT: Members that belong to the class rather than any specific object.
USED IN:
  - DBConnection class:
      private static final String URL = "jdbc:mysql://localhost:3306/icampus";
      public static Connection getConnection() { ... }
  - Called as: DBConnection.getConnection() (no object creation needed)


================================================================================
8. DBMS CONCEPTS USED IN THE PROJECT
================================================================================

---------- 8.1 RELATIONAL DATABASE (MySQL) ----------
  - The project uses MySQL, a Relational Database Management System (RDBMS)
  - Data is stored in TABLES with ROWS (records) and COLUMNS (fields)
  - Tables are related to each other using FOREIGN KEYS

---------- 8.2 PRIMARY KEY ----------
  - Each table has a primary key that uniquely identifies each row
  - Examples: s_id in Student, f_id in Faculty, c_id in Course, classroom_id in Classroom

---------- 8.3 FOREIGN KEY ----------
  - Used to establish relationships between tables
  - Examples:
      Student.dept_id      -> references Department.dept_id
      Student.division_id  -> references Division.division_id
      Faculty.dept_id      -> references Department.dept_id
      Course.dept_id       -> references Department.dept_id
      Teaches.f_id         -> references Faculty.f_id
      Teaches.c_id         -> references Course.c_id
      Enrolls.s_id         -> references Student.s_id
      Enrolls.c_id         -> references Course.c_id
      Attendance.s_id      -> references Student.s_id
      Attendance.c_id      -> references Course.c_id
      BookingRequest.club_id     -> references Club.club_id
      BookingRequest.classroom_id -> references Classroom.classroom_id

---------- 8.4 JOINS ----------
  - INNER JOIN (JOIN): Combines rows from two or more tables where the join
    condition is met. Used extensively in this project.
  - LEFT JOIN: Returns all rows from the left table and matched rows from
    the right table. Used in ViewEnrolledCoursesServlet to get faculty name
    (because a course may not have a faculty assigned yet).

---------- 8.5 AGGREGATE FUNCTIONS ----------
  - COUNT(): Counts the number of rows
  - SUM(): Calculates total (used with CASE WHEN for conditional counting)
  - ROUND(): Rounds a decimal value
  - Used in: StudentAttendanceServlet for attendance percentage calculation

---------- 8.6 GROUP BY ----------
  - Groups rows that have the same values in specified columns
  - Used with aggregate functions to calculate per-group summaries
  - Example: GROUP BY c.c_id (groups attendance data by course)

---------- 8.7 DISTINCT ----------
  - Removes duplicate rows from the result set
  - Used in: EditAttendanceServlet to get unique (date, lecture_no) combinations

---------- 8.8 ORDER BY ----------
  - Sorts the result set by one or more columns (ASC or DESC)
  - Used in: EditAttendanceServlet (ORDER BY attendance_date DESC, lecture_no DESC)
  - Used in: AdminBookingServlet (ORDER BY br.booking_date DESC)

---------- 8.9 SUBQUERIES ----------
  - A query nested inside another query
  - Used in: FindClassroomServlet - NOT IN (SELECT ... UNION SELECT ...)
    to find classrooms that are NOT occupied in timetable or booked

---------- 8.10 UNION ----------
  - Combines results from two or more SELECT statements
  - Used in: FindClassroomServlet - combines Timetable occupancy with
    ClassroomBooking occupancy to find all occupied classrooms

---------- 8.11 TRANSACTIONS (conn.setAutoCommit(false) + conn.commit()) ----------
  - Multiple SQL operations executed as a single atomic unit
  - Either ALL succeed or NONE succeed
  - Used in:
      FacultyDAO.addFaculty() - INSERT into Faculty + INSERT into Users
      FacultyDAO.deleteFaculty() - DELETE from Faculty + DELETE from Users
      SubmitAttendanceServlet - batch INSERT multiple attendance records

---------- 8.12 BATCH PROCESSING (ps.addBatch() + ps.executeBatch()) ----------
  - Sending multiple SQL statements to the database in one network call
  - Much faster than executing queries one by one
  - Used in: SubmitAttendanceServlet, UpdateAttendanceServlet

---------- 8.13 PREPARED STATEMENTS (Parameterized Queries) ----------
  - SQL queries with ? placeholders, values set via ps.setXxx() methods
  - PREVENTS SQL INJECTION attacks
  - Used in EVERY DAO and Servlet that interacts with the database

---------- 8.14 CRUD OPERATIONS ----------
  - CREATE: INSERT INTO ... (addStudent, addFaculty, addCourse, submitAttendance)
  - READ:   SELECT ... (getAllStudents, getAllFaculty, getAllCourses, viewAttendance)
  - UPDATE: UPDATE ... SET ... (updateAttendance, approveBooking, rejectBooking)
  - DELETE: DELETE FROM ... (deleteStudent, deleteFaculty, deleteCourse)

---------- 8.15 REFERENTIAL INTEGRITY ----------
  - Foreign key constraints ensure that relationships between tables remain valid
  - E.g., cannot insert an enrollment for a non-existent student or course

---------- 8.16 CASE WHEN (Conditional Expression) ----------
  - SQL equivalent of if-else, used inside aggregate functions
  - Used in: Attendance percentage calculation:
      SUM(CASE WHEN a.status = 'Present' THEN 1 ELSE 0 END)

---------- 8.17 CONFLICT DETECTION ----------
  - Checking for time slot overlaps before approving bookings
  - Used in: ApproveBookingServlet with complex WHERE clause checking
    overlapping start_time and end_time ranges


================================================================================
9. ALL SQL QUERIES WITH EXPLANATION & PURPOSE
================================================================================

NOTE: Queries are listed by the file they appear in, with full explanation.

--------------------------------------------------------------------------
QUERY #1 - LoginDAO.java - USER AUTHENTICATION
--------------------------------------------------------------------------
Query:
  SELECT role FROM Users WHERE email=? AND password=?

Purpose:
  Validates a user's login credentials by checking if the given email and
  password combination exists in the Users table.

Explanation:
  - Searches the Users table for a matching email AND password
  - If found, returns the 'role' column value (ADMIN/FACULTY/STUDENT/CLUB_ADMIN)
  - If not found, ResultSet is empty and method returns null (login failed)
  - The ? marks are placeholders filled with PreparedStatement to prevent SQL injection

--------------------------------------------------------------------------
QUERY #2 - CourseDAO.java - ADD NEW COURSE
--------------------------------------------------------------------------
Query:
  INSERT INTO Course (name, dept_id) VALUES (?, ?)

Purpose:
  Inserts a new course into the Course table.

Explanation:
  - Inserts a row with the course name and its department ID
  - dept_id is a foreign key linking to the Department table
  - Used by admin when adding a new course via the Add Course form

--------------------------------------------------------------------------
QUERY #3 - CourseDAO.java - GET ALL COURSES WITH DEPARTMENT NAME
--------------------------------------------------------------------------
Query:
  SELECT c.c_id, c.name, d.dept_name
  FROM Course c
  JOIN Department d ON c.dept_id = d.dept_id

Purpose:
  Fetches all courses along with their department names by joining the
  Course and Department tables.

Explanation:
  - Uses INNER JOIN to combine Course and Department tables
  - The join condition (c.dept_id = d.dept_id) links each course to its department
  - Returns course ID, course name, and department name
  - Table aliases: c = Course, d = Department
  - Used to display course list with department names

--------------------------------------------------------------------------
QUERY #4 - CourseDAO.java - DELETE COURSE
--------------------------------------------------------------------------
Query:
  DELETE FROM Course WHERE c_id = ?

Purpose:
  Deletes a specific course from the Course table by its ID.

Explanation:
  - Removes the row where c_id matches the given value
  - Uses PreparedStatement to safely pass the ID parameter

--------------------------------------------------------------------------
QUERY #5 - FacultyDAO.java - ADD FACULTY (Part 1/2)
--------------------------------------------------------------------------
Query:
  INSERT INTO Faculty (name, email, dept_id) VALUES (?, ?, ?)

Purpose:
  Inserts a new faculty member into the Faculty table.
  (This is part of a TRANSACTION - runs together with Query #6)

Explanation:
  - Inserts faculty name, email, and department ID
  - Executed inside a transaction (autoCommit = false)

--------------------------------------------------------------------------
QUERY #6 - FacultyDAO.java - ADD FACULTY USER ACCOUNT (Part 2/2)
--------------------------------------------------------------------------
Query:
  INSERT INTO Users (email, password, role) VALUES (?, ?, ?)

Purpose:
  Creates a login account for the new faculty member in the Users table.
  (Part of the same TRANSACTION as Query #5)

Explanation:
  - Uses the faculty's email as both email and default password
  - Sets role to 'FACULTY'
  - Both this and Query #5 are committed together (TRANSACTION)
  - If either fails, neither is saved (atomicity)

--------------------------------------------------------------------------
QUERY #7 - FacultyDAO.java - GET ALL FACULTY WITH DEPARTMENT NAME
--------------------------------------------------------------------------
Query:
  SELECT f.f_id, f.name, f.email, d.dept_name
  FROM Faculty f
  JOIN Department d ON f.dept_id = d.dept_id

Purpose:
  Fetches all faculty members along with their department names.

Explanation:
  - INNER JOIN connects Faculty to Department using dept_id
  - Returns: faculty ID, name, email, and department name
  - Used to display the faculty list on the admin dashboard

--------------------------------------------------------------------------
QUERY #8 - FacultyDAO.java - GET FACULTY EMAIL (for delete)
--------------------------------------------------------------------------
Query:
  SELECT email FROM Faculty WHERE f_id=?

Purpose:
  Retrieves the email of a faculty member before deletion.

Explanation:
  - Gets the email so we can also delete the corresponding Users record
  - Part of the delete transaction (Queries #8, #9, #10)

--------------------------------------------------------------------------
QUERY #9 - FacultyDAO.java - DELETE FACULTY
--------------------------------------------------------------------------
Query:
  DELETE FROM Faculty WHERE f_id=?

Purpose:
  Deletes the faculty record from the Faculty table.
  (Part of a TRANSACTION with Queries #8 and #10)

--------------------------------------------------------------------------
QUERY #10 - FacultyDAO.java - DELETE FACULTY USER ACCOUNT
--------------------------------------------------------------------------
Query:
  DELETE FROM Users WHERE email=?

Purpose:
  Deletes the login account of the faculty member from the Users table.
  (Part of the same TRANSACTION as Query #9)

Explanation:
  - Ensures that when a faculty is deleted, their login account is also removed
  - Both deletes are committed together (atomicity)

--------------------------------------------------------------------------
QUERY #11 - StudentDAO.java - ADD STUDENT
--------------------------------------------------------------------------
Query:
  INSERT INTO Student (name, email, dept_id, division_id) VALUES (?, ?, ?, ?)

Purpose:
  Inserts a new student into the Student table.

Explanation:
  - Inserts student name, email, department ID, and division ID
  - dept_id links to Department table, division_id links to Division table

--------------------------------------------------------------------------
QUERY #12 - StudentDAO.java - GET ALL STUDENTS WITH DEPARTMENT & DIVISION
--------------------------------------------------------------------------
Query:
  SELECT s.s_id, s.name, s.email,
         d.dept_name,
         dv.division_name
  FROM Student s
  JOIN Department d ON s.dept_id = d.dept_id
  JOIN Division dv ON s.division_id = dv.division_id

Purpose:
  Fetches all students with their department and division names using
  TWO INNER JOINs.

Explanation:
  - First JOIN links Student to Department (for department name)
  - Second JOIN links Student to Division (for division name like A, B, C)
  - Returns student ID, name, email, department name, and division name
  - Uses three table aliases: s = Student, d = Department, dv = Division

--------------------------------------------------------------------------
QUERY #13 - StudentDAO.java - DELETE STUDENT
--------------------------------------------------------------------------
Query:
  DELETE FROM Student WHERE s_id = ?

Purpose:
  Deletes a specific student from the Student table.

--------------------------------------------------------------------------
QUERY #14 - AssignCourseServlet.java - LOAD FACULTY DROPDOWN
--------------------------------------------------------------------------
Query:
  SELECT f_id, name FROM Faculty

Purpose:
  Fetches all faculty IDs and names to populate the faculty dropdown
  in the course assignment form.

--------------------------------------------------------------------------
QUERY #15 - AssignCourseServlet.java - LOAD COURSE DROPDOWN
--------------------------------------------------------------------------
Query:
  SELECT c_id, name FROM Course

Purpose:
  Fetches all course IDs and names for the course dropdown.

--------------------------------------------------------------------------
QUERY #16 - AssignCourseServlet.java - LOAD DIVISION DROPDOWN
--------------------------------------------------------------------------
Query:
  SELECT division_id, division_name FROM Division

Purpose:
  Fetches all divisions for the division dropdown.

--------------------------------------------------------------------------
QUERY #17 - AssignCourseServlet.java - ASSIGN COURSE TO FACULTY
--------------------------------------------------------------------------
Query:
  INSERT INTO Teaches (f_id, c_id, division_id) VALUES (?, ?, ?)

Purpose:
  Creates a teaching assignment - links a faculty to a course and division.

Explanation:
  - Records which faculty teaches which course in which division
  - Teaches is a junction/bridge table implementing a many-to-many relationship

--------------------------------------------------------------------------
QUERY #18 - FacultyCoursesServlet.java - GET FACULTY'S ASSIGNED COURSES
--------------------------------------------------------------------------
Query:
  SELECT t.c_id, c.name AS course_name,
         t.division_id, d.division_name
  FROM Faculty f
  JOIN Teaches t ON f.f_id = t.f_id
  JOIN Course c ON c.c_id = t.c_id
  JOIN Division d ON d.division_id = t.division_id
  WHERE f.email = ?

Purpose:
  Fetches all courses assigned to a specific faculty member (identified
  by their logged-in email) along with the division name.

Explanation:
  - Uses THREE JOINs: Faculty->Teaches->Course and Teaches->Division
  - Filters by the logged-in faculty's email
  - Returns course ID, course name, division ID, and division name

--------------------------------------------------------------------------
QUERY #19 - MarkAttendanceServlet.java - GET ENROLLED STUDENTS FOR COURSE
--------------------------------------------------------------------------
Query:
  SELECT s.s_id, s.name
  FROM Enrolls e
  JOIN Student s ON s.s_id = e.s_id
  WHERE e.c_id = ? AND e.division_id = ?

Purpose:
  Fetches the list of students enrolled in a specific course and division
  so the faculty can mark their attendance.

Explanation:
  - JOINs Enrolls with Student table to get student names
  - Filters by course ID and division ID
  - Used to display checkboxes for Present/Absent marking

--------------------------------------------------------------------------
QUERY #20 - SubmitAttendanceServlet.java - INSERT ATTENDANCE RECORDS
--------------------------------------------------------------------------
Query:
  INSERT INTO Attendance
  (s_id, c_id, attendance_date, lecture_no, status)
  VALUES (?, ?, ?, ?, ?)

Purpose:
  Inserts attendance records for multiple students at once using BATCH processing.

Explanation:
  - Runs inside a TRANSACTION (autoCommit = false)
  - For each student, adds to the batch with their status (Present/Absent)
  - All records are sent to DB in one executeBatch() call
  - Handles SQLIntegrityConstraintViolationException if attendance already marked
  - Parameters: student ID, course ID, date, lecture number, status

--------------------------------------------------------------------------
QUERY #21 - EditAttendanceServlet.java - GET ATTENDANCE SESSIONS
--------------------------------------------------------------------------
Query:
  SELECT DISTINCT attendance_date, lecture_no
  FROM Attendance
  WHERE c_id = ?
  ORDER BY attendance_date DESC, lecture_no DESC

Purpose:
  Fetches all unique attendance sessions (date + lecture number) for a course
  so the faculty can select which session to edit.

Explanation:
  - DISTINCT removes duplicate combinations
  - ORDER BY sorts newest sessions first
  - Used to display a list of previously marked attendance sessions

--------------------------------------------------------------------------
QUERY #22 - LoadAttendanceServlet.java - LOAD SPECIFIC ATTENDANCE SESSION
--------------------------------------------------------------------------
Query:
  SELECT s.s_id, s.name, a.status
  FROM Attendance a
  JOIN Student s ON s.s_id = a.s_id
  WHERE a.c_id = ?
  AND a.attendance_date = ?
  AND a.lecture_no = ?

Purpose:
  Loads the attendance records of all students for a specific course,
  date, and lecture number so faculty can edit them.

Explanation:
  - JOINs Attendance with Student to get student names
  - Filters by course ID, specific date, and lecture number
  - Returns student ID, name, and current status (for the edit form)

--------------------------------------------------------------------------
QUERY #23 - UpdateAttendanceServlet.java - UPDATE ATTENDANCE STATUS
--------------------------------------------------------------------------
Query:
  UPDATE Attendance
  SET status = ?
  WHERE s_id = ?
  AND c_id = ?
  AND attendance_date = ?
  AND lecture_no = ?

Purpose:
  Updates the attendance status of students using BATCH processing.

Explanation:
  - Uses multiple WHERE conditions to identify the exact attendance record
  - Runs as a batch update for all students in the session
  - Changes status between 'Present' and 'Absent'

--------------------------------------------------------------------------
QUERY #24 - StudentAttendanceServlet.java - STUDENT ATTENDANCE REPORT
--------------------------------------------------------------------------
Query:
  SELECT
      c.name AS course_name,
      COUNT(a.lecture_no) AS total_lectures,
      SUM(CASE WHEN a.status = 'Present' THEN 1 ELSE 0 END) AS present_count,
      ROUND(
          (SUM(CASE WHEN a.status = 'Present' THEN 1 ELSE 0 END)
          / COUNT(a.lecture_no)) * 100, 2
      ) AS percentage
  FROM Attendance a
  JOIN Course c ON a.c_id = c.c_id
  JOIN Student s ON a.s_id = s.s_id
  WHERE s.email = ?
  GROUP BY c.c_id

Purpose:
  Calculates attendance statistics for a student across all enrolled courses.

Explanation:
  - COUNT(a.lecture_no): Total number of lectures attended/recorded
  - SUM(CASE WHEN ... THEN 1 ELSE 0 END): Counts only 'Present' records
  - ROUND(... * 100, 2): Calculates attendance percentage to 2 decimal places
  - GROUP BY c.c_id: Calculates separately for each course
  - JOINs Attendance->Course (for course name) and Attendance->Student (for filter)
  - This is the MOST COMPLEX query in the project using aggregate functions,
    CASE WHEN, ROUND, GROUP BY, and multiple JOINs

--------------------------------------------------------------------------
QUERY #25 - EnrollCourseServlet.java - GET STUDENT'S DEPARTMENT
--------------------------------------------------------------------------
Query:
  SELECT dept_id, s_id FROM Student WHERE email=?

Purpose:
  Gets the student's department ID and student ID from their email
  (to show only courses from their department).

--------------------------------------------------------------------------
QUERY #26 - EnrollCourseServlet.java - GET COURSES FOR DEPARTMENT
--------------------------------------------------------------------------
Query:
  SELECT c_id, name FROM Course WHERE dept_id=?

Purpose:
  Fetches courses that belong to the student's department.

Explanation:
  - Filters courses by department ID
  - Students can only enroll in courses from their own department

--------------------------------------------------------------------------
QUERY #27 - EnrollCourseServlet.java - GET STUDENT DETAILS FOR ENROLLMENT
--------------------------------------------------------------------------
Query:
  SELECT s_id, division_id FROM Student WHERE email=?

Purpose:
  Gets student's ID and division for the enrollment record.

--------------------------------------------------------------------------
QUERY #28 - EnrollCourseServlet.java - CHECK DUPLICATE ENROLLMENT
--------------------------------------------------------------------------
Query:
  SELECT * FROM Enrolls WHERE s_id=? AND c_id=?

Purpose:
  Checks if the student is already enrolled in the selected course.

Explanation:
  - If a matching record exists, enrollment is rejected with a message
  - Prevents duplicate enrollment entries

--------------------------------------------------------------------------
QUERY #29 - EnrollCourseServlet.java - INSERT ENROLLMENT
--------------------------------------------------------------------------
Query:
  INSERT INTO Enrolls (s_id, c_id, division_id) VALUES (?, ?, ?)

Purpose:
  Enrolls a student in a course by inserting into the Enrolls table.

Explanation:
  - Links student (s_id) to course (c_id) with their division (division_id)
  - Enrolls is a junction table for the many-to-many relationship

--------------------------------------------------------------------------
QUERY #30 - ViewEnrolledCoursesServlet.java - GET ENROLLED COURSES
--------------------------------------------------------------------------
Query:
  SELECT c.name AS course_name,
         d.division_name,
         f.name AS faculty_name
  FROM Enrolls e
  JOIN Student s ON e.s_id = s.s_id
  JOIN Course c ON e.c_id = c.c_id
  JOIN Division d ON e.division_id = d.division_id
  LEFT JOIN Teaches t ON t.c_id = e.c_id AND t.division_id = e.division_id
  LEFT JOIN Faculty f ON f.f_id = t.f_id
  WHERE s.email = ?

Purpose:
  Displays the courses a student is enrolled in, along with division
  and faculty name.

Explanation:
  - Uses FOUR JOINs and TWO LEFT JOINs
  - LEFT JOIN on Teaches and Faculty because a course might not have a
    faculty assigned yet (the join might return NULL)
  - INNER JOINs: Enrolls->Student, Enrolls->Course, Enrolls->Division
  - LEFT JOINs: Enrolls->Teaches->Faculty
  - Filters by the logged-in student's email
  - This demonstrates the use of LEFT JOIN vs INNER JOIN

--------------------------------------------------------------------------
QUERY #31 - ViewTimetableServlet.java - GET ALL CLASSROOMS
--------------------------------------------------------------------------
Query:
  SELECT classroom_id, room_number FROM Classroom

Purpose:
  Fetches all classrooms for the dropdown selector on the timetable page.

--------------------------------------------------------------------------
QUERY #32 - ViewTimetableServlet.java - GET TIMETABLE FOR A CLASSROOM
--------------------------------------------------------------------------
Query:
  SELECT t.day_of_week,
         t.slot_id,
         c.name AS course_name
  FROM Timetable t
  JOIN Course c ON c.c_id = t.course_id
  WHERE t.classroom_id = ?

Purpose:
  Fetches the weekly timetable for a specific classroom.

Explanation:
  - JOINs Timetable with Course to get course names
  - Filters by the selected classroom ID
  - Returns day of week, time slot, and course name
  - Data is organized into a HashMap with key "day_slot" for grid display

--------------------------------------------------------------------------
QUERY #33 - ClassroomFinderPageServlet.java - GET ALL TIME SLOTS
--------------------------------------------------------------------------
Query:
  SELECT * FROM TimeSlot

Purpose:
  Fetches all available time slots for the classroom finder dropdown.

--------------------------------------------------------------------------
QUERY #34 - FindClassroomServlet.java - FIND AVAILABLE CLASSROOMS
--------------------------------------------------------------------------
Query:
  SELECT classroom_id, room_number
  FROM Classroom
  WHERE classroom_id NOT IN (
      SELECT classroom_id
      FROM Timetable
      WHERE day_of_week = ?
      AND slot_id = ?

      UNION

      SELECT classroom_id
      FROM ClassroomBooking
      WHERE booking_date = ?
      AND slot_id = ?
  )

Purpose:
  Finds classrooms that are FREE on a given date and time slot.

Explanation:
  - This is the most complex SUBQUERY in the project
  - The inner query uses UNION to combine TWO sources of "occupied" rooms:
      1. Timetable: Regular scheduled classes (by day of week)
      2. ClassroomBooking: One-time bookings (by exact date)
  - NOT IN: Excludes all occupied rooms from the full Classroom list
  - The day_of_week is derived from the date using Java's DayOfWeek enum
  - Returns only rooms that are available at the requested time

--------------------------------------------------------------------------
QUERY #35 - BookClassroomServlet.java - BOOK A CLASSROOM
--------------------------------------------------------------------------
Query:
  INSERT INTO ClassroomBooking
  (classroom_id, booking_date, slot_id, booked_by_email, purpose)
  VALUES (?, ?, ?, ?, 'Finder Booking')

Purpose:
  Books an available classroom for a specific date and time slot.

Explanation:
  - Records who booked (via email from session) and when
  - Purpose is hardcoded as 'Finder Booking' for quick bookings
  - Links to Classroom table via classroom_id

--------------------------------------------------------------------------
QUERY #36 - CreateBookingServlet.java - GET CLASSROOMS FOR DROPDOWN
--------------------------------------------------------------------------
Query:
  SELECT classroom_id, room_number FROM Classroom

Purpose:
  Loads classroom list for the booking creation form.

--------------------------------------------------------------------------
QUERY #37 - CreateBookingServlet.java - GET CLUB ID FROM ADMIN EMAIL
--------------------------------------------------------------------------
Query:
  SELECT club_id FROM Club WHERE admin_email=?

Purpose:
  Finds the club associated with the logged-in club admin.

Explanation:
  - Each club has an admin_email field
  - Used to link the booking request to the correct club

--------------------------------------------------------------------------
QUERY #38 - CreateBookingServlet.java - INSERT BOOKING REQUEST
--------------------------------------------------------------------------
Query:
  INSERT INTO BookingRequest
  (club_id, classroom_id, booking_date, start_time, end_time, purpose)
  VALUES (?, ?, ?, ?, ?, ?)

Purpose:
  Creates a new classroom booking request from a club admin.

Explanation:
  - The request starts with default status (likely 'PENDING')
  - Admin will later approve or reject this request
  - Stores the full time range (start_time, end_time) and purpose

--------------------------------------------------------------------------
QUERY #39 - AdminBookingServlet.java - VIEW ALL BOOKING REQUESTS
--------------------------------------------------------------------------
Query:
  SELECT br.request_id,
         c.club_name,
         cl.room_number,
         br.booking_date,
         br.start_time,
         br.end_time,
         br.status
  FROM BookingRequest br
  JOIN Club c ON br.club_id = c.club_id
  JOIN Classroom cl ON br.classroom_id = cl.classroom_id
  ORDER BY br.booking_date DESC

Purpose:
  Fetches all booking requests with club name and room number for
  the admin to manage.

Explanation:
  - JOINs BookingRequest -> Club (for club name) and -> Classroom (for room number)
  - ORDER BY booking_date DESC shows newest requests first
  - Admin can see status: PENDING, APPROVED, or REJECTED

--------------------------------------------------------------------------
QUERY #40 - ApproveBookingServlet.java - GET BOOKING DETAILS
--------------------------------------------------------------------------
Query:
  SELECT classroom_id, booking_date, start_time, end_time
  FROM BookingRequest
  WHERE request_id = ?

Purpose:
  Gets the details of the booking request to check for conflicts.

--------------------------------------------------------------------------
QUERY #41 - ApproveBookingServlet.java - CONFLICT CHECK
--------------------------------------------------------------------------
Query:
  SELECT *
  FROM BookingRequest
  WHERE classroom_id = ?
  AND booking_date = ?
  AND status = 'APPROVED'
  AND (
      (start_time < ? AND end_time > ?)
      OR
      (start_time < ? AND end_time > ?)
      OR
      (? <= start_time AND ? >= end_time)
  )

Purpose:
  Checks if there is any APPROVED booking that conflicts (overlaps in time)
  with the booking being approved.
 
Explanation:
  - This is CONFLICT DETECTION logic
  - Checks three overlap scenarios:
      1. Existing booking starts before new one ends AND ends after new one starts
      2. Existing booking starts before new one ends AND ends after new one starts
      3. New booking completely contains the existing booking
  - Only checks against 'APPROVED' bookings (not PENDING or REJECTED)
  - If ANY conflict exists, the approval is denied

--------------------------------------------------------------------------
QUERY #42 - ApproveBookingServlet.java - APPROVE BOOKING
--------------------------------------------------------------------------
Query:
  UPDATE BookingRequest
  SET status = 'APPROVED'
  WHERE request_id = ?

Purpose:
  Updates the booking request status to APPROVED after passing conflict check.

--------------------------------------------------------------------------
QUERY #43 - RejectBookingServlet.java - REJECT BOOKING
--------------------------------------------------------------------------
Query:
  UPDATE BookingRequest SET status='REJECTED' WHERE request_id=?

Purpose:
  Updates the booking request status to REJECTED.

--------------------------------------------------------------------------
QUERY #44 - ViewMyRequestsServlet.java - VIEW CLUB'S OWN REQUESTS
--------------------------------------------------------------------------
Query:
  SELECT br.request_id,
         cl.room_number,
         br.booking_date,
         br.start_time,
         br.end_time,
         br.purpose,
         br.status
  FROM BookingRequest br
  JOIN Club c ON br.club_id = c.club_id
  JOIN Classroom cl ON br.classroom_id = cl.classroom_id
  WHERE c.admin_email = ?
  ORDER BY br.booking_date DESC

Purpose:
  Fetches all booking requests made by the logged-in club admin.

Explanation:
  - Filters by the club admin's email
  - JOINs to get room number and club info
  - Shows purpose and current status of each request
  - Ordered by date, newest first


================================================================================
10. DATABASE TABLES IDENTIFIED FROM QUERIES
================================================================================

Based on all the SQL queries analyzed, the project uses these database tables:

+--------------------+--------------------------------------------------+
| TABLE NAME         | KEY COLUMNS                                      |
+--------------------+--------------------------------------------------+
| Users              | email, password, role                            |
| Student            | s_id, name, email, dept_id, division_id          |
| Faculty            | f_id, name, email, dept_id                       |
| Course             | c_id, name, dept_id                              |
| Department         | dept_id, dept_name                               |
| Division           | division_id, division_name                       |
| Teaches            | f_id, c_id, division_id (junction table)         |
| Enrolls            | s_id, c_id, division_id (junction table)         |
| Attendance         | s_id, c_id, attendance_date, lecture_no, status  |
| Timetable          | classroom_id, day_of_week, slot_id, course_id    |
| TimeSlot           | slot_id, (start_time, end_time)                  |
| Classroom          | classroom_id, room_number                        |
| ClassroomBooking   | classroom_id, booking_date, slot_id,             |
|                    | booked_by_email, purpose                         |
| Club               | club_id, club_name, admin_email                  |
| BookingRequest     | request_id, club_id, classroom_id,               |
|                    | booking_date, start_time, end_time,              |
|                    | purpose, status                                  |
+--------------------+--------------------------------------------------+

ENTITY RELATIONSHIPS:
  - Student  -> Department  (Many-to-One)
  - Student  -> Division    (Many-to-One)
  - Faculty  -> Department  (Many-to-One)
  - Course   -> Department  (Many-to-One)
  - Faculty <-> Course      (Many-to-Many via Teaches)
  - Student <-> Course      (Many-to-Many via Enrolls)
  - Student  -> Attendance  (One-to-Many)
  - Course   -> Attendance  (One-to-Many)
  - Classroom -> Timetable  (One-to-Many)
  - Club     -> BookingRequest (One-to-Many)
  - Classroom -> BookingRequest (One-to-Many)
  - Classroom -> ClassroomBooking (One-to-Many)


================================================================================
                          END OF DOCUMENT
================================================================================
Document Prepared On: 22 March 2026
Project: iCampus - Intelligent Campus Management System
Total SQL Queries Analyzed: 44
Total Java Files: 40 (3 Models + 5 DAOs + 29 Servlets + 2 Utilities + 1 Test)
Total JSP Pages: 27
================================================================================
