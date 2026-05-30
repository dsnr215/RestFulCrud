<%@page import="java.util.Date"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!-- 
자바 엔터프라이즈(Java EE)의 소유권이 오라클(Oracle)에서 이클립스 재단(Eclipse Foundation)으로 넘어가면서, 
저작권 문제로 더 이상 javax나 java.sun.com이라는 이름을 쓸 수 없게 됨. 그래서 스프링 부트 3 (톰캣 10)부터는 모든 패키지 이름이 
jakarta로 바뀌었고, JSTL 주소도 길고 복잡했던 옛날 인터넷 주소 방식에서 jakarta.tags.core처럼 아주 깔끔하고 직관적인 형태로 진화함
 -->
<!DOCTYPE html>
<html>
<head>
<title>306호의 spring</title>
</head>
<body>
	<p>loginUser : ${loginUser}</p>
	<!-- 
	문제 1. 변수 선언 및 출력 (c:set, c:out)
	"userName"이라는 변수에 "홍길동"이라는 값을 저장하고, c:out 태그를 사용하여 화면에 안전하게 출력하는 코드를 작성하세요.
	-->
	<c:set var="userName" value="홍길동" />
	<c:out value="${userName}" />
	<!-- 
	문제 2. 단일 조건문 (c:if)
	age라는 변수의 값이 20 이상일 경우, 화면에 <h3>성인 인증 완료</h3>라고 출력하는 코드를 작성하세요.
	-->
	<c:set var="age" value="21" />
	<c:if test="${age >= 20}">
		<h3>성인 인증 완료</h3>
	</c:if>
	<!--
	문제 3. 다중 조건문 (c:choose, c:when, c:otherwise)
	score 변수의 값에 따라 학점을 출력하세요.
	90점 이상: "A학점"
	80점 이상 90점 미만: "B학점"
	80점 미만: "F학점"
	
	위에서부터 순차적으로 조건을 검색
	-->
	<c:set var="score" value="87" />
	<c:choose>
		<c:when test="${score >= 90}">A학점</c:when>
		<c:when test="${score >= 80}">B학점</c:when>
		<c:otherwise>F학점</c:otherwise>
	</c:choose>
	<!--
	문제 4. 반복문 기본 (c:forEach)
	Controller에서 전달받은 과일 목록 배열(변수명: fruitList)이 있습니다. 
	이 목록을 순회하여 HTML 순서 없는 목록(<ul>과 <li>)으로 출력하는 코드를 작성하세요.
	
	fruitList[사과, 귤, 바나나]
	model.addAttribute("fruitList", fruitList);
	-->
	<ul>
		<c:forEach var="fruit" items="${fruitList}">
			<li>${fruit}</li>
		</c:forEach>
	</ul>
	
	<!-- 
	문제 5. 반복문 상태 변수 활용 (c:forEach의 varStatus)
	위 4번 문제의 fruitList를 출력할 때, varStatus 속성을 활용하여 리스트의 번호(1부터 시작)를 함께 출력하세요. (예: 1. 사과, 2. 바나나)
	
	varStatus속성 : 
		index : 0부터 시작
		count : 1부터 시작
	-->
	<ul>
		<c:forEach var="fruit" items="${fruitList}" varStatus="stat">
			<li>${stat.index}. ${stat.count}. ${fruit}</li>
		</c:forEach>
	</ul>
	<!-- 
	문제 6. 특정 횟수만큼 반복하기 (c:forEach의 begin, end, step)
	c:forEach 태그를 사용하여 1부터 10까지의 숫자 중 짝수만 가로로 출력하는 코드를 작성하세요. (예: 2 4 6 8 10)
	
	Java의 for(int i=2; i<=10; i+=2) 와 완전히 동일한 역할
	-->
	<p>
		<c:forEach var="i" begin="2" end="10" step="2">
			${i}&nbsp;
		</c:forEach>
	</p>
	<!-- 
	문제 7. 숫자 포맷팅 (fmt:formatNumber)
	price라는 변수에 1250000 (백이십오만)이라는 숫자가 들어있습니다. 
	이를 천 단위 콤마(,)가 포함된 통화 형식(예: ₩1,250,000 또는 1,250,000)으로 출력하는 코드를 작성하세요.
	-->
	<c:set var="price" value="1250000" />
		<!-- 통화 기호 포함 -->
		<p><fmt:formatNumber value="${price}" type="currency" currencySymbol="￦" /></p>
		<!-- 콤마만 포함 : 샵 쉼표 샵샵샵 -->
		<p><fmt:formatNumber value="${price}" pattern="#,###" /></p>
	<!-- 
	문제 8. 날짜 포맷팅 (fmt:formatDate)
	today라는 변수에 현재 날짜 객체(java.util.Date)가 들어있습니다. 이를 2026년 05월 06일과 같은 형식으로 출력하는 코드를 작성하세요.
	-->
	<c:set var="today" value="<%=new Date()%>" />
	
	<fmt:formatDate value="${today}" pattern="yyyy년 MM월 dd일" />
	<!-- 
	문제 9. 문자열 길이 구하기 (fn:length)
	message 변수에 "Hello JSTL"이라는 문자열이 있습니다. JSTL Function을 사용하여 이 문자열의 총 길이를 출력하는 코드를 작성하세요.
	-->
	<c:set var="message" value="Hello JSTL" />
	<p>
		${fn:length(message)}
	</p>
	<!-- 
	문제 10. 문자열 자르기 (fn:substring)
	            0123456789..
	phone 변수에 "010-1234-5678"이라는 문자열이 있습니다. JSTL Function을 활용하여 문자열을 잘라 뒤의 4자리(5678)만 화면에 출력하세요.
	            12345678910111213
	 -->
	<c:set var="phone" value="010-1234-5678" />
	<p>
		${fn:substring(phone, 9, 13)}
	</p>
</body>
</html>











