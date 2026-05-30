<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!-- ///header 시작 /// -->
<%@ include file="../include/header.jsp" %>
<!-- ///header 끝 /// -->

<form name="loginForm">
	<p>이름 : <input type="text" name="name" /></p>
	<!-- 										 핸들러 함수 -->
	<p><input type="button" value="전송" onclick="checkform()" /></p>	
</form>

<script type="text/javascript">
//전역 함수
function checkform(){
	console.log("checkform에 왔다");
	
	//<input type="text" name="name" />
	const nameObj = document.querySelector("input[name='name']");
	
	//				index  0 12 34 56    01 23 456
	//이름은 문자로 시작해야 함. 요한바오로1세(o) 1세요한바오로(x)
	//				count  1 23 45 67    12 34 567
	const str = nameObj.value.substr(0,1); //1
	//그거숫자가아닌게 아니니?=>그거숫자니? "1admin".substr(0,1) => 1
	if(!isNaN(str)){//It is Not a Number;
		//숫자라면..
		alert("이름은 숫자로 시작할 수 없습니다.");
		return; //함수 종료
	}			
	
		
}//end checkform
</script>

<!-- ///footer 시작 /// -->
<%@ include file="../include/footer.jsp" %>
<!-- ///footer 끝 /// -->







