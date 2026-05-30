<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!-- ///header 시작 /// -->
<%@ include file="../include/header.jsp"%>

<div class="row" style="width: 100%;">
	<div class="col-md-12">
		<div class="row" align="center">
			<!-- ------------장바구니 상세 내용 시작 ------------------- 
			model.addAttribute("cartId", cartId);
			model.addAttribute("cartList", cartList); 
			-->
			<div class="container">
				<div class="row">
					<table width="100%">
						<tr>
							<td align="left"><a href="/product/deleteCart?cartId=${cartId}"
								class="btn btn-danger">삭제하기</a></td>
							<td align="right"><a href="/product/shippingInfo?cartId=${cartId}"
								class="btn btn-success">주문하기</a></td>
						</tr>
					</table>
				</div>
				<!-- 장바구니 출력 시작 -->
				<!-- padding-top : 영역의 위쪽 여백 50px -->
				<div style="padding-top: 50px;">
					<table class="table table-hover">
						<tr>
							<th>상품</th>
							<th>가격</th>
							<th>수량</th>
							<th>금액</th>
							<th>비고</th>
						</tr>

						<!-- 금액 누적 변수 -->
						<c:set var="sum" value="0"/>
						<c:if test="${cartList == null}">
							<!-- 장바구니가 비었다면.. -->
							<tr style="text-align: center;">
								<td colspan="5" style="text-align: center;">장바구니에 상품이 없습니다.
								</th>
							</tr>
						</c:if>

						
						<c:forEach var="productVO" items="${cartList}" varStatus="stat">
							<!-- 상품 리스트 하나씩 꺼냄
								 금액 = 가격 * 수량
								 금액이 누적됨 -->
							<c:set var="total" value="${productVO.unitPrice * productVO.quantity}"/>
							<c:set var="sum" value="${sum + total}"/>
							<tr>
								<td>${productVO.productId} - ${productVO.pname}</td>
								<td>${productVO.unitPrice}</td>
								<td>${productVO.quantity}</td>
								<td>${total}</td>
								<td>
									<!-- 장바구니 특정 목록 삭제 -->
									<a href="/product/removeCart?productId=${productVO.productId}" class="badge badge-danger">삭제</a>
								</td>
							</tr>
						</c:forEach>
						<tr>
							<th></th>
							<th></th>
							<th>총액</th>
							<th>${sum}</th>
							<th></th>
						</tr>
					</table>
					<a href="products.jsp" class="btn btn-secondary">&laquo;쇼핑 계속하기</a>
				</div>
				<!-- 장바구니 출력 끝 -->
			</div>
			<!-- ------------장바구니 상세 내용 끝 ------------------- -->
		</div>
	</div>
</div>


<!-- ///footer 시작 /// -->
<%@ include file="../include/footer.jsp"%>
<!-- ///footer 끝 /// -->














