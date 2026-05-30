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
	
	<div class="jumbotron"><!-- jumbo한 넓은 영역 -->
		<div class="container">
			<h1 class="display-3">로그인</h1>
		</div>
	</div>
	
	
	<div class="container" align="center">
		<div class="col-md-4 col-md-offset-4">
			<h3 class="form-signin-heading">Please sign in</h3>
			<form class="form-signin" action="/login" method="post">
				<div class="form-group">
					<label for="inputUserName" class="sr-only">User Name</label>
					<input type="text" class="form-control" placeholder="이메일을 입력해주세요" name="username"
						required autofocus />
				</div>
				<div class="form-group">
					<label for="inputPassword" class="sr-only">Password</label>
					<input type="password" class="form-control" placeholder="Password"
						name="password" required autofocus />
				</div>
				<button class="btn btn btn-lg btn-success btn-block" type="submit">로그인</button>
			</form>
		</div>
	</div>
	
	
	
	<footer class="container">
		<p>&copy; WebMarket</p>
	</footer>
</body>
</html>







