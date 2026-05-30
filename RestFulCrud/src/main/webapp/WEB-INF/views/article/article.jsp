<%@ page language="java" contentType="text/html; charset=UTF-8"%> <%@ taglib
prefix="c" uri="jakarta.tags.core"%> <%@ taglib prefix="fmt"
uri="jakarta.tags.fmt" %> <%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags"%>

<!-- ///header 시작 /// -->
<%@ include file="../include/header.jsp" %>
<!-- ///header 끝 /// -->

<!-- 로그인 체크 -->
<sec:authorize access="isAuthenticated()">
  <sec:authentication property="principal.usersVO" var="usersVO" />
  <!-- 로그인 한 사용자의 이메일정보를 가져와 JSTL 변수에 넣음 -->
  <sec:authentication property="principal.usersVO.email" var="email" />
</sec:authorize>

<!-- ///// content 시작 ///// -->
<div class="p-5 mb-5 text-center</> bg-light">
  <h1 class="mb-3">My Blog</h1>
  <h4 class="mb-3">블로그에 오신 것을 환영합니다.</h4>
</div>

<div class="container mt-5">
  <div class="row">
    <div class="col-lg-8">
      <article>
        <input type="text" id="id" name="id" value="" />
        <header class="mb-4">
          <!--///일반모드///-->
          <h1 class="fw-bolder mb-1" id="title"></h1>
          <!--///수정모드///-->
          <input
            type="text"
            name="title"
            required
            placeholder="제목"
            class="form-group clsMode"
            style="display: none"
          />
          <div class="text-muted fst-italic mb-2" id="createdAt"></div>
        </header>
        <section class="mb-5">
          <!--///일반모드///-->
          <p class="fs-5 mb-4" id="content"></p>
          <!--///수정모드///-->
          <textarea
            name="content"
            required
            placeholder="내용"
            cols="30"
            rows="5"
            class="form-group clsMode"
            style="display: none"
          ></textarea>
        </section>
        <div class="container justify-content-between">
          <div class="float-left">
            <button
              type="button"
              id="list-btn"
              onclick="location.href = '/articles/list'"
              class="btn btn-primary btn-sm"
            >
              목록
            </button>
          </div>
          <!-- /// 일반모드 시작 /// -->
          <div id="div1" class="float-right">
            <button
              type="button"
              id="modify-btn"
              class="btn btn-primary btn-sm"
            >
              수정</button
            >&nbsp;
            <button type="button" id="delete-btn" class="btn btn-danger btn-sm">
              삭제
            </button>
          </div>
          <!-- /// 일반모드 끝 /// -->
          <!-- /// 수정모드 시작 /// -->
          <div id="div2" class="float-right" style="display: none">
            <button
              type="button"
              id="confirm-btn"
              class="btn btn-secondary btn-sm"
            >
              확인</button
            >&nbsp;
            <button
              type="button"
              id="cancel-btn"
              class="btn btn-warning btn-sm"
            >
              취소
            </button>
          </div>
          <!-- /// 수정모드 끝 /// -->
        </div>
      </article>
    </div>
  </div>
</div>
<!-- ///// content 끝 ///// -->

<script type="text/javascript">
  let global_id = "";
  //전역 변수(취소버튼 클릭 시 초기화)
  let global_title = "";
  let global_content = "";

  //document 요소들이 모두 로딩된 후에 실행
  document.addEventListener("DOMContentLoaded", function () {
    console.log("왔다");
    //<input type="text" id="id" name="id" value="">
    const idObj = document.getElementById("id");
    const title = document.getElementById("title");
    const createdAt = document.getElementById("createdAt");
    const content = document.getElementById("content");

    const modifyTitle = document.querySelector("input[name='title']"); //수정모드의 제목 오브젝트
    const modifyContent = document.querySelector("textarea[name='content']"); //수정모드의 내용 오브젝트
    const clsModes = document.querySelectorAll(".clsMode"); //title, content => class="clsMode"

    const div1 = document.getElementById("div1"); //일반모드 오브젝트
    const div2 = document.getElementById("div2"); //수정모드 오브젝트

    const modifyBtn = document.getElementById("modify-btn"); //수정 버튼
    const deleteBtn = document.getElementById("delete-btn"); //삭제 버튼
    const confirmBtn = document.getElementById("confirm-btn"); //확인 버튼
    const cancelBtn = document.getElementById("cancel-btn"); //취소 버튼

    //지역 함수 : 상세 내용 채우기
    function fn_fillContent(data) {
      //...principal.usersVO.email" var="email"...
      const email = "${email}"; //JSTL변수를 J/S변수로 할당
      console.log("fn_fillContent->로그인 한 회원의 email : " + email);
      const articleEmail = data.email; //글 작성자의 이메일
      console.log("fn_fillContent->글 작성자의 articleEmail : " + articleEmail);

      // 로그인 아이디 == 글 작성자 아이디
      if (email == articleEmail) {
        div1.style.display = "block";
      }
      //로그인 아니디 != 글작성자 아이다
      else {
        div1.style.display = "none";
      }

      //<input type="text" id="id" name="id" value="" />
      idObj.value = data.id;
      //<h1 class="fw-bolder mb-1" id="title"></h1>
      title.innerHTML = data.title;
      //<div class="text-muted fst-italic mb-2" id="createdAt"></div>
      createdAt.innerHTML = data.createdAtStr;
      //<p class="fs-5 mb-4" id="content"></p>
      content.innerHTML = data.content;
      //수정모드 입력 란
      modifyTitle.value = data.title;
      modifyContent.innerHTML = data.content;
      //전역변수에 백업
      global_id = data.id;
      global_title = data.title;
      global_content = data.content;
    } //end fn_fillContent

    //2. 삭제버튼 클릭
    if (deleteBtn) {
      deleteBtn.addEventListener("click", () => {
        let id = idObj.value;

        console.log("deleteBtn->id : ", id);

        if (confirm("삭제하시겠습니까?")) {
          //확인 버튼
          console.log("삭제 실행!!");
        } else {
          //취소
          //sweetalert2
          var Toast = Swal.mixin({
            toast: true,
            position: "top-end",
            showConfirmButton: false,
            timer: 3000,
          });

          Toast.fire({
            icon: "warning",
            title: "삭제가 취소되었습니다.",
          });

          return; //함수 종료
        } //end if

        /*
      요청URI : /api/articles/7/delete
      경로변수 : id
      요청방식 : delete
      */
        fetch(`/api/articles/\${id}/delete`, {
          method: "DELETE", //HTTP method : delete방식. body가 필요없이 메서드만 전달해주면 됨
        })
          .then((response) => {
            //1) 서버로부터 JSON String{"result":1} => response.json() => JSON Object
            return response.json();
          })
          .then((data) => {
            //JSON Object : data{"result":1}
            console.log("deleteBtn->data : ", data);

            if (data.result > 0) {
              //목록으로 이동
              location.href = "/articles/list";
            } else {
              //sweetalert2
              var Toast = Swal.mixin({
                toast: true,
                position: "top-end",
                showConfirmButton: false,
                timer: 3000,
              });

              Toast.fire({
                icon: "warning",
                title: "삭제 실패!",
              });
            } //end if
          })
          .catch((error) => {
            console.error("deleteBtn->error : ", error);
          });
      });
    } //end if

    //1. 수정버튼 클릭
    if (modifyBtn) {
      modifyBtn.addEventListener("click", function () {
        //1) div1(일반모드) 가림
        div1.style.display = "none"; //<div id="div1" style="display:none;" />
        //2) div2(수정모드) 보임
        div2.style.display = "block";

        //폼데이터(.clsMode) 수정모드
        clsModes.forEach(function (clsMode) {
          clsMode.style.display = "block"; //보임
        });
      });
    } //end if

    //2. 취소버튼 클릭
    if (cancelBtn) {
      cancelBtn.addEventListener("click", function () {
        //1) div1(일반모드) 보임
        div1.style.display = "block";
        //2) div2(수정모드) 가림
        div2.style.display = "none";
        //title, content 초기화
        modifyTitle.value = global_title;
        modifyContent.value = global_content;

        //폼데이터(.clsMode) 일반모드
        clsModes.forEach(function (clsMode) {
          clsMode.style.display = "none"; //가려짐
        });
      });
    } //end if

    //수정 확인(update 실행)
    if (confirmBtn) {
      confirmBtn.addEventListener("click", function () {
        /*
      UPDATE ARTICLE
      SET    TITLE = '개똥이2', CONTENT = '개똥이 내용2'
      WHERE  ID = 3;
      */
        //JSON Object
        const data = {
          id: global_id,
          title: modifyTitle.value,
          content: modifyContent.value,
        };

        console.log("confirmBtn->data : ", data);

        //Asynchronous(비동기)
        //PUT : 전체 컬럼 Update(기본키 제외), PATCH : 일부 컬럼 Update(기본키 제외)
        /*
        요청URI : /api/articles/3/updatePut
        요청파라미터 : JSONString{
          "id": 3,
          "title": "개똥이의 여행2",
          "contents": "<p>ㄴㅇㄹㅇㄹㄴ2</p>"
        }
        요청방식 : put
      */
        fetch(`/api/articles/\${global_id}/updatePut`, {
          method: "PUT",
          headers: { "Content-Type": "application/json;charset=utf-8" },
          body: JSON.stringify(data), //serialize(Object -> String)
        })
          .then((response) => {
            return response.json();
          })
          .then((data) => {
            console.log("data : ", data);

            //내용 채우기 함수
            fn_fillContent(data);
            //취소 버튼 클릭
            cancelBtn.click();
          })
          .catch((error) => {
            console.error("오류 : ", error);
          });
      });
    } //end if

    //model.addAttribute("articleVO",articleVO);
    //EL -> J/S
    const id = "${articleVO.id}"; //7
    /* [게시글 상세 api]
     * 요청URI : /api/articles/7  (7번글 상세보기)
     * 경로변수 : id
     * 요청방식 : get
     */
    fetch(`/api/articles/\${id}`)
      .then((response) => {
        //응답 객체에서 데이터 꺼내자(JSON String -> JSON Object)
        return response.json();
      })
      .then((data) => {
        console.log("data : ", data);

        //전역함수 호출 -> 상세 내역 채우기
        fn_fillContent(data);
      })
      .catch((error) => {
        //오류 확인
        console.error("오류 : ", error);
      });
  }); //end DOMContentLoaded
</script>

<!-- ///footer 시작 /// -->
<%@ include file="../include/footer.jsp" %>
<!-- ///footer 끝 /// -->
