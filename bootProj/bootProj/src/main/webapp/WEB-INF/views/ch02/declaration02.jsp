<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<title>306호의 spring</title>
</head>
<body>
	<% //스크립틀릿
		//sum이라는 전역메소드를 호출(두 개의 파라미터 전달)
		//out : JSP에서 제공해주는 기본 객체
		out.println("2 + 3 = " + sum(2, 3)); // 2 + 3 = 5
		
		out.println("<p>age : " + age + "</p>");
		//out.println("<p>name : " + name + "</p>");//오류
	%>

	<%!//선언문 태그 작성
		//전역변수
		int age = 23;
	
		//int : 리턴 타입(정수형), a / b : 정수형 매개변수
		//전역 메소드
		int sum(int a, int b){
			return a + b;
		}//end sum
	 %>
	 
	<%
		//지역변수
		String name = "개똥이";
	%>
	
	<%
		out.println("<p>name : " + name + "</p>");//오류
	%>
</body>
</html>

