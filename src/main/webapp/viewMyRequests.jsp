<jsp:include page="includes/header.jsp" />

<div class="card">
<%@ page import="java.sql.ResultSet" %>

<h2>My Booking Requests</h2>

<table border="1">
<tr>
    <th>Room</th>
    <th>Date</th>
    <th>Time</th>
    <th>Purpose</th>
    <th>Status</th>
</tr>

<%
ResultSet rs = (ResultSet) request.getAttribute("myRequests");

while (rs != null && rs.next()) {
%>
<tr>
    <td><%= rs.getString("room_number") %></td>
    <td><%= rs.getDate("booking_date") %></td>
    <td>
        <%= rs.getTime("start_time") %> -
        <%= rs.getTime("end_time") %>
    </td>
    <td><%= rs.getString("purpose") %></td>
    <td>
        <% String status = rs.getString("status"); %>
        <% if(status.equals("APPROVED")) { %>
            <span style="color:green;"><%= status %></span>
        <% } else if(status.equals("REJECTED")) { %>
            <span style="color:red;"><%= status %></span>
        <% } else { %>
            <span style="color:orange;"><%= status %></span>
        <% } %>
    </td>
</tr>
<% } %>

</table>

<br>
<a href="clubDashboard.jsp">Back</a>
</div>

<jsp:include page="includes/footer.jsp" />
