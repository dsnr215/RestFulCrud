<%@ page language="java" contentType="text/html; charset=UTF-8"%>

<!-- /// 헤더 시작 /// -->
<jsp:include page="../include/header.jsp" />
<!-- /// 헤더 끝 /// -->
	<div class="row col-md-12" style="float:left;clear:both;">
		<h2>도서 등록</h2>
	</div>
	
	<!--
	UPDATE BOOK
	SET    TITLE='개똥이',CATEGORY='소설',PRICE=12003,CONTENTS='내용'
	WHERE  BOOK_ID = 2
	요청URI : /update
	요청파라미터 : request{bookId=2,title=개똥이,category=소설,price=12003,contents=내용} 
	요청방식 : post
	 -->
	<div class="row col-md-12 mb-4" style="float:left;clear:both;">
		<!-- 폼페이지 -->
		<form action="/update" method="post">
			<input type="hidden" name="bookId" value="${bookVO.bookId}" readonly />
			<!-- 폼데이터 -->
			<p>제목 : <input type="text" name="title" class="form-control" value="${bookVO.title}"
						 required placeholder="제목" /></p>
			<p>카테고리 : <input type="text" name="category" class="form-control"
						 value="${bookVO.category}" required placeholder="카테고리" /></p>
			<p>가격 : <input type="number" name="price" class="form-control"
						 value="${bookVO.price}" required placeholder="가격" /></p>
			<p>도서상세 :
				<div id="contentsTemp"></div>
				<!-- 	  행(줄수)   열(글자수)-->
				<textarea id="contents" name="contents" rows="3" cols="50">${bookVO.contents}</textarea>
			</p>
			<p>
				도서이미지 : 
				<div class="input-group">
	               <div class="custom-file">
					<input type="file" class="custom-file-input" id="uploadFiles" name="uploadFiles" multiple /><!-- 다중파일업로드 -->
	                 <label class="custom-file-label" for="exampleInputFile">Choose file</label>
	               </div>
	            </div>
			</p>
			<p>
				<input type="submit" id="btnSubmit" value="저장" class="btn btn-primary" />
				<!-- 글 상세 URL 링크 -->
				<a href="/detail?bookId=${bookVO.bookId}">취소</a>
			</p>
		</form>
	</div>
<!-- /// 푸터 시작 /// -->
<jsp:include page="../include/footer.jsp" />
<!-- /// 푸터 끝 /// -->















