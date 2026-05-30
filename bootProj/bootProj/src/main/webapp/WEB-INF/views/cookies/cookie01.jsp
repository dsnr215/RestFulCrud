<%@ page language="java" contentType="text/html; charset=UTF-8"%> <%@ taglib
prefix="c" uri="jakarta.tags.core"%>

<!-- ///header 시작 /// -->
<%@ include file="../include/header.jsp" %>
<!-- ///header 끝 /// -->

<div class="row" style="width: 100%">
  <!-- col-md-12 : width:100%; -->
  <div class="col-md-12">
    <form action="/cookies/cookie01_process" method="post">
      <p>아이디 : <input type="text" name="id" /></p>
      <p>비밀번호 : <input type="text" name="pw" /></p>
      <p><input type="submit" value="전송" /></p>
    </form>
    <button type="button" class="btn btn-primary" id="btnGetItem">
      localStorage 에서 데이터 꺼내오기
    </button>
  </div>
  <hr/>
  
  <div class="col-md-12">
	<a href="/cookies/cookie02" class="btn btn-secondary">쿠키 정보 확인</a>
	<c:forEach var="cookies" items="${cookies}" varStatus="stat">
		<table class="form-data">
			<tr>
				<td>${cookies.getName()}</td>
				<td>${cookies.getvalue()}</td>
			</tr>
		</table>
	</c:forEach>
  </div>
</div>

<script>
  document.addEventListener("DOMContentLoaded", function () {
    //localStorage와 sessionStorage연습
    // ==========================================
    // 1. 데이터 저장하기 (setItem)
    //  - ("key", "value")
    // ==========================================
    localStorage.setItem("username", "개똥이");
    sessionStorage.setItem("currentMenu", "게시판");
    // 배열이나 객체를 저장할 때는 반드시 JSON 문자열로 바꿔서 전달 (중요★)
    // JSON 오브젝트
    const userVO = {
      id: "admin",
      role: "ROLE_MANAGER",
    };
    localStorage.setItem("userInfo", JSON.stringify(userVO));

    // ==========================================
    // 2. 데이터 꺼내오기 (getItem)
    // - Key 로 value 호출
    // ==========================================
    const btnGetItemObj = document.querySelector("#btnGetItem");
    if (btnGetItemObj != null) {
      btnGetItemObj.addEventListener("click", function () {
        let myName = localStorage.getItem("username");
        console.log("localStorage.username: ", myName);
        let currentMenu = sessionStorage.getItem("currentMenu");
        console.log("sessionStorage.currentMenu: ", currentMenu);

        // 문자열로 저장된 객체를 다시 자바스크립트 객체로 되돌립니다.
        let savedInfo = JSON.parse(localStorage.getItem("userInfo"));
        console.log("localStorage.savedInfo: ", savedInfo);
      });
    }

    // ==========================================
    // 3. 데이터 삭제하기 (removeItem & clear)
    // ==========================================
    // 특정 키 삭제
    //localStorage.removeItem("username");
    
    // 전체 삭제 (초기화)
  });
</script>

<!-- ///footer 시작 /// -->
<%@ include file="../include/footer.jsp" %>
<!-- ///footer 끝 /// -->
