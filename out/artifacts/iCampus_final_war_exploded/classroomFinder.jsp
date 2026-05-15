<jsp:include page="includes/header.jsp" />

<div class="card">
<%@ page import="java.sql.ResultSet" %>

<h2>Classroom Finder</h2>

<form action="findClassroom" method="post">

Date:
<input type="date" name="date" required>

<br><br>

Slot:
<select name="slotId">

<%
ResultSet slots = (ResultSet) request.getAttribute("slotList");

if(slots != null){
while(slots.next()){
%>

<option value="<%= slots.getInt("slot_id") %>">
<%= slots.getString("slot_name") %>
</option>

<%
}}
%>

</select>

<br><br>

<button type="submit">Find Available Classrooms</button>

</form>
</div>

<jsp:include page="includes/footer.jsp" />
