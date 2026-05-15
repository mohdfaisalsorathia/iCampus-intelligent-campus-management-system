<jsp:include page="includes/header.jsp" />

<div class="card">
<%@ page import="java.sql.ResultSet" %>

<h2>Enroll in Course</h2>

<form action="enrollCourse" method="post">

Course:
<select name="courseId">
<%
ResultSet rs = (ResultSet) request.getAttribute("courseList");

while (rs != null && rs.next()) {
%>
    <option value="<%= rs.getInt("c_id") %>">
        <%= rs.getString("name") %>
    </option>
<% } %>
</select>

<br><br>
<button type="submit">Enroll</button>

</form>

<a href="studentDashboard.jsp">Back</a>
</div>

<jsp:include page="includes/footer.jsp" />
