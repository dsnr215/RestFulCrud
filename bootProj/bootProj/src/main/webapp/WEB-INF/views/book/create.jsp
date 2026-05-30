<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!--
  디렉티브    접두어
 -->
<!-- /// 헤더 시작 /// -->
<jsp:include page="../include/header.jsp" />
<!-- /// 헤더 끝 /// -->

	<!-- 
		요청URI : /create
		요청파라미터(HTTP파라미터,쿼리스트링) : request{title=개똥이의 모험, category=소설, price=12000,contents=내용}
		요청방식 : post
		
		get방식 : 주소표시줄에 요청파라미터가 노출됨
		post방식 : 주소표시줄에 요청파라미터가 노출되지 않음. 주소창에 변화 없이
					데이터만 서버로 전달 됨
					
		[파일업로드]
		1. form 태그에  enctype="multipart/form-data"
		2. form 태그의 method속성의 값은 post
		3. <input type="file" name="uploadFiles" ...
	-->
	<!-- row : 1행 단위로 영역 구성 -->
	<div class="row" style="width:100%;">
		<form action="/create" method="post" style="width:100%;" enctype="multipart/form-data">
		<!-- col-md-12 : width:100%; -->
		<div class="col-md-12">
			<div class="card card-primary">
				<div class="card-header">
					<h3 class="card-title">도서 등록</h3>
				</div>
				<div class="card-body">
					<div class="form-group">
						<label for="title">제목</label>
						<input type="text" id="title" name="title" class="form-control" value="개똥이의 여행" required placeholder="제목" />
					</div>
					<div class="form-group">
						<label for="category">카테고리</label>
						<input type="text" id="category" name="category" class="form-control" value="소설" required placeholder="카테고리" />
					</div>
					<div class="form-group">
						<label for="category">가격</label>
						<input type="number" name="price" class="form-control" value="12000" required placeholder="가격" />
					</div>
					<div class="form-group">
						<label for="contents">도서상세</label>
						<!-- 	  행(줄수)   열(글자수)-->
						<textarea id="contents" id="contents" name="contents" rows="3" cols="50" class="form-control">도서상세</textarea>
					</div>
					<div class="form-group">
						<label for="contents">도서이미지</label>
						<div class="custom-file">
							<input type="file" class="custom-file-input" id="uploadFiles" name="uploadFiles" multiple /><!-- 다중파일업로드 -->
			                <label class="custom-file-label" for="exampleInputFile">Choose file</label>
			            </div>
					</div>
				</div>
				<div class="card-footer">
					<div class="form-group">
						<!-- <form>~</form> 태그 안에 내용(폼데이터)이 서버(내장 톰켓)로 전송됨
								서버로 전달되는 항목들은 form 태그 안에 존재해야 함.
								name 속성은 key로, value 속성을 value로 판단함
						 -->
						<input type="submit" id="btnSubmit" value="저장" class="btn btn-primary" />
						<a href="/list" class="btn btn-info">목록보기</a>
					</div>
				</div>
			</div>
		</div>
		</form>
	</div><!-- end row -->
	
	
	
<!-- /// 푸터 시작 /// -->
<jsp:include page="../include/footer.jsp" />
<!-- /// 푸터 끝 /// -->




