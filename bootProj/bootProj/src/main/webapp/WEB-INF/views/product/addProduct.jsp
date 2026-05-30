<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!-- ///header 시작 /// -->
<%@ include file="../include/header.jsp" %>
<!-- ///header 끝 /// -->

<section class="content" style="width:100%;">
	<div class="container-fluid">
		<div>
			<!-- 폼 필드. 폼페이지 post : 파라미터들을 가려서 서버로 전송
			[JSP 내장객체 - Scope(영역)]
			pageContext - page(동일 jsp)
			request		- request(동일 요청)
			session		- session(동일 웹브라우저)
			application - application(웹브라우저)
			out
			exception
			response
			
			요청URI : /product/processAddProduct
			요청파라미터 : request{productId=P1239,pname=갤럭시39,unitPrice=1200000,...
							   ,productImage=파일객체}
			요청방식 : post
			 -->
			<form name="newProduct" action="/product/processAddProduct" class="form-horizontal" 
			method="post" enctype="multipart/form-data">
				<!-- 폼 데이터
				required : 필수입력
				 -->
				<div class="form-group row">
					<label class="col-sm-2">상품 아이디</label>
					<div class="col-sm-3">
						<input type="text" name="productId" class="form-control" required
						placeholder="P1234" />
					</div>
				</div>
				<div class="form-group row">
					<label class="col-sm-2">상품명</label>
					<div class="col-sm-3">
						<input type="text" name="pname" class="form-control" required
						placeholder="상품명" />
					</div>
				</div>
				<div class="form-group row">
					<label class="col-sm-2">판매가</label>
					<div class="col-sm-3">
						<input type="number" name="unitPrice" class="form-control" required
						placeholder="판매가" />
					</div>
				</div>
				<div class="form-group row">
					<label class="col-sm-2">설명</label>
					<div class="col-sm-5">
						<textarea name="description" rows="2" cols="50" class="form-control"
						required placeholder="상품설명"></textarea>
					</div>
				</div>
				<div class="form-group row">
					<label class="col-sm-2">제조사</label>
					<div class="col-sm-3">
						<select name="manufacturer" class="form-control">
							<option value="" disabled>선택해주세요</option>
							<option value="Apple">Apple</option>
							<option value="LG">LG</option>
							<option value="Samsung" selected>Samsung</option>
						</select>
					</div>
				</div>
				<div class="form-group row">
					<label class="col-sm-2">카테고리</label>
					<div class="col-sm-3">
						<select name="category" class="form-control">
							<option value="" disabled>선택해주세요</option>
							<option value="Smart Phone">Smart Phone</option>
							<option value="Notebook" selected>Notebook</option>
							<option value="Tablet">Tablet</option>
						</select>
					</div>
				</div>
				<div class="form-group row">
					<label class="col-sm-2">재고량</label>
					<div class="col-sm-3">
						<!--
						사용자가 잘못 누르고 에러창을 보는 것보다, 아예 한글이나 영문이 입력조차 안 되게 지워버리는 것이 
						사용자 경험(UX) 측면에서 가장 좋습니다. (이 경우 HTML은 type="text"로 바꾸는 것이 더 안전합니다.)
						
						설명: 사용자가 키보드를 누를 때마다(oninput), 숫자(0-9)가 아닌 것(^)은 모두 빈 문자열('')로 교체(지워버림)합니다. 
						이렇게 하면 "ㅁ"을 누르는 순간 화면에서 바로 사라집니다!
						-->
						<input type="text" name="unitsInStock" class="form-control"
						required placeholder="재고량" oninput="this.value=this.value.replace(/[^0-9]/g,'');" />
					</div>
				</div>
				<div class="form-group row">
					<label class="col-sm-2">상태</label>
					<div class="col-sm-5">
						<input type="radio" id="condition1" name="condition" value="New" />
													<label for="condition1">신상</label>
						<input type="radio" id="condition2" name="condition" value="Old" />
													<label for="condition2">중고</label>
						<input type="radio" id="condition3" name="condition" value="Refurbished" />
													<label for="condition3">재생</label>
					</div>
				</div>
				<div class="form-group row">
					<label class="col-sm-2">상품이미지</label>
					<div class="col-sm-5">
						<!--
						multiple : 다중 파일 업로드
						-->
						<input type="file" name="productImage" id="uploadFiles" class="form-control" multiple />
					</div>
				</div>
				<!-- 이미지 미리보기 -->
				<div class="form-group row" id="cardImages">
				</div>
				<div class="form-group row">
					<div class="col-sm-offset-2 col-sm-10">
						<!-- <input type="submit" class="btn btn-primary" value="등록"
							id="CheckAddProduct" />-->
						<input type="button" id="checkAddProduct" class="btn btn-primary" value="등록" />
					</div>
				</div>
			</form>
		</div>
	</div>
</section>

<script type="text/javascript">
//전역 함수
//e : change 이벤트 객체
function handleImgFileSelect(e){
	// 3. 파일 목록 가져오기
	//e.target : <input type="file" class="custom-file-input" id="uploadFiles" multiple />
	const files = e.target.files;
	// 4. 배열로 변환 (Array.from은 최신 자바스크립트 문법입니다)
	const fileArr = Array.from(files);
	//이미지 미리보기 div 초기화
	//<div class="form-group row" id="cardImages"></div>
	const divImg = document.getElementById("cardImages");
	if(divImg){
		divImg.innerHTML = "";
	}

		// 5. 반복문 실행
		// f : 각각의 파일 오브젝트
		//fileArr{파일객체1,파일객체2,파일객체3..}
		//f :     파일객체1
		fileArr.forEach((f)=>{
			// MIME 타입 확인 (동일)
			//[임시로 가림-PDF뷰어 연습을 위함]			
			//이미지의 MIME타입 : image/jpeg
			if(!f.type.match("image.*")){//이미지만 미리보기 되야함
				alert("이미지 확장자만 가능합니다");
				return;//함수 종료			
			}//end if
			
			//이미지 파일 리더(읽는애) 준비
			const reader = new FileReader();
			//e : 파일을 읽은 이벤트
			//e.target : 다 읽은 이미지 파일 오브젝트
			//` : 템플릿 리터럴!
			let str = "";
			reader.onload = function(e){//이미지를 모두 읽었다면(onload) 함수 실행
				// 6. 템플릿 리터럴 -> 자바스크립트 변수 사용 시 -> 역슬러시달러{J/S변수}
				str = `
					<div class="product-image-thumb divFileSave" style="cursor:pointer;" data-file-sn="1" data-file-group-no="">
						<img src="\${e.target.result}" alt="이미지 미리보기" title="이미지 미리보기" style="width:100%" />
					</div>
				`;
				// 7. HTML 추가하기
				// insertAdjacentHTML('beforeend', html문자열)은 
				// jQuery의 append()와 똑같이 '자식 요소들의 맨 뒤'에 추가해줍니다.
				/*
					<div id="imagePreview">
						<div...
						<div...
						<div... *
					</div>
				*/
				if(divImg){//미리보기 영역이 있을 때 실행
					divImg.insertAdjacentHTML("beforeend", str);
				}//end if
			}//end onload

			reader.readAsDataURL(f);
		});//end forEach

	}//end handleImgFileSelect



/*
DOM : Document Object Model	

HTML 파일은 그냥 '설계도(텍스트)'일 뿐입니다. 자바스크립트는 텍스트 쪼가리를 직접 건드릴 수 없어요.
그래서 웹 브라우저가 이 설계도를 읽고 자기 메모리 공간에 '레고 블록으로 만든 집(DOM)'을 조립해 줍니다.

자바스크립트는 바로 이 레고 집(DOM)에 접근해서 블록(객체)을 빼거나, 색깔을 바꾸거나, 새 블록을 끼워 넣는 작업을 하는 것입니다!
 아까 우리가 document.getElementById로 버튼을 찾은 것도, 이 레고 집에서 특정 번호표가 붙은 블록을 찾아오라는 뜻이었죠
*/
document.addEventListener("DOMContentLoaded",()=>{
	//<input type="file" name="productImage" id="uploadFiles" class="form-control" multiple />
	const uploadFiles = document.getElementById("uploadFiles");
	//<input type="button" id="checkAddProduct" class="btn btn-primary" value="등록" />
	const checkAddProduct = document.querySelector("#checkAddProduct");

	//<form name="newProduct" ...
	const newProduct = document.querySelector("form[name='newProduct']");

	let productId = document.querySelector("input[name='productId']");
	let pname = document.querySelector("input[name='pname']");
	let unitPrice = document.querySelector("input[name='unitPrice']");
	let unitsInStock = document.querySelector("input[name='unitsInStock']");

	//오브젝트가 있을때만 실행
	if(uploadFiles){
		//									   핸들러 함수
		uploadFiles.addEventListener("change", handleImgFileSelect);
	}//end if

	if(checkAddProduct){
		//전송 버튼 클릭 시 블록 실행
		checkAddProduct.addEventListener("click",()=>{
			console.log("checkAddProduct에 왔다");

			//상품 아이디 체크. 
			//1) 첫글자는 P.  2) 숫자를 조합하여 5~12자까지 입력 가능
			//i) P1234 => if(!true) => if(false) => if문을 건너뜀
			//ii) S1234 => if(!false) => if(true) => if문을 수행
			let regExpProductId = /^P[0-9]{4,11}$/;

			if(!regExpProductId.test(productId.value)){
				alert("[상품 코드]\nP와 숫자를 조합하여 5~12자까지 입력하세요\n첫 글자는 P로 시작하세요");
				productId.select();
				productId.focus();
				return;//함수 종료
			}//end if

			//상품명 체크
			//4~12자까지 입력 가능
			//ex)name.value : 삼성갤러시S22
			let regExpPname = /^[0-9a-zA-Z가-힣]{4,12}$/;

			//if(pname.value.length < 4 || pname.value.length > 12){
			if(!regExpPname.test(pname.value)){
				alert("[상품명]\n최소 4자에서 최대 12자까지 입력하세요.");
				pname.select();
				pname.focus();
				return;//함수 종료
			}//end if

			//상품 가격 체크
			//숫자만 입력 가능
			//ex) unitPrice.value : 1200000
			//+ : 1이상 반복
			let regExpUnitPrice = /^[0-9]+$/;

			//isNaN : It is Not a Number(그것은 숫자가 아니다)
			//if(unitPrice.value.length == 0 || isNaN(unitPrice.value)){
			if(!regExpUnitPrice.test(unitPrice.value)){
				alert("[가격]\n숫자만 입력하세요");
				unitPrice.select();
				unitPrice.focus();
				return false; //함수 종료
			}//end if

			//ex) unitPrice.value : -1200000 막아보자
			if(unitPrice.value < 0){
				alert("[가격]\n음수는 입력할 수 없습니다.");
				unitPrice.select();
				unitPrice.focus();
				return false; //함수 종료
			}//end if

			//소수점 2자리까지만 허용
			//ex) unitPrice.value : 1200000.1234982174092837 => 1200000.35
			//?:이 뭔지 고민해보자 => spring VO에서 어노테이션으로 자동 처리
			//i) 1200000.35 => if(!true) => if(false) => 함수를 통과
			//ii) 1200000.357 => if(!false) => if(true) => 함수를 멈춤
			let regExpUnitPriceDecimalPoint = /^\d+(?:[.]?[\d]?[\d])?$/;
			if(!regExpUnitPriceDecimalPoint.test(unitPrice.value)){
				alert("[가격]\n소수점 둘째 자리까지만 입력하세요");
				unitPrice.select();
				unitPrice.focus();
				return false; //함수 종료
			}//end if

			//재고 수 체크
			//숫자만 입력 가능
			//isNaN : 이거숫자니? 
			let regExpUnitsInStock = /^[0-9]+$/;

			//if(isNaN(unitsInStock.value)){
			//if(isNaN(unitsInStock.value) || !regExpUnitsInStock.test(unitsInStock.value)){
			// 사용자가 숫자 입력칸에 문자를 쳐서 브라우저가 혼란스러워하는 상태인지(badInput) 확인
			if(unitsInStock.validity.badInput || unitsInStock.value === "") {
				alert("[재고 수]\n숫자만 입력하세요");
				unitsInStock.select();// (badInput 상태에서는 select()가 먹히지 않으므로 focus만 줍니다)
				unitsInStock.focus();
				return;
			}//end if

			//폼 전송
			newProduct.submit();
		});//end checkAddProduct 콜백함수
	}//end if
});
</script>

<!-- ///footer 시작 /// -->
<%@ include file="../include/footer.jsp" %>
<!-- ///footer 끝 /// -->
