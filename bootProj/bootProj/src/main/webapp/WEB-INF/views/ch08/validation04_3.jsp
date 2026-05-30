<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!-- ///header 시작 /// -->
<%@ include file="../include/header.jsp" %>
<!-- ///header 끝 /// -->

<form name="loginForm">
	<p>과목명 : <input type="text" name="title" /></p>
	<!-- 										 핸들러 함수 -->
	<p><input type="button" value="전송" onclick="checkform()" /></p>	
</form>

<script type="text/javascript">
//전역 함수
function checkform(){
	console.log("checkform에 왔다");
	
	//<input type="text" name="title" />
	const titleObj = document.querySelector("input[name='title']");
	
	let regExp = /Java/i; //정규표현식 선언. i:ignore대소문자를 구별하지 않겠다..
	//Java Server Page
	let title  = titleObj.value;//Java Server Page
	//             Java      Java Server Page
	let result = regExp.exec(title);//Java
	
	/*
	자바스크립트의 정규표현식 함수인 exec()는 다음과 같이 동작합니다.
	입력값 안에 "Java"가 있으면: 일치하는 글자들을 배열(Array) 형태로 반환합니다. (예: ["Java"])
	입력값 안에 "Java"가 없으면: (예: "Spring Boot"라고 입력했을 때) 매칭되는 것이 없으므로 null을 반환합니다.
	에러가 난 이유는, 사용자가 "Java"라는 단어가 없는 문장을 입력해서 result가 null이 되었는데, 
	그다음 줄에서 무작정 result[0] (0번째 값을 가져와라!)라고 명령했기 때문입니다. 
	"비어있는데(null) 뭘 가져오라는 거야!" 하고 브라우저가 화를 내는 것이죠.
	*/
	// ★ 안전장치: result가 null이 아닐 때만 로그를 찍도록 방어합니다.
	if(result != null){
		console.log("checkform->result : ", result[0]);//Java
	}else{
		console.log("매칭 실패! 입력 문자열에 Java 형식이 없습니다.")
	}
	
	//이름은 숫자로 시작할 수 없습니다.
	//1개똥이	
}//end checkform
</script>

<!-- ///footer 시작 /// -->
<%@ include file="../include/footer.jsp" %>
<!-- ///footer 끝 /// -->







