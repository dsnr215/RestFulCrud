<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!-- ///header 시작 /// -->
<%@ include file="../include/header.jsp" %>
<!-- ///header 끝 /// -->

<div class="row" style="width:100%;">
	<!-- col-md-12 : width:100%; -->
	<div class="col-md-12">
		<div class="row" align="center">
			<!-- 12 : 100%  ,  4 : 33.3% -->
			<c:forEach var="productVO" items="${productVOList}" varStatus="stat">
				<div class="col-md-4">
					<img src="/images/${productVO.productId}.jpg" style="width:300px;" />
					<h3>${productVO.pname}</h3>
					<p>${productVO.description}</p>
					<p>${productVO.unitPrice} 원</p>
					<p>
						<a href="/product/product?productId=${productVO.productId}"
							class="btn btn-secondary">상세 정보</a>
					</p>
				</div>		
			</c:forEach>	
		</div>
		<!-- 등록 버튼 -->
		<div class="row" align="left">
			<div class="col-sm-offset-2 col-sm-10">
				<a href="/product/addProduct" class="btn btn-primary">상품등록</a>
			</div>
		</div>
	</div>
</div>


<!-- ///footer 시작 /// -->
<%@ include file="../include/footer.jsp" %>
<!-- ///footer 끝 /// -->














