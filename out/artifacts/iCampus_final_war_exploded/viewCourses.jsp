<%@ page import="java.util.List" %>
<%@ page import="com.college.model.Course" %>

<h2>Course List</h2>

<table border="1">
<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Department</th>
    <th>Action</th>
</tr>

<%
List<Course> courses =
    (List<Course>) request.getAttribute("courseList");

for (Course c : courses) {
%>
<tr>
    <td><%= c.getCId() %></td>
    <td><%= c.getName() %></td>
    <td><%= c.getDeptName() %></td>
    <td>
        <a href="deleteCourse?id=<%= c.getCId() %>">Delete</a>
    </td>
</tr>
<% } %>
</table>