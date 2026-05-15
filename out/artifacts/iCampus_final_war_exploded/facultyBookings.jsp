<jsp:include page="includes/header.jsp" />

<div class="card">
<%@ page import="java.sql.ResultSet" %>

<h2>My Booked Classrooms</h2>

<table border="1">
<tr>
    <th>Room Number</th>
    <th>Date</th>
    <th>Time Slot</th>
    <th>Purpose</th>
</tr>

<%
ResultSet rs = (ResultSet) request.getAttribute("facultyBookings");

if (rs != null) {
    boolean hasRows = false;
    while (rs.next()) {
        hasRows = true;
%>
<tr>
    <td><%= rs.getString("room_number") %></td>
    <td><%= rs.getDate("booking_date") %></td>
    <td><%= rs.getString("slot_name") %></td>
    <td><%= rs.getString("purpose") %></td>
</tr>
<%
    }
    if (!hasRows) {
%>
<tr>
    <td colspan="4" style="text-align:center; padding:20px; color:#888;">No bookings found.</td>
</tr>
<%
    }
}
%>

</table>

<br>
<a href="facultyDashboard.jsp">Back</a>
</div>

<jsp:include page="includes/footer.jsp" />
