<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:include page="includes/header.jsp" />

<div class="card">
<h2>Add Course</h2>

<form action="addCourse" method="post">
    Course Name:
    <input type="text" name="name" required><br><br>

    Department:
    <select name="deptId">
        <option value="1">IT</option>
    </select><br><br>

    <button type="submit">Add Course</button>
</form>
</div>

<jsp:include page="includes/footer.jsp" />
