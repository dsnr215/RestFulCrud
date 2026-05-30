<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<title>Spring</title>
<link rel="stylesheet" href="/css/basicStyle.css">
</head>
<body>
    <jsp:include page="../include/header.jsp" />

    <div class="row col-md-12" style="float:left; clear:both;">
		<h2>회원 수정</h2>
	</div>
	
   	<!-- 폼 페이지 -->
   	<div class="row col-md-12 mb-4" style="float:left; clear:both;">
		<form action="/update" method="post">
			<input type="hidden" name="memId" value="${memberVO.memId}" />
			<div class="form-row">
				<label>ID :</label>
				<input type="text" value="${memberVO.memId}" readonly />
			</div>
			<div class="form-row">
				<label>이름 :</label>
				<input type="text" name="memName" value="${memberVO.memName}" />
			</div>
			<div class="form-row">
				<label>전화번호 :</label>
				<input type="text" name="memTel" value="${memberVO.memTel}" />
			</div>
			<div class="form-row">
				<label>주소 :</label>
				<textarea name="memAddr" rows="3">${memberVO.memAddr}</textarea>
			</div>
			<p>
				<input type="submit" id="btnSubmit" value="저장" class="btn btn-primary" />
				<a href="/detail?memId=${memberVO.memId}" class="btn btn-warning">취소</a>
			</p>
		</form>
	</div>

    <jsp:include page="../include/footer.jsp" />
</body>
</html>