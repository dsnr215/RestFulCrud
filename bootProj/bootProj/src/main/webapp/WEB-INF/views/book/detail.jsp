<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!-- /// 헤더 시작 /// -->
<jsp:include page="../include/header.jsp" />
<!-- /// 헤더 끝 /// -->

	<h2>도서 등록</h2>
	
	<!-- 
		JSTL(JSP Standard Tag Library) : 개발자가 자주 사용하는 패턴을 모아놓은 집합
		=> BookController에서 보내준 데이터를 뷰에 표현하도록 도와줌
		JSTL은 maven에서 설정되어 있음. => pom.xml => jstl
		-->
		<!-- mav.addObject("bookVO", bookVO);
		BookVO(bookId=1, title=개똥이의 여행1, category=소설1, price=12001
			, contents=도서상세1, insertDate=Tue Apr 21 10:10:43 KST 2026)
		
		컨트롤러에서 mav 객체에 bookVO라는 이름으로 DB 검색 결과를 넣었으므로..
				mav.addObject("bookVO", bookVO);
		달러{bookVO.title} 형식으로 사용하게 됨
	 -->
	<p>${bookVO}</p>
	<!-- 폼페이지 -->
	<form action="/create" method="post">
		<!-- 폼데이터 -->
		<p>제목 : <input type="text" name="title" class="form-control" value="${bookVO.title}"
					 required placeholder="제목" readonly /></p>
		<p>카테고리 : <input type="text" name="category" class="form-control"
					 value="${bookVO.category}" required placeholder="카테고리" readonly /></p>
		<p>가격 : <input type="number" name="price" class="form-control"
					 value="${bookVO.price}" required placeholder="가격" readonly /></p>
		<p>도서상세 :
			<div id="contentsTemp"></div>
			<!-- 	  행(줄수)   열(글자수)-->
			<textarea id="contents" name="contents" rows="3" cols="50" readonly>${bookVO.contents}</textarea>
		</p>
		<!-- 
		BookVO(
			bookId=284, .., fileGroupNo=20260429003, fileGroupVO=FileGroupVO(
				fileGroupNo=20260429003, fileRegdate=Wed Apr 29 12:47:22 KST 2026, fileDetailVOList=[
						FileDetailVO(fileSn=1, fileGroupNo=20260429003, fileSaveLocate=/2026/04/29/573b95a1-214f-48f9-ac67-17686970258c_짱구2.jpg, fileSize=16834, fileExt=jpg, fileMime=image/jpeg, fileFancysize=16.44 KB, fileSaveDate=Wed Apr 29 12:47:22 KST 2026, fileDowncount=0), 
						FileDetailVO(fileSn=2, fileGroupNo=20260429003, fileSaveLocate=/2026/04/29/bf3941b3-2e30-49a3-93ab-9bf01984ffd5_쿠로미.png, fileSize=9505, fileExt=png, fileMime=image/png, fileFancysize=9.28 KB, fileSaveDate=Wed Apr 29 12:47:22 KST 2026, fileDowncount=0), 
						FileDetailVO(fileSn=3, fileGroupNo=20260429003, fileSaveLocate=/2026/04/29/6565dd09-72a4-4a05-97f5-a5f8bfee40c8_포켓몬1.jpg, fileSize=34083, fileExt=jpg, fileMime=image/jpeg, fileFancysize=33.28 KB, fileSaveDate=Wed Apr 29 12:47:22 KST 2026, fileDowncount=0)
				])
		)
		 -->
		<p>
			도서이미지 : 
			<div class="input-group">
               <!-- 
               bookVO.fileGroupVO.fileDetailVOList => List<FileDetailVO>
                -->
                <div class="col-12 product-image-thumbs">
	                <c:forEach var="fileDetailVO" items="${bookVO.fileGroupVO.fileDetailVOList}" varStatus="stat">
		                <div style="flex-direction: row">
		                   <div class="product-image-thumb active"><img src="/upload${fileDetailVO.fileSaveLocate}" 
			                   alt="${fileDetailVO.fileOriginalName}" title="${fileDetailVO.fileOriginalName}" 
			                   style="cursor:pointer;" data-toggle="modal" data-target="#modalImage"
			                   class="clsImages" data-file-save-locate="${fileDetailVO.fileSaveLocate}"
			                    data-file-original-name="${fileDetailVO.fileOriginalName}"  />
		                   </div>
		              
		                   <a href="/download?fileName=${fileDetailVO.fileSaveLocate}" class="btn btn-warning btn-sm" style="width: 110px">다운로드</a>
		                 </div>
	               </c:forEach>
	             </div>
            </div>
		</p>
		<p>
			<!-- <form>~</form> 태그 안에 내용(폼데이터)이 서버(내장 톰켓)로 전송됨
					서버로 전달되는 항목들은 form 태그 안에 존재해야 함.
					name 속성은 key로, value 속성을 value로 판단함
			 -->
			<a href="/list" class="btn btn-primary">목록</a>
			<!-- 글 수정 모드 URL 링크 -->
			<!-- mav.addObject("bookVO", bookVO);
			BookVO(bookId=1, title=개똥이의 여행1, category=소설1, price=12001
				, contents=도서상세1, insertDate=Tue Apr 21 10:10:43 KST 2026)
				
			요청URI : /update?bookId=2
			요청파라미터(HTTP 파라미터, 쿼리스트링) : bookId=2
			요청방식 : get
			 -->
			<a href="/update?bookId=${bookVO.bookId}">도서 수정</a>
			<button type="button" id="btnDel">도서 삭제</button><!-- 엘리먼트(요소) -->
		</p>
	</form>
	
	<!-- 삭제를 위한 가려진 폼페이지
	DELETE FROM BOOK
	WHERE  BOOK_ID = 132;
	
	요청URI : /delete
	요청파라미터 : request{bookId=132}
	요청방식 : post
	 -->
	<form id="delForm" name="delForm" action="/delete" method="post">
		<input type="text" id="bookId" name="bookId" value="${bookVO.bookId}" />
	</form>
	
	
<div class="modal fade" id="modalImage">
  <div class="modal-dialog modal-lg">
    <div class="modal-content">
      <div class="modal-header">
        <h4 class="modal-title" id="modalTitle">Large Modal</h4>
        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
          <span aria-hidden="true">&times;</span>
        </button>
      </div>
      <div class="modal-body" id="modalBody">
        <p>One fine body&hellip;</p>
      </div>
      <div class="modal-footer justify-content-between">
        <button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
        <button type="button" class="btn btn-primary">Save changes</button>
      </div>
    </div>
  </div>
</div>
	
	
<script type="text/javascript">
//document 내의 모든 요소들이 로딩된 후에 실행
//DOM : Document Object Model
document.addEventListener("DOMContentLoaded",function(){
	//오브젝트
	const btnDel = document.querySelector("#btnDel");//DOM
	const delForm = document.querySelector("#delForm");

	if(btnDel!=null){//도서 삭제 버튼이 있다면
		btnDel.addEventListener("click",function(){
			delForm.submit();
			//console.log("btnDel 클릭함");
		});
	}//end if
	
	//이미지 크게보기 모달 <img ... class="clsImages" />
	const objImages = document.querySelectorAll(".clsImages");
	
	objImages.forEach(function(obj, idx){
		//obj : 이미지 객체
		obj.addEventListener("click",function(){
			console.log("클릭!"+idx);
			
			//data-file-save-locate="/2026/04/29/6565dd09-72a4-4a05-97f5-a5f8bfee40c8_포켓몬1.jpg"
			let fileSaveLocate = obj.dataset.fileSaveLocate;
			console.log("objImages->fileSaveLocate : "+fileSaveLocate);
			
			//<div class="modal-body" id="modalBody">
			//JSP에서 빽틱의 경우 역슬러시를 써줌
			document.querySelector("#modalBody").innerHTML = 
				`<img src="/upload\${fileSaveLocate}" style="width:100%;" />`;
				
			//<div class="modal-body" id="modalTitle">
			//JSP에서 빽틱의 경우 역슬러시를 써줌
			let fileOriginalName = obj.dataset.fileOriginalName;
			console.log("objImages->fileOriginalName : "+fileOriginalName);
			document.querySelector("#modalTitle").innerHTML = fileOriginalName;
		});
	});
	
});
</script>

<!-- /// 푸터 시작 /// -->
<jsp:include page="../include/footer.jsp" />
<!-- /// 푸터 끝 /// -->





 