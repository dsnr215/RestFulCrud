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
	const idObj 	= document.querySelector("input[name='id']");
	const passwdObj = document.querySelector("input[name='passwd']");
	
	//아이디 : 4~12자 이내로 입력
	if(idObj.value.length < 4 || idObj.value.length > 12){
		alert("아이디는 4~12자 이내로 입력 가능합니다");
		idObj.select();
		return; //함수 종료
	}//end if
	
	//비밀번호 : 4자 이상으로 입력
	//else if를 안쓴 이유? 모두 통과해야 하므로
	if(passwdObj.value.length < 4){
		alert("비밀번호는 4자 이상으로 입력해야 합니다.");
		passwdObj.select();	//글 선택
		return; //함수 종료
	}
				
	//통과했다면..
	///ch08/validation03_process를 요청
	loginForm.submit();
}//end checkform
</script>

<!-- ///footer 시작 /// -->
<%@ include file="../include/footer.jsp" %>
<!-- ///footer 끝 /// -->







