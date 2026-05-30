<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!-- ///header 시작 /// -->
<%@ include file="../include/header.jsp" %>
<!-- ///header 끝 /// -->

<section class="content" style="width:100%;">
	<div class="container-fluid">
		<div>
			<!-- model.addAttribute("productVO",productVO); -->
			<p>${productVO}</p>
			<!-- 폼 필드. 폼페이지 post : 파라미터들을 가려서 서버로 전송
			요청URI : /product/processEditProduct
			요청파라미터 : request{productId=P1239,pname=갤럭시39,unitPrice=1200000,...}
			요청방식 : post
			
			model.addAttribute("productVO",productVO);
			
			ProductVO(productId=P1247, pname=개똥이, unitPrice=12000, description=개똥이 여행, manufacturer=LG
			, category=Smart Phone, unitsInStock=1000, condition=New, filename=null, quantity=0)
			
			[요청방식]
			get         - select - R
			post        - insert - C
			put / patch - update - U
			delete      - delete - D
			 -->
			<form name="newProduct" action="/product/processEditProduct" class="form-horizontal" 
			method="post">
				<!-- 폼 데이터
				required : 필수입력
				 -->
				<div class="form-group row">
					<label class="col-sm-2">상품 아이디</label>
					<div class="col-sm-3">
						<input type="text" name="productId" class="form-control" required
						placeholder="P1234" value="${productVO.productId}" readonly />
					</div>
				</div>
				<div class="form-group row">
					<label class="col-sm-2">상품명</label>
					<div class="col-sm-3">
						<input type="text" name="pname" class="form-control" required
						placeholder="상품명" value="${productVO.pname}" />
					</div>
				</div>
				<div class="form-group row">
					<label class="col-sm-2">판매가</label>
					<div class="col-sm-3">
						<input type="number" name="unitPrice" class="form-control" required
						placeholder="판매가" value="${productVO.unitPrice}" />
					</div>
				</div>
				<div class="form-group row">
					<label class="col-sm-2">설명</label>
					<div class="col-sm-5">
						<textarea name="description" rows="2" cols="50" class="form-control"
						required placeholder="상품설명">${productVO.description}</textarea>
					</div>
				</div>
				<div class="form-group row">
					<label class="col-sm-2">제조사</label>
					<div class="col-sm-3">
						<select name="manufacturer" class="form-control">
							<option value="" disabled>선택해주세요</option>
							<option value="Apple"
								<c:if test="${productVO.manufacturer=='Apple'}">selected</c:if>
							>Apple</option>
							<option value="LG"
								<c:if test="${productVO.manufacturer=='LG'}">selected</c:if>
							>LG</option>
							<option value="Samsung"
								<c:if test="${productVO.manufacturer=='Samsung'}">selected</c:if>
							>Samsung</option>
						</select>
					</div>
				</div>
				<div class="form-group row">
					<label class="col-sm-2">카테고리</label>
					<div class="col-sm-3">
						<select name="category" class="form-control">
							<option value="" disabled>선택해주세요</option>
							<option value="Smart Phone"
								<c:if test="${productVO.category=='Smart Phone'}">selected</c:if>
							>Smart Phone</option>
							<option value="Notebook"
								<c:if test="${productVO.category=='Notebook'}">selected</c:if>
							>Notebook</option>
							<option value="Tablet"
								<c:if test="${productVO.category=='Tablet'}">selected</c:if>
							>Tablet</option>
						</select>
					</div>
				</div>
				<div class="form-group row">
					<label class="col-sm-2">재고량</label>
					<div class="col-sm-3">
						<input type="number" name="unitsInStock" class="form-control"
						required placeholder="재고량" value="${productVO.unitsInStock}" />
					</div>
				</div>
				<div class="form-group row">
					<label class="col-sm-2">상태</label>
					<div class="col-sm-5">
						<input type="radio" id="condition1" name="condition" value="New" 
							<c:if test="${productVO.condition=='New'}">checked</c:if>
						 />
													<label for="condition1">신상</label>
						<input type="radio" id="condition2" name="condition" value="Old"
							<c:if test="${productVO.condition=='Old'}">checked</c:if>
						  />
													<label for="condition2">중고</label>
						<input type="radio" id="condition3" name="condition" value="Refurbished" 
							<c:if test="${productVO.condition=='Refurbished'}">checked</c:if>
						  />
													<label for="condition3">재생</label>
					</div>
				</div>
				<div class="form-group row">
					<label class="col-sm-2">상품이미지</label>
					<div class="col-sm-5">
						<input type="file" name="productImage" class="form-control" />
					</div>
				</div>
				<!-- 이미지 미리보기 -->
				<div class="form-group row" id="cardImages">
				</div>
				<div class="form-group row">
					<div class="col-sm-offset-2 col-sm-10">
						<input type="submit" class="btn btn-primary" value="확인"
							id="CheckEditProduct" />
						<!-- 취소 : 상세로 되돌아가자 -->
						<a href="/product/product?productId=${productVO.productId}" class="btn btn-warning">취소</a>
					</div>
				</div>
			</form>
		</div>
	</div>
</section>

<!-- ///footer 시작 /// -->
<%@ include file="../include/footer.jsp" %>
<!-- ///footer 끝 /// -->
