<%
    String roleSide = (String) session.getAttribute("userRole");
    if (roleSide == null) { roleSide = ""; }
%>
<aside class="sidebar">
    <div class="sidebar-header">
        <div class="logo-icon"><i class="fas fa-graduation-cap"></i></div>
        <h2 class="logo-text">iCampus ERP</h2>
    </div>
    <ul class="sidebar-menu">
        <% if ("ADMIN".equals(roleSide)) { %>
            <li><a href="adminDashboard.jsp"><i class="fas fa-tachometer-alt"></i> Dashboard</a></li>
            <li class="menu-header">Student Management</li>
            <li><a href="addStudent.jsp"><i class="fas fa-user-plus"></i> Add Student</a></li>
            <li><a href="viewStudents"><i class="fas fa-users"></i> View Students</a></li>
            
            <li class="menu-header">Faculty Management</li>
            <li><a href="addFaculty.jsp"><i class="fas fa-chalkboard-teacher"></i> Add Faculty</a></li>
            <li><a href="viewFaculty"><i class="fas fa-list"></i> View Faculty</a></li>
            <li><a href="assignCourse"><i class="fas fa-tasks"></i> Assign Course</a></li>
            
            <li class="menu-header">Course Management</li>
            <li><a href="addCourse.jsp"><i class="fas fa-book-open"></i> Add Course</a></li>
            <li><a href="viewCourses"><i class="fas fa-layer-group"></i> View Courses</a></li>
            
            <li class="menu-header">System</li>
            <li><a href="manageBookings"><i class="fas fa-calendar-check"></i> Manage Bookings</a></li>
            <li><a href="classroomFinder"><i class="fas fa-search-location"></i> Classroom Finder</a></li>
            <li><a href="viewTimetable"><i class="fas fa-table"></i> View Timetable</a></li>
            
        <% } else if ("STUDENT".equals(roleSide)) { %>
            <li><a href="studentDashboard.jsp"><i class="fas fa-tachometer-alt"></i> Dashboard</a></li>
            <li class="menu-header">My Learning</li>
            <li><a href="viewEnrolledCourses"><i class="fas fa-book"></i> My Courses</a></li>
            <li><a href="viewAttendance"><i class="fas fa-clock"></i> My Attendance</a></li>
            <li><a href="enrollCourse"><i class="fas fa-plus-circle"></i> Enroll Course</a></li>
            
        <% } else if ("FACULTY".equals(roleSide)) { %>
            <li><a href="facultyDashboard.jsp"><i class="fas fa-tachometer-alt"></i> Dashboard</a></li>
            <li class="menu-header">Faculty Area</li>
            <li><a href="facultyCourses"><i class="fas fa-book"></i> Courses & Attendance</a></li>
            <li><a href="classroomFinder"><i class="fas fa-search-location"></i> Classroom Finder</a></li>
            <li><a href="facultyBookings"><i class="fas fa-calendar-alt"></i> My Bookings</a></li>
            <li><a href="viewTimetable"><i class="fas fa-table"></i> View Timetable</a></li>
            
        <% } else if ("CLUB_ADMIN".equals(roleSide)) { %>
            <li><a href="clubDashboard.jsp"><i class="fas fa-tachometer-alt"></i> Dashboard</a></li>
            <li class="menu-header">Club Management</li>
            <li><a href="createBooking"><i class="fas fa-calendar-plus"></i> Request Classroom</a></li>
            <li><a href="classroomFinder"><i class="fas fa-search-location"></i> Classroom Finder</a></li>
            <li><a href="viewMyRequests"><i class="fas fa-tasks"></i> My Requests</a></li>
        <% } %>
    </ul>
</aside>
