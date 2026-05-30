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
	
	<div class="row" style="width:100%;">
		<!-- 
		<form>~</form> 태그 안에 내용(폼데이터)이 서버(내장 톰켓)로 전송됨
	    서버로 전달되는 항목들은 form 태그 안에 존재해야 함.
	    name 속성은 key로, value 속성을 value로 판단함
	    -->
	    <!-- 
	    private String memId; 	// MEM_ID
		private String memName; // MEM_NAME
		private String memTel;  // MEM_TEL
		private String memAddr; // MEM_ADDR
		private Date regDt; 	// REG_DT
		private int atchFileId; // ATCH_FILE_ID
	     -->
	   	<form action="/create" method="post" style="width:100%;"><!-- MultipartFile(파일첨부) -->
	   		<!-- col-md-12: width: 100% -->
	   		<div class="col-md-12">
	   			<div class="card card-primary">
	   			
	   				<div class="card-header">
	   					<h3 class="card-title">회원 등록</h3>
	   				</div>
	   				
	   				<div class="card-body">
	   					<div class="form-group">
	   						<label for="memId">ID</label>
	   						<input type="text" name="memId" class="form-control" required placeholder="ID" />
	   					</div>
	   						
	   					<div class="form-group">
	   						<label for="memName">이름</label>
	   						<input type="text" name="memName" class="form-control" required placeholder="이름" />
	   					</div>	
	   					
	   					<div class="form-group">
	   						<label for="memTel">전화번호</label>
	   						<input type="number" name="memTel" class="form-control" required placeholder="전화번호" />
	   					</div>	
	   					
	   					<div class="form-group">
	   						<label for="memAddr">주소</label>
					        <textarea id="contents" name="memAddr" class="form-control" required placeholder="주소" 
					        rows="3" cols="50" >
					        </textarea>  
	   					</div>
	   					
			        	<input type="submit" id="btnSubmit" value="저장" class="btn btn-primary" />
			        	<a href="/list" class="btn btn-info">목록보기</a>
	   				</div>
	   				
	   				<div class="card-footer"></div>
	   			</div><!-- end .card card-primary -->
			</div><!-- end .col-md-12 -->
		</form>
	</div><!-- end .row -->

	<jsp:include page="../include/footer.jsp" />
</body>
</html>