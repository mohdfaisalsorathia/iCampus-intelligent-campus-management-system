<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:include page="includes/header.jsp" />

<div class="dashboard-section">
    <h2>Welcome to Faculty Portal</h2>
    <p>Manage your classes, students, and schedules from here.</p>
</div>

<div class="dashboard-section">
    <h3><i class="fas fa-chalkboard-teacher"></i> Faculty Actions</h3>
    <div class="dashboard-links">
        <a href="facultyCourses">View Courses & Mark Attendance</a>
        <a href="classroomFinder">Classroom Finder</a>
        <a href="facultyBookings">My Booked Classrooms</a>
        <a href="viewTimetable">View Classroom Timetable</a>
    </div>
</div>

<jsp:include page="includes/footer.jsp" />