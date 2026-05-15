<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<jsp:include page="includes/header.jsp" />

<div class="card">
<h2>Available Classrooms</h2>

<table border="1">

<tr>
<th>Room Number</th>
<th>Action</th>
</tr>

<%
List<Map<String,Object>> rooms =
(List<Map<String,Object>>) request.getAttribute("availableRooms");

String date = (String) request.getAttribute("date");
int slotId = (Integer) request.getAttribute("slotId");

if(rooms != null){
    for(Map<String,Object> room : rooms){
%>

<tr>

<td><%= room.get("room_number") %></td>

<td>

<%
String userRoleAC = (String) session.getAttribute("userRole");
if (!"CLUB_ADMIN".equals(userRoleAC)) {
%>
<a href="bookClassroom?roomId=<%= room.get("classroom_id") %>&date=<%= date %>&slotId=<%= slotId %>">
Book
</a>
<%
} else {
%>
<span style="color:#888;">View Only</span>
<%
}
%>

</td>

</tr>

<%
    }
}
%>

</table>
</div>

<jsp:include page="includes/footer.jsp" />
