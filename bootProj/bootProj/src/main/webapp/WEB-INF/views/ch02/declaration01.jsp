<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<title>306호의 spring</title>
</head>
<body>
	<!-- 선언문 태그를 작성. 정수형 변수 data에 50을 할당(대입) -->
	<%!
		int data = 50;
	%>
	
	<%//스크립틀릿 태그 작성.
		out.println("<p>data : " + data + "</p>");
	%>
</body>
</html>