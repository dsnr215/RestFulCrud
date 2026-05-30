<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags"%>

<!-- ///header 시작 /// -->
<%@ include file="../include/header.jsp" %>
<!-- ///header 끝 /// -->


<div class="p-5 mb-5 text-center</> bg-light">
    <h1 class="mb-3">My Blog</h1>
    <h4 class="mb-3">블로그에 오신 것을 환영합니다.</h4>
</div>

 <div class="container" id="divContent">
 <!-- 로그인(Authentication, 인증) 여부 확인 -->
 <sec:authorize access="isAuthenticated()">
 	<!-- 관리자 권한 여부 확인 -->
 	<sec:authorize access="hasRole('ROLE_ADMIN')">
	    <button type="button" id="create-btn"
	            onclick="location.href='/articles/new-article'"
	            class="btn btn-secondary btn-sm mb-3">글 등록</button>  	
 	</sec:authorize>
 </sec:authorize>
    <!-- 
    articleVOList : List<ArticleVO> 타입
    articleVOList 객체 안의 articleVO 개수만큼 반복
     -->
</div>

<script type="text/javascript">
document.addEventListener("DOMContentLoaded",()=>{
	//<div class="container" id="divContent">
	const divContent = document.querySelector("#divContent");
	console.log("divContent : ", divContent);
	
	//요청URI : /articles/list?currentPage=3&mode=asyncronous&keyword=
	//JSP에서 param :  currentPage=3&mode=asyncronous&keyword=
	const currentPage = "${param.currentPage}"; //3
	const keyword     = "${param.keyword}"; //""
	
	console.log("currentPage : ", currentPage);
	console.log("keyword : ", keyword);
	
    //바로 비동기 통신 실행
    /*
    
     * 요청URI : /api/articles
	 * 요청파라미터 : 
	 * 요청방식 : get
    */
    fetch(`/api/articles?currentPage=\${currentPage}&keyword=\${keyword}`)
    .then(response=>{
        //응답 성공 시 처리
        return response.json();
    })
    .then(data=>{
        //데이터 처리
        // data : ArticlePage<ArticleVO>
        /* data.content
        List[
        articleVO{"title": "제목７","content": "내용７","createdAt": "2026-05-14T08:06:13.000Z","id": 7},
        ...
        ]
        */
        console.log("articles->data : ", data);//articlePage
        
        let articleVOList = data.content;
        console.log("articles->articleVOList : ", articleVOList); //data.content
        
        let str = "";
        //data.content : List<ArticleVO>
        //Javascript 변수를 백틱 안에 사용하려면 역슬러시달러{변수}를 사용함
        articleVOList.forEach(function(articleVO,idx){
			str += `
				<div class="row-6">
			        <div class="card">
			            <div class="card-header">\${articleVO.id}</div>
			            <div class="card-body">
			                <h5 class="card-title">\${articleVO.title}</h5>
			                <p class="card-text">\${articleVO.content}</p>
			                <a href="/articles/\${articleVO.id}" class="btn btn-primary">보러가기</a>
			            </div>
			        </div>
			        <br>
			    </div>		
			`;
        });
        
        //부모 요소(<div class="container" id="divContent">)의 끝나기 직전(마지막 자식 위치)에 HTML 삽입하기
        /* [divContent]
        <div id="divContent">
        	<button ...>
        	<div class="row-6">...</div>
        	페이징처리
        </div>
        
        insertAdjacentHTML(위치, HTML문자열): 원하는 위치에 HTML 문자열을 진짜 DOM 요소로 변환하여 끼워 넣습니다.
        'beforeend': 이 키워드가 중요합니다. 부모 요소의 닫는 태그(</div>) 바로 앞, 
        		즉 마지막 자식 요소 자리에 추가하라는 뜻입니다. (참고로 기존의 innerHTML += ... 방식보다 성능이 훨씬 좋습니다.)
        추천: 복잡한 이벤트나 데이터가 엮인 요소를 추가할 때는 방법 1(appendChild)이 안전하고, 
        단순히 HTML 구조만 텍스트 형태로 빠르게 추가하고 싶을 때는 방법 2(insertAdjacentHTML)를 추천합니다!
        
        beforebegin : 시작 태그의 앞
        beforeend : 종료 태그의 바로 앞
        afterbegin : 시작 태그의 바로 뒤
        afterend : 종료 태그의 바로 뒤
        */
        divContent.insertAdjacentHTML("beforeend", str);
 		// data : ArticlePage<ArticleVO>
        divContent.insertAdjacentHTML("beforeend", data.pagingArea);//페이지네이션
        
    })
    .catch(error=>{
        //에러 발생 시 처리
        console.error("에러 : ", error);
    });
});
</script>

<!-- ///footer 시작 /// -->
<%@ include file="../include/footer.jsp" %>
<!-- ///footer 끝 /// -->




