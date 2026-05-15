<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<jsp:include page="includes/header.jsp" />

<div class="card">
<h2>Classroom Timetable</h2>

<form action="viewTimetable" method="get">

Select Classroom:

<select name="classroomId">

<%
List<Map<String,Object>> rooms =
(List<Map<String,Object>>) request.getAttribute("classrooms");

if(rooms != null){
    for(Map<String,Object> room : rooms){
%>

<option value="<%= room.get("classroom_id") %>">
Room <%= room.get("room_number") %>
</option>

<%
    }
}
%>

</select>

<button type="submit">View Timetable</button>

</form>

<br><br>

<table border="1" cellpadding="8">

<tr>
<th>Day / Slot</th>
<th>1</th>
<th>2</th>
<th>3</th>
<th>4</th>
<th>5</th>
<th>6</th>
</tr>

<tr>
<td>MON</td>
<td>${table['MON_1']}</td>
<td>${table['MON_2']}</td>
<td>${table['MON_3']}</td>
<td>${table['MON_4']}</td>
<td>${table['MON_5']}</td>
<td>${table['MON_6']}</td>
</tr>

<tr>
<td>TUE</td>
<td>${table['TUE_1']}</td>
<td>${table['TUE_2']}</td>
<td>${table['TUE_3']}</td>
<td>${table['TUE_4']}</td>
<td>${table['TUE_5']}</td>
<td>${table['TUE_6']}</td>
</tr>

<tr>
<td>WED</td>
<td>${table['WED_1']}</td>
<td>${table['WED_2']}</td>
<td>${table['WED_3']}</td>
<td>${table['WED_4']}</td>
<td>${table['WED_5']}</td>
<td>${table['WED_6']}</td>
</tr>

<tr>
<td>THU</td>
<td>${table['THU_1']}</td>
<td>${table['THU_2']}</td>
<td>${table['THU_3']}</td>
<td>${table['THU_4']}</td>
<td>${table['THU_5']}</td>
<td>${table['THU_6']}</td>
</tr>

<tr>
<td>FRI</td>
<td>${table['FRI_1']}</td>
<td>${table['FRI_2']}</td>
<td>${table['FRI_3']}</td>
<td>${table['FRI_4']}</td>
<td>${table['FRI_5']}</td>
<td>${table['FRI_6']}</td>
</tr>

<tr>
<td>SAT</td>
<td>${table['SAT_1']}</td>
<td>${table['SAT_2']}</td>
<td>${table['SAT_3']}</td>
<td>${table['SAT_4']}</td>
<td>${table['SAT_5']}</td>
<td>${table['SAT_6']}</td>
</tr>

</table>
</div>

<jsp:include page="includes/footer.jsp" />
