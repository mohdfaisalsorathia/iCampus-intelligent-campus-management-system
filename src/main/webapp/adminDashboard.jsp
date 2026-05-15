<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:include page="includes/header.jsp" />

<div class="stats-grid">
    <div class="stat-card">
        <div class="stat-icon blue"><i class="fas fa-users"></i></div>
        <div class="stat-details">
            <h4>Total Students</h4>
            <p>--</p>
        </div>
    </div>
    <div class="stat-card">
        <div class="stat-icon green"><i class="fas fa-chalkboard-teacher"></i></div>
        <div class="stat-details">
            <h4>Total Faculty</h4>
            <p>--</p>
        </div>
    </div>
    <div class="stat-card">
        <div class="stat-icon purple"><i class="fas fa-book-open"></i></div>
        <div class="stat-details">
            <h4>Courses</h4>
            <p>--</p>
        </div>
    </div>
    <div class="stat-card">
        <div class="stat-icon orange"><i class="fas fa-calendar-check"></i></div>
        <div class="stat-details">
            <h4>Bookings</h4>
            <p>--</p>
        </div>
    </div>
</div>

<div class="dashboard-section">
    <h3><i class="fas fa-user-graduate"></i> Student Management</h3>
    <div class="dashboard-links">
        <a href="addStudent.jsp">Add Student</a>
        <a href="viewStudents">View Students</a>
    </div>
</div>

<div class="dashboard-section">
    <h3><i class="fas fa-chalkboard-teacher"></i> Faculty Management</h3>
    <div class="dashboard-links">
        <a href="addFaculty.jsp">Add Faculty</a>
        <a href="viewFaculty">View Faculty</a>
        <a href="assignCourse">Assign Course to Faculty</a>
    </div>
</div>

<div class="dashboard-section">
    <h3><i class="fas fa-book"></i> Course Management</h3>
    <div class="dashboard-links">
        <a href="addCourse.jsp">Add Course</a>
        <a href="viewCourses">View Courses</a>
    </div>
</div>

<div class="dashboard-section">
    <h3><i class="fas fa-cogs"></i> System & Tools</h3>
    <div class="dashboard-links">
        <a href="manageBookings">Manage Booking Requests</a>
        <a href="classroomFinder">Classroom Finder</a>
        <a href="viewTimetable">View Classroom Timetable</a>
    </div>
</div>

<jsp:include page="includes/footer.jsp" />