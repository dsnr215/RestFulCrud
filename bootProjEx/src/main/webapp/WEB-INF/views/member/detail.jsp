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
		<h2>회원 상세</h2>
	</div>

	<!-- 폼 페이지 -->
	<div class="row col-md-12 mb-4" style="float:left; clear:both;">
		<form action="/create" method="post">
			<!-- 폼 데이터 -->
			<div class="form-row">
				<label>ID :</label>
				<input type="text" value="${memberVO.memId}" readonly />
			</div>
			<div class="form-row">
				<label>이름 :</label>
				<input type="text" value="${memberVO.memName}" readonly />
			</div>
			<div class="form-row">
				<label>전화번호 :</label>
				<input type="text" value="${memberVO.memTel}" readonly />
			</div>
			<div class="form-row">
				<label>주소 :</label>
				<textarea rows="3" readonly>${memberVO.memAddr}</textarea>
			</div>
			<p>
                <!-- 목록 URL-->
				<a href="/list" class="btn btn-primary">목록</a>
	
				<!-- 수정 URL-->
				<a href="/update?memId=${memberVO.memId}" class="btn btn-warning">수정</a>
				
				<!-- 삭제 URL-->
				<button type="button" id="btnDel" class="btn btn-danger">삭제</button>
			</p>
		</form>
	</div>

	<!-- 삭제를 위한 가려진 폼페이지 
   요청URI : /delete
   요청파라미터 : request{bookId=132}
   요청방식 : post
   -->
	<form id="delForm" name="delForm" action="/delete" method="post">
		<input type="hidden" id="memId" name="memId" value="${memberVO.memId}" />
	</form>

	<script type="text/javascript">
		// document 내의 모든 요소들이 로딩된 후에 실행
		document.addEventListener("DOMContentLoaded", function() {
			const btnDel = document.querySelector("#btnDel");
			const delForm = document.querySelector("#delForm");

			// 도서 삭제 버튼 존재 여부 체크
			if (btnDel != null) {
				btnDel.addEventListener("click", function() {

					delForm.submit();
					//console.log("btnDel 클릭");
				})
			}
		})
	</script>

<jsp:include page="../include/footer.jsp" />
</body>
</html>