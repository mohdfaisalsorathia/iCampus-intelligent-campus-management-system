<jsp:include page="includes/header.jsp" />

<div class="card">
<%@ page import="java.sql.ResultSet" %>

<h2>Edit Attendance</h2>

<form action="updateAttendance" method="post">

<input type="hidden" name="courseId" value="<%= request.getAttribute("courseId") %>">
<input type="hidden" name="date" value="<%= request.getAttribute("date") %>">
<input type="hidden" name="lectureNo" value="<%= request.getAttribute("lectureNo") %>">

<table border="1">
<tr>
    <th>Student</th>
    <th>Present</th>
    <th>Absent</th>
</tr>

<%
ResultSet rs = (ResultSet) request.getAttribute("attendanceList");

while (rs != null && rs.next()) {
int sid = rs.getInt("s_id");
String status = rs.getString("status");
%>
<tr>
    <td>
        <%= rs.getString("name") %>
        <input type="hidden" name="studentId" value="<%= sid %>">
    </td>
    <td>
        <input type="radio" name="status_<%= sid %>" value="Present"
        <%= status.equals("Present") ? "checked" : "" %>>
    </td>
    <td>
        <input type="radio" name="status_<%= sid %>" value="Absent"
        <%= status.equals("Absent") ? "checked" : "" %>>
    </td>
</tr>
<% } %>
</table>

<br>
<button type="submit">Update</button>

</form>
</div>

<jsp:include page="includes/footer.jsp" />
