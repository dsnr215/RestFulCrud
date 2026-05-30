<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<title>306호의 spring</title>
</head>
<body>
	
	<% //스크립틀릿
		//지역변수 a, b, sum => scriptlet01_jsp.java 내(..Service메소드)에서만 사용됨
		//선언과 동시에 값을 할당 => 초기화
		int a = 2;
		int b = 3;
		int sum = a + b;
		
		//JSP 기본객체인 out객체의 println메소드 사용
		out.println("<p>2 + 3 = " + sum + "</p>");
	 %>
</body>
</html>
















