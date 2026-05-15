<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:include page="includes/header.jsp" />

<div class="dashboard-section">
    <h2>Welcome to Student Portal</h2>
    <p>Select an option below to manage your learning activities.</p>
</div>

<div class="dashboard-section">
    <h3><i class="fas fa-graduation-cap"></i> My Learning</h3>
    <div class="dashboard-links">
        <a href="viewEnrolledCourses">View My Courses</a>
        <a href="viewAttendance">View Attendance</a>
        <a href="enrollCourse">Enroll Course</a>
    </div>
</div>

<jsp:include page="includes/footer.jsp" />