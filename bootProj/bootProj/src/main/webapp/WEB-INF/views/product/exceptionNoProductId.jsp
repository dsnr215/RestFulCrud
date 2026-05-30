<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!-- ///header 시작 /// -->
<%@ include file="../include/header.jsp" %>
<!-- ///header 끝 /// -->

<div class="row" style="width:100%;">
	<!-- col-md-12 : width:100%; -->
	<div class="col-md-12">
		<div class="row" align="center">
		
			<!-- /////////////// 오류 처리 내용 시작  ////////////// -->
         <div class="container">
            <h1 class="display-3">해당 상품이 존재하지 않습니다</h1>
         </div>
         <div class="container">
            <!-- result : http://localhost/product.jsp?productId=Z1237 -->
            <p>${result}</p>
            <p><a href="/product/products" class="btn btn-secondary">상품 목록&raquo;</a></p>
         </div>
         <!-- /////////////// 오류 처리 내용 끝  ////////////// -->
         
		</div>
	</div>
</div>


<!-- ///footer 시작 /// -->
<%@ include file="../include/footer.jsp" %>
<!-- ///footer 끝 /// -->














