<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:include page="includes/header.jsp" />

<div class="dashboard-section">
    <h2>Club Resources Portal</h2>
    <p>Manage club events and classroom bookings.</p>
</div>

<div class="dashboard-section">
    <h3><i class="fas fa-users-cog"></i> Club Actions</h3>
    <div class="dashboard-links">
        <a href="createBooking">Request Classroom</a>
        <a href="classroomFinder">Classroom Finder</a>
        <a href="viewMyRequests">View My Requests</a>
    </div>
</div>

<jsp:include page="includes/footer.jsp" />