<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!-- ///header 시작 /// -->
<%@ include file="../include/header.jsp" %>
<!-- ///header 끝 /// -->

<div class="row" style="width:100%;">
	<!-- col-md-12 : width:100%; -->
	<div class="col-md-12">
		<div class="row" align="center">
			<!-- //////////////// 주문 완료 내용 시작  ///////////////////////////// -->
	         <div class="container">
	            <h2 class="alert alert-danger">주문해주셔서 감사합니다.</h2>
	            <p>주문은 에 배송될 예정입니다.</p>
	            <p>주문번호 : ${map['Shipping_cartId']}</p>
	         </div>
	         
	         <div class="container">
	            <p><a href="/product/products" class="btn btn-secondary">&laquo;상품 목록</a></p>
	         </div>
	         <!-- //////////////// 주문 완료 내용 끝  ///////////////////////////// -->
		</div>
	</div>
</div>


<!-- ///footer 시작 /// -->
<%@ include file="../include/footer.jsp" %>
<!-- ///footer 끝 /// -->
