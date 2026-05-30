<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.Date"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!-- 페이지 디렉티브 -->
<!-- 태그라이브러리 디렉티브 -->
<!DOCTYPE html>
<html>
<head>
<title>306호의 spring</title>
</head>
<body>

	<p>
		Today's date : 
		<% //스크립틀릿
			out.print(new Date() + "<br />");
		%>
		<!-- 표현문 -->
		<%=new Date()%><br />
	</p>
	
</body>
</html>
















