<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!-- header 시작 -->

<%@ include file="../include/header.jsp"%>

<!-- header 끝 -->

<section class="content" style="width: 100%;">
	<div class="containter-fluid" style="margin: 40px;">
		<!-- model.addAttribute("productVO", productVO); -->
		<p>${productVO}</p>

		<!-- 
      [파일 업로드]
         1. method="post"
         2. enctype="multipart/form-data"
         3. <input type="file" name="uploadFiles" .. />
       -->

		<form name="newProduct" action="/product/processAddProduct"
			class="form-horizontal" method="post" enctype="multipart/form-data">
			<!-- 폼 데이터 -->
			<div class="form-group row">
				<label class="col-sm-2">상품 아이디</label>
				<div class="col-sm-3">
					<input type="text" value="${productVO.productId}" name="productId"
						class="form-control" required placeholder="P1234" readonly />
				</div>
			</div>
			<div class="form-group row">
				<label class="col-sm-2">상품명</label>
				<div class="col-sm-3">
					<input type="text" value="${productVO.pname}" name="pname"
						class="form-control" required placeholder="상품명" readonly />
				</div>
			</div>
			<div class="form-group row">
				<label class="col-sm-2">판매가</label>
				<div class="col-sm-3">
					<input type="number" value="${productVO.unitPrice}"
						name="unitPrice" class="form-control" required placeholder="판매가"
						readonly />
				</div>
			</div>
			<div class="form-group row">
				<label class="col-sm-2">설명</label>
				<div class="col-sm-5">
					<textarea name="description" rows="2" cols="50"
						class="form-control" required placeholder="상품설명" readonly>${productVO.description}</textarea>
				</div>
			</div>
			<div class="form-group row">
				<label class="col-sm-2">제조사</label>
				<div class="col-sm-3">
					<select name="manufacturer" class="form-control" disabled>
						<option value="" disabled>선택해주세요</option>
						<option value="Apple"
							<c:if test="${productVO.manufacturer=='Apple'}">selected</c:if>>Apple</option>
						<option value="LG"
							<c:if test="${productVO.manufacturer=='LG'}">selected</c:if>>LG
						</option>
						<option value="Samsung"
							<c:if test="${productVO.manufacturer=='Samsung'}">selected</c:if>>Samsung
						</option>
					</select>
					<%-- <input name="manufacturer" value="${productVO.manufacturer}" readonly> --%>
				</div>
			</div>
			<div class="form-group row">
				<label class="col-sm-2">카테고리</label>
				<div class="col-sm-3">
					<select name="category" class="form-control" disabled>
						<option value="" disabled>선택해주세요</option>
						<option value="Smart Phone"
							<c:if test="${productVO.category=='Smart Phone'}">selected</c:if>>Smart
							Phone</option>
						<option value="Notebook"
							<c:if test="${productVO.category=='Notebook'}">selected</c:if>>Notebook</option>
						<option value="Tablet"
							<c:if test="${productVO.category=='Tablet'}">selected</c:if>>Tablet</option>
					</select>
					<%-- <input name="category" value="${productVO.category}" readonly> --%>
				</div>
			</div>
			<div class="form-group row">
				<label class="col-sm-2">재고량</label>
				<div class="col-sm-3">
					<input type="number" value="${productVO.unitsInStock}"
						name="unitsInStock" class="form-control" required
						placeholder="재고량" readonly />
				</div>
			</div>
			<div class="form-group row">
				<label class="col-sm-2">상태</label>
				<div class="col-sm-5">
					<input type="radio" id="condition1" name="condition" value="New"
						disabled <c:if test="${productVO.condition=='New'}">checked</c:if> />
					<label for="condition1">신상</label> <input type="radio"
						id="condition2" name="condition" value="Old" disabled
						<c:if test="${productVO.condition=='Old'}">checked</c:if> />
					<label for="condition2">중고</label> <input type="radio"
						id="condition3" name="condition" value="Refurbished" disabled
						<c:if test="${productVO.condition=='Refurbished'}">checked</c:if> />
					<label for="condition3">재생</label> &nbsp;&nbsp;&nbsp;
					<!-- type = "submit(기본) / button / reset -->
					<button type="button" class="btn btn-info" id="addToCart">상품
						주문&raquo;</button>
					<button type="button" class="btn btn-warning" id="cart">장바구니&raquo;</button>
				</div>
			</div>
			<div class="form-group row">
				<label class="col-sm-2">상품이미지</label>
				<div class="col-sm-5">
					<input type="file" name="productImage" class="form-control"
						multiple />
				</div>
			</div>
			<!-- 이미지 미리보기 -->
			<div class="form-group row" id="cardImages"></div>
			<div class="form-group row">
				<div class="col-sm-offset-2 col-sm-10">
					<a href="/product/products" type="submit" class="btn btn-primary">목록</a>
					<a href="/product/edit?productId=${productVO.productId}"
						class="btn btn-warning">수정</a> <input type="button"
						class="btn btn-danger" value="삭제" id="btnDelete" />
				</div>
			</div>
		</form>

	</div>
</section>

<script type="text/javascript">
/*
아파트(HTML) 뼈대도 안 올라갔는데 그 안에 벽지 바르고 가구(JavaScript)를 넣을 수 없겠죠? 
DOMContentLoaded는 '건물 뼈대가 다 완성되었으니, 이제 안전하게 인테리어 공사를 시작해도 좋습니다!'
 하고 알려주는 건축 현장 소장님 같은 역할을 합니다

document : 현재 웹 브라우저에 띄워진 웹 페이지 문서 전체를 의미합니다.
addEventListener : 특정 사건(이벤트)이 일어나는지 귀 기울여 듣고 있다가, 사건이 발생하면 지정된 행동을 하라는 명령어입니다.
"DOMContentLoaded" : (핵심!) HTML 문서의 로딩과 해석이 완료되어 웹 브라우저가 모든 태그를 인식할 수 있게 된 상태(사건)를 말합니다.
function() { ... } : HTML이 다 준비되면 실행할 실제 자바스크립트 동작들을 이 중괄호 { } 안에 작성합니다.
*/
document.addEventListener("DOMContentLoaded", () => {
    const newProduct = document.querySelector("form[name='newProduct']");
    // <input type="button" id="btnDelete" class="btn btn-danger" value="삭제" />
    const btnDelete = document.getElementById("btnDelete");
    const btnAddToCart = document.getElementById("addToCart"); // 상품 주문 버튼
    
    // <input type="text" value="P1249" name="productId" class="form-control" required="" placeholder="P1234" readonly="">
   const productId = document.querySelector("input[name='productId']");
   
   //<button type="button" class="btn btn-warning" id="cart">장바구니&raquo;</button>
   const cartObj = document.getElementById("cart");
    
   if(cartObj !=null){
      cartObj.addEventListener("click" , ()=>{
          /*
         요청URI : /product/cart
         요청파라미터 : 
         요청방식 : get
         */
         location.href = "/product/cart"
      })
   }
   
    // 상품 주문(상품을 장바구니에 넣음)
    // <button type="button" class="btn btn-info" id="addToCart">상품 주문&raquo;</button>
   if(btnAddToCart != null) {
      btnAddToCart.addEventListener("click", () => {
      
      // form action="/product/addCart?productId=P1237"
      // <form name="newProduct" action="/product/processAddProduct"
      /*
      요청 URI : /product/addCart?productId=P1237
      요청 파라미터 : productId=P1237
      요청 방식 : post
      */
      newProduct.action = "/product/addCart";
      newProduct.submit();
      }); // end btnAddToCart
   }// end if
   
    // 버튼 요소가 화면에 존재하는지 체크 (안전장치)
    if (btnDelete != null) {
        btnDelete.addEventListener("click", () => {
            console.log("btnDelete clicked!!");
            
            // form 객체 찾기
            const frm = document.querySelector("form[name='newProduct']");

            // [수정 포인트 1] action 자체에 바로 경로를 대입합니다. (.value 제거)
            frm.action = "/product/processDeleteProduct";

            // [추가 포인트] 삭제 같은 민감한 작업은 무조건 한 번 더 물어보는 것이 실무 국룰입니다!
            if (confirm("정말 이 상품을 삭제하시겠습니까?")) {
                // [수정 포인트 2] 목적지를 바꿨으니 실제로 폼을 서버로 날려줍니다.
                /*
                요청URI : /product/processDeleteProduct
                요청파라미터 : request{productId=P1239,pname=갤럭시39,unitPrice=1200000,...}
                요청방식 : post
                */
                frm.submit(); 
            } // end if
        });
    } // end if
});
</script>

<!-- footer 시작 -->
<%@ include file="../include/footer.jsp"%>
<!-- footer 끝 -->