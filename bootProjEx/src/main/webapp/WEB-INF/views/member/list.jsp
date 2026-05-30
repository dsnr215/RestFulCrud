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
	
	<h2>도서 목록</h2>
	<form action="/list" method="get" class="search" style="margin-bottom: 50px;">
	
		<div class="search-option">
			<select name="mode" id="" class="form-control">
		        <option value="" selected disabled>선택</option>
		        <option value="memId" 
		        	<c:if test="${param.mode=='memId'}">selected</c:if>>ID
		        </option>
		        <option value="memAddr"
		        	<c:if test="${param.mode=='memAddr'}">selected</c:if>>주소
		        </option>
		    </select>
		</div>
		
		<div class="search-keyword">
		   <div class="search float-left">
		      <input type="text" name="keyword" value="" class="form-control" placeholder="검색어 입력"/>
		   </div>
		   <div class="search float-right">
		      <button type="submit" id="btnSearch" class="btn">검색</button>
		   </div>
		</div>
		
	</form>
	
	<table class="table table-hover" style="background-color: #ffffff">
	<thead>
		<tr>
			<th>번호</th>
			<th>ID</th>
			<th>이름</th>
			<th>전화번호</th>
			<th>주소</th>
		</tr>
	</thead>
	<tbody id="memTbody">
		<c:forEach var="memberVO" items="${articlePage.content}" varStatus="stat">
			<tr>
				<td>${stat.count + (articlePage.currentPage - 1) * 10}</td>
				<td><a href="/detail?memId=${memberVO.memId}">${memberVO.memId}</a></td>
				<td>${memberVO.memName}</td>
				<td>${memberVO.memTel}</td>
				<td>${memberVO.memAddr}</td>
			</tr>
		</c:forEach>
	</tbody>
	<tfoot>
		<tr>
			<td colspan="5">
				<div class="col-sm-12 col-md-7">
                  <div class="dataTables_paginate paging_simple_numbers" id="example2_paginate">
                     <ul class="pagination">

                     	<!-- [처음] 버튼 -->
                     	<c:set var="startDisabled" value=""/>
                        <c:if test="${articlePage.startPage <= 5}">
                     		<c:set var="startDisabled" value="disabled"/>
                     	</c:if>
                        <li class="paginate_button page-item previous ${startDisabled}">
                           <a href="/list?currentPage=1&mode=${param.mode}&keyword=${param.keyword}" class="page-link">처음</a>
                        </li>

                     	<!-- [이전] 버튼 -->
                        <li class="paginate_button page-item previous ${startDisabled}">
                           <a href="/list?currentPage=${articlePage.startPage - 5}&mode=${param.mode}&keyword=${param.keyword}" class="page-link">이전</a>
                        </li>
                        
						<c:forEach var="pNo" begin="${articlePage.startPage}" end="${articlePage.endPage}">
	                        <li class="paginate_button page-item">
	                        	<a href="/list?currentPage=${pNo}&mode=${param.mode}&keyword=${param.keyword}" class="page-link">${pNo}</a>
	                        </li>
                        </c:forEach>
                        
                        <!-- [다음] 버튼 -->
                        <c:set var="endDisabled" value=""/>
                        <c:if test="${articlePage.endPage >= articlePage.totalPages}">
                     		<c:set var="endDisabled" value="disabled"/>
                     	</c:if>
                        <li class="paginate_button page-item previous ${endDisabled}">
                           <a href="/list?currentPage=${articlePage.endPage + 1}&mode=${param.mode}&keyword=${param.keyword}" class="page-link">다음</a>
                        </li>
                        
                        <!-- [마지막] 버튼 -->
                        <li class="paginate_button page-item previous ${endDisabled}">
                           <a href="/list?currentPage=${articlePage.totalPages}&mode=${param.mode}&keyword=${param.keyword}" class="page-link">마지막</a>
                        </li>

                     </ul>
                  </div>
               </div>
			</td>
		</tr>
	</tfoot>
	</table>

	<jsp:include page="../include/footer.jsp" />
</body>
</html>