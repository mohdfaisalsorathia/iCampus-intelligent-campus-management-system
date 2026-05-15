<jsp:include page="includes/header.jsp" />

<div class="card">
<%@ page import="java.sql.ResultSet" %>
<%
int courseId = (int) request.getAttribute("courseId");
int divisionId = (int) request.getAttribute("divisionId");
%>

<h2>Mark Attendance</h2>

<form action="submitAttendance" method="post">

Date:
<input type="date" name="attendanceDate" required><br><br>

Lecture No:
<input type="number" name="lectureNo" required><br><br>

<input type="hidden" name="courseId" value="<%= courseId %>">
<input type="hidden" name="divisionId" value="<%= divisionId %>">

<table border="1">
<tr>
    <th>Student</th>
    <th>Present</th>
    <th>Absent</th>
</tr>

<%
ResultSet rs = (ResultSet) request.getAttribute("studentList");

while (rs != null && rs.next()) {
%>
<tr>
    <td>
        <%= rs.getString("name") %>
        <input type="hidden" name="studentId" value="<%= rs.getInt("s_id") %>">
    </td>
    <td><input type="radio" name="status_<%= rs.getInt("s_id") %>" value="Present" required></td>
    <td><input type="radio" name="status_<%= rs.getInt("s_id") %>" value="Absent"></td>
</tr>
<% } %>

</table>

<br>
<button type="submit">Submit Attendance</button>

</form>
</div>

<jsp:include page="includes/footer.jsp" />
