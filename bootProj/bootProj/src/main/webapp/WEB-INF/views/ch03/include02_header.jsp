<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<%! //선언문
	//전역 변수
	int pageCount = 0;

	//전역 메소드
	void addCount(){
		pageCount++;//1증가
	}
%>

<% //스크립틀릿
	addCount();//메소드 호출
%>
<!-- 표현문 -->
<p>이 사이트 방문은 <%=pageCount%>번째입니다</p>
