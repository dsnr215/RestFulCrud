<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<title>306호의 spring</title>
<!-- 링크 렐르 흐 -->
<link rel="stylesheet" href="/css/bootstrap.min.css" />
</head>
<body>
	<nav class="navbar navbar-expand navbar-dark bg-dark">
		<!-- 내용이 들어감 -->
		<div class="container">
			<div class="navbar-header">
				<a class="navbar-brand" href="/welcome">Home</a>
			</div>
		</div>
	</nav>
	<%! //선언문
		//전역 변수
		String greeting = "Welcome to Web Shopping Mall";
		String tagline = "Welcome to Web Market!";
	%>
	<div class="jumbotron"><!-- jumbo한 넓은 영역 -->
		<div class="container">
			<h1 class="display-3"><%=greeting%></h1>
		</div>
	</div>
	<div class="container">
		<div class="text-center"><!-- 텍스트 가로방향 가운데 정렬 -->
			<!-- 표현문 -->
			<h3><%=tagline%></h3>
		</div>
		<hr /><!-- 가로선 -->
	</div>
	<footer class="container">
		<p>&copy; WebMarket</p>
	</footer>
</body>
</html>







