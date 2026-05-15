<jsp:include page="includes/header.jsp" />

<div class="card">
<%@ page import="java.sql.ResultSet" %>

<h2>Request Classroom</h2>

<form action="createBooking" method="post">

Classroom:
<select name="classroomId">
<%
ResultSet rs = (ResultSet) request.getAttribute("classrooms");
while (rs != null && rs.next()) {
%>
<option value="<%= rs.getInt("classroom_id") %>">
    <%= rs.getString("room_number") %>
</option>
<% } %>
</select>

<br><br>

Date:
<input type="date" name="bookingDate" required><br><br>

Start Time:
<input type="time" name="startTime" required><br><br>

End Time:
<input type="time" name="endTime" required><br><br>

Purpose:
<textarea name="purpose"></textarea><br><br>

<button type="submit">Submit Request</button>

</form>
</div>

<jsp:include page="includes/footer.jsp" />
