<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!--
  디렉티브    접두어
 -->

<!-- /// 헤더 시작 /// -->
<jsp:include page="../include/header.jsp" />
<!-- /// 헤더 끝 /// -->

	<h2>도서 목록</h2>
	
	<!-- 폼페이지 
	col-md-12 : 영역의 가로 크기(width)가 100%
	-->
	<!-- action속성 및 값이 생략 시, 현재 URI(/list)를 재요청. 
		method는 GET(form 태그의 기본 HTTP 메소드는 GET임) 
	param : keyword=개똥이
	요청URI : /list?keyword=개똥이&mode=category or /list or /list?keyword=
	요청파라미터 : keyword=개똥이
	요청방식 : get
	-->
	<form action="/list" method="get" class="col-md-12" style="margin-bottom:50px;">
		<div class="col-md-6 float-left">
			<select name="mode" class="form-control">
				<option value="" selected disabled>선택해주세요</option>
				<option value="title"
					<c:if test="${param.mode=='title'}">selected</c:if>
				>제목</option>
				<option value="category"
					<c:if test="${param.mode=='category'}">selected</c:if>
				>카테고리</option>
				<option value="price"
					<c:if test="${param.mode=='price'}">selected</c:if>
				>가격</option>
			</select>
		</div>
		<div class="col-md-6 float-right">
			<div class="col-md-10 float-left">
				<!-- EL
				param : mode=title&keyword=개똥이
				param.keyword : 개똥이
				 -->
				<input type="text" name="keyword" value="${param.keyword}" class="form-control" placeholder="검색어를 입력해주세요" />
			</div>
			<div class="col-md-2 float-right">
				<button type="submit" id="btnSearch" class="btn btn-info btn-sm">검색</button>
			</div>
		</div>
	</form>
	
	<!-- mav.addObject("bookVOList", bookVOList); 
	EL(Expression-표현,Language-언어)
	
	[
		BookVO(bookId=273, title=개똥이의 여행273, category=소설273, price=12273, contents=즐거운 여행273, insertDate=Wed Apr 22 10:17:12 KST 2026), 
		BookVO(bookId=272, title=개똥이의 여행272, category=소설272, price=12272, contents=즐거운 여행272, insertDate=Wed Apr 22 10:17:12 KST 2026), 
		BookVO(bookId=271, title=개똥이의 여행271, category=소설271, price=12271, contents=즐거운 여행271, insertDate=Wed Apr 22 10:17:12 KST 2026)
		...
	]
	-->
	<table class="table table-hover" style="background-color:#FFFFFF;">
		<thead>
			<tr>
				<th>번호</th>
				<th>제목</th>
				<th>카테고리</th>
				<th>가격</th>
				<th>조회수</th>
			</tr>
		</thead>
		<tbody id="bookTbody">
		<!-- 
			forEach 태그? 배열(String[], int[][]), Collection(List, Set) 또는 
			Map(HashTable, HashMap, SortedMap)에 저장되어 있는 값들을 
			순차적으로 처리할 때 사용함. 자바의 for, do~while을 대신해서 사용함
			var : 변수
			items : 아이템(배열, Collection, Map)
			varStatus : 루프 정보를 담은 객체 활용
				- index : 루프 실행 시 현재 인덱스(0부터 시작)
				- count : 실행 회수(1부터 시작. 보통 행번호 출력)
			-->
			<!-- data : mav.addObject("bookVOList", bookVOList);
			mav.addObject("articlePage",articlePage);
			
			articlePage.content  : List<BookVO>
			bookVOList  		 : List<BookVO>
			-->
			<!-- row : bookVO 1행 -->
			<c:forEach var="bookVO" items="${articlePage.content}" varStatus="stat">
				<tr>
					<td>${bookVO.rnum}</td>
					<td><a href="/detail?bookId=${bookVO.bookId}">${bookVO.title}</a></td>
					<td>${bookVO.category}</td>
					<td>${bookVO.price}</td>
					<td>0</td>
				</tr>
			</c:forEach>
		</tbody>
		<tfoot>
			<!-- EL태그 정리 
				== : eq(equal)
				!= : ne(not equal)
				<  : lt(less than)
				>  : gt(greater than)
				<= : le(less equal)
				>= : ge(greater equal)
			 -->
			 <tr>
			 	<td colspan="5">
			 		<!-- /// 페이지네이션 시작 //// -->
			 		<div class="col-sm-12 col-md-7">
						<div class="dataTables_paginate paging_simple_numbers" id="example2_paginate">
							<ul class="pagination">
								<!-- startPage가 5보다 클 때에만 [이전] 활성화 -->
			 					<c:if test="${articlePage.startPage <= 5}">
			 						<c:set var="startDisabled" value="disabled" />
								</c:if>
								<li class="paginate_button page-item previous ${startDisabled}" id="example2_previous">
									<a href="/list?currentPage=${articlePage.startPage-5}&mode=${param.mode}&keyword=${param.keyword}" aria-controls="example2" data-dt-idx="0" tabindex="0" class="page-link">Previous</a>
								</li>
								
								<!-- 	   번호저장변수 블록시작번호 						  블록종료번호 -->
			 					<c:forEach var="pNo" begin="${articlePage.startPage}" end="${articlePage.endPage}">
									<li class="paginate_button page-item">
										<a href="/list?currentPage=${pNo}&mode=${param.mode}&keyword=${param.keyword}" aria-controls="example2" data-dt-idx="1" tabindex="0" class="page-link">${pNo}</a>
									</li>
								</c:forEach>
								<!-- 
									endPage < totalPages [다음] 활성화 
								NOT(endPage < totalPages)  NOT 활성화
									endPage >= totalPages     비활성화 
								-->
								<c:if test="${articlePage.endPage >= articlePage.totalPages}">
									<c:set var="endDisabled" value="disabled" /><!-- JSTL -->
								</c:if>
								<li class="paginate_button page-item next ${endDisabled}" id="example2_next"><!-- EL -->
									<a href="/list?currentPage=${articlePage.startPage+5}&mode=${param.mode}&keyword=${param.keyword}" aria-controls="example2" data-dt-idx="7" tabindex="0" class="page-link">Next</a>
								</li>
							</ul>
						</div>
					</div>
			 		<!-- /// 페이지네이션 끝 //// -->
			 	</td>
			 </tr>
		</tfoot>
	</table>
	<p>
		<a href="/create" class="btn btn-primary">책 생성</a>
	</p>

<!-- /// 푸터 시작 /// -->
<jsp:include page="../include/footer.jsp" />
<!-- /// 푸터 끝 /// -->










