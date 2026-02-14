<%@ page isELIgnored="false"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!-- Bootstrap 5 CSS -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" 
      rel="stylesheet">

<div class="container">
<c:choose>
<c:when test="${!empty empsData.getContent()}">

<h1 style="color:red;text-align:center">Employee Report</h1>

<table border=1 class="table" align="center" bgcolor="cyan">

<tr style="color:red" class="table-danger">
<th>empno</th><th>empname</th><th>job</th><th>salary</th><th>deptno</th><th>operations</th>
</tr>

<c:forEach var="emp" items="${empsData.getContent() }">

<tr style="color:blue" class="table-success">
<td>${emp.empNo}</td>
<td>${emp.ename}</td>
<td>${emp.job}</td>
<td>${emp.sal}</td>
<td>${emp.deptno}</td>

<td><a href="emp_edit?no=${emp.empNo}" 
onclick="return confirm('Are you sure you want to edit this employee?')">
<img src="images/edit.png" width="30px" height="30px"></a>
    <a href="emp_delete?no=${emp.empNo}" 
     onclick="return confirm('Are you sure you want to delete this employee?')">
    <img src="images/delete.webp" width="30px" height="30px"></a></td>

</tr>

</c:forEach>
</table>


<p style="text-align:center">

    <!-- Previous -->
    <c:if test="${empsData.hasPrevious()}">
        <a href="emp_report?page=${empsData.pageable.pageNumber-1}">Previous</a>
        &nbsp;&nbsp;
    </c:if>

    <!-- First -->
    <c:if test="${!empsData.first}">
        <a href="emp_report?page=0">First</a>
        &nbsp;&nbsp;
    </c:if>

    <!-- Page Numbers -->
    <c:forEach var="i" begin="1" end="${empsData.totalPages}" step="1">
        [
        <a href="emp_report?page=${i-1}">${i}</a>
        ]
        &nbsp;&nbsp;
    </c:forEach>

    <!-- Last -->
    <c:if test="${!empsData.last}">
        <a href="emp_report?page=${empsData.totalPages-1}">Last</a>
        &nbsp;&nbsp;
    </c:if>

    <!-- Next -->
    <c:if test="${empsData.hasNext()}">
        <a href="emp_report?page=${empsData.pageable.pageNumber+1}">Next</a>
    </c:if>

</p>



</c:when>

<c:otherwise>
<h1 style="color:red;text-align:center">Employee not found</h1>
</c:otherwise>
</c:choose>

<br> <br>


<h3 style="text-align:center">
    <a href="/BootMVCProj05-MiniProject-CRUD-Operation/emp_add">
        Add Another Employee
    </a>
</h3>

<br>

<h3 style="text-align:center">
    <a href="/BootMVCProj05-MiniProject-CRUD-Operation/">
        Go To Home
    </a>
</h3>

</div>
