<%@page import="java.util.Date"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<title>306호의 spring</title>
</head>
<body>
	<!-- 
	[Scope]
	page : 동일 JSP 내에서 데이터 공유(기본)
	request : 동일 요청 내에서 데이터 공유 
	session : 동일 웹브라우저 내에서 데이터 공유
	application : 웹브라우저 내에서 데이터 공유
	
	문제 1. 특정 스코프(Scope)에 변수 저장하기 (c:set)
	"loginUser"라는 이름의 변수에 "admin_oho"라는 값을 저장하되, 이 변수가 세션(Session) 영역에 저장되도록 속성을 추가하여 코드를 작성하세요.
	-->
	<c:set var="loginUser" value="admin_oho" scope="session" />
	<p>loginUser : ${loginUser}</p>
	<!-- 
	문제 2. 리스트 비어있는지 확인하기 (c:choose, empty)
	게시글 목록을 담은 boardList가 있습니다. 이 리스트가 비어있으면(null이거나 사이즈가 0이면) "등록된 게시글이 없습니다."를 
	출력하고, 비어있지 않으면 "게시글이 존재합니다."를 출력하세요.
	
	model.addAttribute("boardList", boardList);
	-->
	<c:choose>
		<c:when test="${empty boardList}">
			<p>등록된 게시글이 없습니다.</p>
		</c:when>
		<c:otherwise>
			<p>게시글이 ${fn:length(boardList)}행이 존재합니다.</p>
		</c:otherwise>		
	</c:choose>
	<!-- 
	문제 3. Map 객체 반복문 돌리기 (c:forEach)
	회원 정보를 담은 Map 객체 userMap이 있습니다. (예: key="name", value="홍길동"). 
	c:forEach를 사용하여 이 Map의 모든 Key와 Value를 Key : Value 형태로 출력하세요.
	
	//userMap{name=홍길동, location=대전, age=22}
	model.addAttribute("userMap", userMap);
	
	Map을 c:forEach로 돌리면 하나하나의 요소가 Map.Entry 객체로 꺼내집니다. 따라서 .key 와 .value 로 접근할 수 있습니다.
	-->
	<c:forEach var="item" items="${userMap}">
		<p>${item.key} : ${item.value}</p>
	</c:forEach>
	 
	<!--
	문제 4. 마지막 요소 콤마(,) 제거하기 (c:forEach의 varStatus)
	문자열 리스트 tagList (예: ['자바', '스프링', 'JSP'])를 한 줄로 출력하되, 요소 사이에 콤마(,)를 찍어주세요. 
	단, 마지막 요소 뒤에는 콤마가 찍히지 않도록 varStatus를 활용해 작성하세요.
	
	//tagList[자바,스프링,JSP]
	model.addAttribute("tagList", tagList);
	
	stat.last : 마지막 요소
	-->
	<p>
		<c:forEach var="tag" items="${tagList}" varStatus="stat">
			${tag}
			<c:if test="${not stat.last}">
				,
			</c:if>
		</c:forEach>
	</p>
	 
	<!--
	문제 5. 문자열 분리해서 배열로 만들기 (fn:split)
	"사과,바나나,포도"라는 하나의 문자열이 담긴 fruits 변수가 있습니다. JSTL Function을 이용해 
	이 문자열을 콤마(,) 기준으로 쪼개어 반복문(c:forEach)으로 출력하세요.
	-->
	<c:set var="fruits" value="사과,바나나,포도" />
	<c:set var="fruitArr" value="${fn:split(fruits,',')}" />
	<ul>
		<c:forEach var="fruit" items="${fruitArr}">
			<li>${fruit}</li>
		</c:forEach>
	</ul>
	 
	<!--
	문제 6. 특정 문자열 포함 여부 확인 (c:if, fn:contains)
	userRole(사용자 권한) 변수에 담긴 권한 문자열에 "ADMIN"이라는 단어가 포함되어 있을 경우에만 <button>관리자 페이지</button>가 보이도록 작성하세요.
	-->
	<c:set var="userRole" value="ROLE_ADMIN,ROLE_MEMBER" />
	<c:set var="userRole2" value="ROLE_MEMBER" />
	<c:if test="${fn:contains(userRole, 'ADMIN')}">
		<button>관리자 페이지</button>
	</c:if>
	<c:if test="${fn:contains(userRole2, 'ADMIN')}">
		<button>관리자 페이지2</button>
	</c:if>
	<!--
	문제 7. 안전한 URL 생성하기 (c:url, c:param)
	/search 경로로 이동하는 URL을 생성하되, 파라미터로 keyword=스프링 과 page=2 를 포함하여 searchUrl이라는 변수에 저장하세요. 
	(파라미터 인코딩이 자동으로 처리되어야 합니다.)
	
	한글이 파라미터로 넘어갈 때 깨지는 현상을 방지(URL 인코딩)해주며, 컨텍스트 경로(Context Path)도 자동으로 붙여주어 경로 오류를 막아주는 아주 유용한 태그
	-->
	<c:url var="searchUrl" value="/list">
		<c:param name="keyword" value="개똥이" />
		<c:param name="page" value="1" />
	</c:url>
	<!-- 							새 창 -->
	<a href="${searchUrl}" target="_blank">검색하기</a>
	
	<!--
	문제 8. 줄바꿈 기호(\n)를 HTML <br>로 치환하기 (fn:replace)
	사용자가 입력한 게시글 내용이 담긴 content 변수가 있습니다. 이 문자열 안의 엔터(줄바꿈) 기호를 HTML의 <br> 태그로 바꾸어 화면에 출력하세요. 
	(힌트: JSTL에서 줄바꿈 문자를 담은 변수를 먼저 선언해야 합니다.)
	
	&nbsp; : space
	
	EL 안에서는 \n을 직접 쓸 수 없으니, 줄바꿈용 바구니(변수)를 따로 만들어야 한다
	-->
	<!-- 방법 2: 스크립틀릿을 사용하여 깔끔하게 한 줄로 선언하기 -->
	<% pageContext.setAttribute("enter", "\n"); %>
	<c:set var="newLine" value='<%="개똥이\n여행"%>' />
	<p>${newLine}</p>
	<p>${fn:replace(newLine,"'\'n","<br />")}</p>
	<p>${fn:replace(newLine, enter,"<br />")}</p>
	
	<!--
	문제 9. 날짜 문자열을 Date 객체로 변환 후 포맷팅 (fmt:parseDate, fmt:formatDate)
	"2026-05-06" 이라는 단순 문자열이 담긴 strDate 변수가 있습니다. 이를 먼저 Date 객체로 파싱(해석)한 뒤, "05/06 (수)" 형태로 다시 포맷팅하여 출력하세요.
	-->
	<c:set var="strDate" value="2026-05-06" />
	<!-- 문자열 -> Date 타입으로 해석                     알려줌 -->
	<fmt:parseDate var="parsedDate" value="${strDate}" pattern="yyyy-MM-dd" />
	<!-- Date 타입의 객체를 원하는 문자열 형식으로 출력 -->
	<fmt:formatDate value="${parsedDate}" pattern="MM/dd (E)" />
	
	<!--
	문제 10. 악성 스크립트 방어하기 (c:out 속성)
	reply 변수에 <script>alert('해킹!');</script> 라는 악성 코드가 들어왔습니다. 이것이 자바스크립트로 실행되지 않고, 
	화면에 글자 그대로(HTML 특수기호로 변환되어) 안전하게 출력되도록 작성하세요.
	
	c:out의 escapeXml="true" (기본값) 속성은 <, >, &, ', " 5가지 문자를 HTML 엔티티(&lt; 등)로 변환합니다. 
	default 속성을 주면 값이 비어있을 때 대체 문구를 띄울 수 있음
	-->
	<c:set var="reply" value="<script>alert('해킹!');</script>" />
	<c:out value="${reply}" escapeXml="true" default="내용 없음" />
</body>
</html>











