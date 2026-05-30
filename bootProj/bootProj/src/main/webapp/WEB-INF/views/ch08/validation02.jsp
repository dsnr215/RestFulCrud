<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!-- ///header 시작 /// -->
<%@ include file="../include/header.jsp" %>
<!-- ///header 끝 /// -->

<!-- 
정규 표현식의 용어들정규 표현식에서 사용되는 기호를 Meta문자라고  표현함
Meta 문자들 중에서 좀 더 특수하게 사용되는 문자들이 존재함. '[]' 는 내부에 지정된 문자열의 범위 중에서 한 문자만을 선택하다는 특수한 의미를 가짐
정규표현식을 사용할 때 Flag 라는 것이 존재하는데 Flag를 사용하지 않으면 문자열에 대해서 검색을 한번만 처리하고 종료함

개별 숫자 - /[0-9]/g
전체에서  0~9사이에 아무 숫자 '하나'  찾음 

개발 문자 - /[to]/g
전체에서 t  혹은 o  를 모두 찾음

단어 - /filter/g
전체에서  f 따로 i 따로 찾는게 아니라 'filter' 라는 단어에 매칭되는것을 찾음 

단어 제외 - /\b(?:(?!to)\w)+\b/g
전체에서 'to' 라는 단어를 빼고 다른 단어 매칭.  확인결과 "Tutorial" 도 제외됨. 

단어 제외 - \b(?!\bto\b)\w+\b
전체에서 'to' 라는 단어를 빼고 다른 단어 매칭.  확인결과 "Tutorial" 는 제외 안됨.  이게 더 정확하다고 볼수있을듯.  
 -->
<!-- body와 body 사이를 document라고 함 -->

<form name="loginForm" action="/ch08/validation02_process" method="post">
	<p>아이디 : <input type="text" name="id" /></p>
	<p>비밀번호 : <input type="password" name="passwd" /></p>
	<!-- 										 핸들러 함수 -->
	<p><input type="button" value="전송" onclick="checkform()" /></p>
</form>

<script type="text/javascript">
//전역 함수
function checkform(){
	console.log("checkform에 왔다");
	
	let form = document.querySelector("form[name='loginForm']");
	const idObj = document.querySelector("input[name='id']");
	const passwdObj = document.querySelector("input[name='passwd']");
	
	if(idObj.value == ""){
		alert("아이디를 입력해주세요");
		idObj.focus();//해당 입력 항목에 커서가 위치함
		return;	//여기서 멈춤
	}else if(passwdObj.value == ""){
		alert("비밀번호를 입력해주세요");
		passwdObj.focus();//해당 입력 항목에 커서가 위치함
		return;
	}
	
	//유효성 검증을 통과 했다면 form 전송
	form.submit();
}//end checkform
</script>

<!-- ///footer 시작 /// -->
<%@ include file="../include/footer.jsp" %>
<!-- ///footer 끝 /// -->







