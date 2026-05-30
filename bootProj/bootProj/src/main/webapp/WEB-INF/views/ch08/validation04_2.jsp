<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!-- ///header 시작 /// -->
<%@ include file="../include/header.jsp" %>
<!-- ///header 끝 /// -->

<form name="loginForm" action="/ch08/validation03_process" method="post">
	<p>아이디 : <input type="text" name="id" /></p>
	<p>비밀번호 : <input type="password" name="passwd" /></p>
	<!-- 										 핸들러 함수 -->
	<p><input type="button" value="전송" onclick="checkform()" /></p>	
</form>

<script type="text/javascript">
//전역 함수
function checkform(){
	console.log("checkform에 왔다");
	
	const loginForm = document.querySelector("form[name='loginForm']");
	const idObj     = document.querySelector("input[name='id']");
	const passwdObj = document.querySelector("input[name='passwd']");
	
	//1. 아이디는 영문 소문자만 가능
	//01234 <- index
	//admin (lenght:5)
	for(let i=0;i<idObj.value.length;i++){
		let ch = idObj.value.charAt(i); //charAt(2) : m
		
		//아이디는 영문 소문자만 가능
		if((ch<'a'||ch>'z')&&(ch>'A'||ch<'Z')&&(ch>='0'||ch<='9')){
			alert("아이디는 영문 소문자만 입력 가능합니다.");
			idObj.select();
			return; //여기서 멈춤, break는 for문을 멈추는 반면에.. return 함수를 멈춤
		}//end if
	}//end for
	
	//2. 비밀번호는 숫자만 입력 가능. 이거 숫자가 아니니?
	if(passwdObj.value===""||isNaN(passwdObj.value)){//It is Not a Number
		alert("비밀번호는 숫자만 입력 가능합니다.");
		passwdObj.select();
		return;
	}//end if
	
	//통과했다면..
	///ch08/validation03_process를 요청
	loginForm.submit();
}//end checkform
</script>

<!-- ///footer 시작 /// -->
<%@ include file="../include/footer.jsp" %>
<!-- ///footer 끝 /// -->







