<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<title>306호의 spring</title>
</head>
<body>
	
	<% //스크립틀릿
	   
	   for(int i=0;i<=10;i++){	//i : 0~10
			if(i%2==0) //짝수인 경우
				//JSP기본객체인 out객체의 println메소드를 통해 
				//문자열을 화면에 출력(0 2 4 6 8 10)
				out.println(i + "&nbsp;");
	   }//end for
	 %>
</body>
</html>
















