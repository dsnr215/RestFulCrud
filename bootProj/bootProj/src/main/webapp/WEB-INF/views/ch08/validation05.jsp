<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!-- ///header 시작 /// -->
<%@ include file="../include/header.jsp" %>
<!-- ///header 끝 /// -->


<div class="col-md-12">
  <!-- general form elements -->
  <div class="card card-primary">
    <div class="card-header">
      <h3 class="card-title">회원 가입</h3>
    </div>
    <!-- /.card-header -->
    <!-- 
    요청URI : /ch08/validation05_process
    요청파라미터 : request{id=a001,passwd=1234,name=개똥이,phone=010-123-1234,email=test@test.com}
    요청방식 : post
    -->
    <!-- form start 
    public String validation05_process(
			애너테이션ModelAttribute MemVO memVO, 
			애너테이션RequestParam Map<String,Object> map) {
    -->    
    <form:form modelAttribute="memVO" action="/ch08/validation05_process" name="frm" id="frm" method="post">
      <div class="card-body">
        <div class="form-group">
          <label for="id">아이디</label>
          <!-- <input type="text" class="form-control" id="id" name="id" placeholder="아이디" />-->
          <!-- memVO : MemVO타입의 id프로퍼티 -->
          <form:input path="id" class="form-control" />
          <code style="color:red;">
          	 <form:errors path="id" />
          </code>
        </div>
        <div class="form-group">
          <label for="passwd">비밀번호</label>
          <!-- <input type="password" class="form-control" id="passwd" name="passwd" placeholder="비밀번호" />-->
          <!-- memVO : MemVO타입의 passwd프로퍼티 -->
          <form:password path="passwd" class="form-control" />
          <code style="color:red;">
	          <form:errors   path="passwd" />
          </code>
        </div>
        <div class="form-group">
          <label for="name">이름</label>
          <!-- <input type="text" class="form-control" id="name" name="name" placeholder="이름" />-->
          <!-- memVO : MemVO타입의 name프로퍼티 -->
          <form:input path="name" class="form-control" />
          <code style="color:red;">
          	<form:errors path="name" />
          </code>
        </div>
		<div class="form-group">
			<label for="phone1">연락처</label>
			<div class="row">
				<!-- 		 hidden -->
				<input type="text" name="phone" value="" />
				<div class="col-3">
					<select name="phone1" id="phone1" class="form-control">
						<option value="010">010</option>			
						<option value="011">011</option>			
						<option value="016">016</option>			
						<option value="017">017</option>			
						<option value="019">019</option>			
					</select>
				</div> -
				<div class="col-3"> 
					<input type="text" class="form-control" maxlength="4" size="4" name="phone2" />
					 -
				</div>
				<div class="col-3">
					<input type="text" class="form-control" maxlength="4" size="4" name="phone3" />
				</div>
			</div>
		</div>
		<div class="form-group">
          <label for="id">이메일</label>
          <!-- <input type="text" class="form-control" id="email" name="email" placeholder="email" /> -->
          <form:input  path="email" class="form-control" />
          <code style="color:red;">
	          <form:errors path="email" />
          </code>
        </div>
      </div>
      <!-- /.card-body -->
      <div class="card-footer">
      	
      	<!-- 프론트엔드에서 validation -->											     <!--  핸들러 함수  -->
        <!-- <button type="button" class="btn btn-primary" onclick="checkMember()">가입하기</button>-->
        <!-- 백엔드에서 validation -->
        <button type="submit" class="btn btn-primary">가입하기</button>
      </div>
    </form:form>
  </div>
  <!-- /.card -->
</div>

<script type="text/javascript">
//핸들러 함수, 전역함수
function checkMember(){
  //아이디는 문자로 시작
	let regExpId = /^[a-z|A-Z|ㄱ-ㅎ|ㅏ-ㅣ|가-힣]/;	

  //이름은 한글만 입력. 웃음으로 시작하여 돈으로 끝나자
  let regExpName = /^[가-힣]+$/; //1이상 반복
  
  //비밀번호는 숫자만 입력
  let regExpPasswd = /^[0-9]+$/; //1이상 반복
  
  //연락처 형식 준수(010-111-2222, 010-1111-2222)
  //{3} : 딱 3회, {3,4} : 3이상 4이하
  /*
  시작을 숫자 3개로하며 중간에 하이픈이 - 하나 존재. 숫자가 3~4개 존재하며 하이픈 하나 존재. 숫자 4개로 끝남 
  참고) 휴대폰 번호 유효성 검사
  /^01([0|1|6|7|8|9]?)-?([0-9]{3,4})-?([0-9]{4})$/
  시작을 숫자 01로 시작하며 그 후에 0,1,6,7,8,9 중에 하나가 나올수도 있으며 하이픈이 - 하나 존재할수도 있으며 숫자 3~4개 이어지고 
  또 하이픈 - 하나 존재할수도 있으며 숫자 4개가 이어짐 
  */
 let regExpPhone = /^\d{3}-\d{3,4}-\d{4}$/;
  
  //이메일 형식 준수(02test-_.02test@naver-_..com(kr))
  //i : ignore(대소문자 구분 안함)
  /*
  시작을 0~9 사이 숫자 or a-z A-Z 알바펫 아무거나로 시작하고 중간에 -_. 같은 문자가 있을수도 있고 없을수도 있으며 
  그 후에 0~9 사이 숫자 or a-z A-Z 알바펫중 하나의 문자가 없거나 연달아 나올수 있으며  @ 가 반드시 존재하고
  0-9a-zA-Z 여기서 하나가 있고 중간에 -_. 같은 문자가 있을수도 있고 없을수도 있으며 그 후에 0~9 사이 숫자 or a-z A-Z 알바펫중 하나의 
  문자가 없거나 연달아 나올수 있으며 반드시  .이 존재하고 [a-zA-Z] 의 문자가 2개나 3개가 존재. 이 모든것은 대소문자 구분안함 
  */
 var regExpEmail 
		= /^[0-9a-zA-Z]([-_\.]?[0-9a-zA-Z])*@[0-9a-zA-Z]([-_\.]?[0-9a-zA-Z])*\.[a-zA-Z]{2,3}$/i; //i : 대소문자 구별 안함

  //<input type="text" name="id" />
  const id = document.querySelector("input[name='id']").value;
  //<input type="password" name="passwd" />
  const passwd = document.querySelector("input[name='passwd']").value;
  //<input type="text" name="name" />
  const name = document.querySelector("input[name='name']").value;
  //<select name="phone1">
  //<input type="text" maxlength="4" size="4" name="phone2" />
  //<input type="text" maxlength="4" size="4" name="phone3" />
  const phone = document.querySelector("select[name='phone1']").value + "-"
              + document.querySelector("input[name='phone2']").value + "-"
              + document.querySelector("input[name='phone3']").value;

  //<input type="text" name="email" />
  const email = document.querySelector("input[name='email']").value;

  //데이터 확인(JSON-JavaScript Object Notation)
  /*
    데이터를 저장하거나 네트워크를 통해 교환하기 위해 만들어진 가벼운 텍스트 기반의 데이터 형식입니다.

    * 절대 잊지 말아야 할 작성 규칙
    1. Key-Value (키-값) 구조: 데이터는 항상 "이름": "값"의 쌍으로 존재합니다.
    2. 반드시 큰따옴표(""): Key 이름과 문자열(String) 값은 반드시 큰따옴표로 감싸야 합니다.
       (작은따옴표 ''를 쓰면 에러가 납니다!)
    3. 객체는 중괄호 { }: 데이터 객체는 중괄호로 묶습니다.
    4. 배열은 대괄호 [ ]: 여러 개의 데이터를 순서대로 나열할 때는 대괄호를 사용합니다.
    5. 데이터 구분은 쉼표(,): 각 데이터(쌍) 사이는 쉼표로 구분합니다. 단, 마지막 데이터 뒤에는 쉼표를 넣지 않습니다.
  */
  let data = {
    "id":id,
    "name":name,
    "passwd":passwd,
    "phone":phone,
    "email":email
  };

  console.log("checkMember->data : ", data);

  //validation 처리
  if(!regExpId.test(id)){
    alert("아이디는 문자로 시작해주세요");
    document.querySelector("input[name='id']").select();
    return;//함수 종료
  }

  if(!regExpName.test(name)){
    alert("이름은 한글만 입력해주세요");
    document.querySelector("input[name='name']").select();
    return;//함수 종료
  }

  //비밀번호는 숫자만 입력
  if(!regExpPasswd.test(passwd)){
    alert("비밀번호는 숫자만 입력해주세요");
    document.querySelector("input[name='passwd']").select();
    return;//함수 종료
  }

  //연락처 형식 준수
  if(!regExpPhone.test(phone)){
    alert("연락처 형식 준수해주세요");
    document.querySelector("select[name='phone1']").focus();
    return;//함수 종료
  }

  //이메일 형식 준수
  if(!regExpEmail.test(email)){
    alert("이메일 형식 준수해주세요");
    document.querySelector("input[name='email']").select();
    return;//함수 종료
  }

  //<input type="text" name="phone" value="" />
  const phoneObj = document.querySelector("input[name='phone']");
  //오브젝트의 value속성의 값으로 phone 변수의 값을 할당
  phoneObj.value 	  = phone;
  
  //유효성 검사 통화 시 실행
  console.log("유효성 검사 통과!");
  
  //<form action="/ch08/validation05_process" name="frm" id="frm" method="post">
  const frmObj = document.getElementById("frm");
  frmObj.submit();
}//end checkMember

</script>

<!-- ///footer 시작 /// -->
<%@ include file="../include/footer.jsp" %>
<!-- ///footer 끝 /// -->