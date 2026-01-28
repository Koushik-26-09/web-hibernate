<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page isELIgnored = "false"  %>
<!DOCTYPE html>
<html>
<head>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
      rel="stylesheet"
      integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
      crossorigin="anonymous">
      
<meta charset="UTF-8">
<title>Employees</title>
</head>
<body>
	<div class='container-fluid text-white p-3 bg-dark text-center'>
		<h1>List of Employees:</h1>
		<c:out value="${msg} " />
		<table class='table   table-hover'>
			<tr>
				<th>Emp id</th>
				<th>First Name</th>
				<th>Second Name</th>
				<th>Dob</th>
				<th>Qualification</th>
			</tr>
			
			<c:forEach var='l2' items='${list}'>
	        	<tr>
		            <td>${l2.getEmpid()} </td>
		            <td>${l2.getEmpfname()}</td>
		            <td> ${l2.getEmplname()}</td>
		            <td> ${l2.getEmpdob()}</td>
		            <td>
	            		<c:forEach var='l3' items="${l2.getQual()}">
	            			${l3.getQname()}, 
	            		</c:forEach>
	            	</td>
	        	</tr>
        </c:forEach>
		</table>
		<a href="index.jsp" class='link-light' >Back</a>
		
	</div>

	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"
	        integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI"
	        crossorigin="anonymous"></script>
</body>
</html>