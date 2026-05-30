<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<%@ include file="../include/header.jsp"%>

<div class="container">
	<form action="/product/processShippingInfo" class="form-horizontal"
		method="post">
		<input type="text" name="cartId" value="${cartId}" />
		<div class="form-group row">
			<label class="col-sm-2">성명</label>
			<div class="col-sm-3">
				<input type="text" name="name" class="form-control" value="${usersVO.name}" placeholder="성명"/>
			</div>
		</div>
		<div class="form-group row">
			<label class="col-sm-2">배송일</label>
			<div class="col-sm-3">
				<input type="date" name="shippingDate" class="form-control" />(yyyy-mm-dd)
			</div>
		</div>
		<div class="form-group row">
			<label class="col-sm-2">국가명</label>
			<div class="col-sm-3">
				<input type="text" name="country" class="form-control" />
			</div>
		</div>
		<div class="form-group row">
			<label class="col-sm-2">우편번호</label>
			<div class="col-sm-3">
				<input type="text" name="zipCode" class="form-control" />
			</div>
		</div>
		<div class="form-group row">
			<label class="col-sm-2">주소</label>
			<div class="col-sm-3">
				<input type="text" name="addressName" class="form-control" />
			</div>
		</div>
		<div class="form-group row">
			<div class="col-sm-offset-2 col-sm-10">
				<a href="/product/cart?cartId=${cartId}" class="btn btn-secondary" role="button">이전</a> 
				<input type="submit" class="btn btn-primary" value="등록" /> 
				<a href="/product/checkOutCancelled" class="btn btn-secondary" role="button">취소</a>
			</div>
		</div>
	</form>
</div>

<%@ include file="../include/footer.jsp"%>














