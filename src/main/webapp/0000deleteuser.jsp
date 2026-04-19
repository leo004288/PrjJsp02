
<%@page import="db.oooodbdelete"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%
 
 	request.setCharacterEncoding("utf-8");
 	String userid   = request.getParameter("userid");
 	String username = request.getParameter("username");
 	String email    = request.getParameter("email");
 	
 	// db 에 넘김 
 	oooodbdelete db = new oooodbdelete();
 	db.deleteUser(username);
 	
 	response.sendRedirect("http://localhost:8080/PrjJsp02/");
 	
 	System.out.println(username);
 	
 
 %>   
       
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

</body>
</html>