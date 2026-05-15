<jsp:include page="includes/header.jsp" />

<div class="card">
<%@ page import="java.sql.ResultSet" %>

<h2>Manage Booking Requests</h2>

<table border="1">
<tr>
    <th>Club</th>
    <th>Room</th>
    <th>Date</th>
    <th>Time</th>
    <th>Status</th>
    <th>Action</th>
</tr>

<%
ResultSet rs = (ResultSet) request.getAttribute("bookingList");

while (rs != null && rs.next()) {
%>
<tr>
    <td><%= rs.getString("club_name") %></td>
    <td><%= rs.getString("room_number") %></td>
    <td><%= rs.getDate("booking_date") %></td>
    <td>
        <%= rs.getTime("start_time") %> -
        <%= rs.getTime("end_time") %>
    </td>
    <td><%= rs.getString("status") %></td>
    <td>
        <% if (rs.getString("status").equals("PENDING")) { %>
            <a href="approveBooking?id=<%= rs.getInt("request_id") %>">Approve</a>
            |
            <a href="rejectBooking?id=<%= rs.getInt("request_id") %>">Reject</a>
        <% } else if (rs.getString("status").equals("APPROVED")) { %>
            <a href="unapproveBooking?id=<%= rs.getInt("request_id") %>"
               onclick="return confirm('Are you sure you want to unapprove and remove this booking?');"
               style="color:red;">Unapprove</a>
        <% } %>
    </td>
</tr>
<% } %>

</table>

<a href="adminDashboard.jsp">Back</a>
</div>

<jsp:include page="includes/footer.jsp" />
