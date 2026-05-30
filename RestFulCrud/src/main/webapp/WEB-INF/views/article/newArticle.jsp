<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c"   uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="fn"  uri="jakarta.tags.functions" %>
<%@ include file="../include/header.jsp" %>

<link  type="text/css" href="/ckeditor5/sample/css/sample.css" rel="stylesheet" media="screen" />
<script type="text/javascript" src="/ckeditor5/ckeditor.js"></script>
<script type="text/javascript" src="/js/axios.min.js"></script>

<!-- ///// content 시작 ///// -->
<div class="p-5 mb-5 text-center bg-light">
  <h1 class="mb-3">My Blog</h1>
  <h4 class="mb-3">블로그에 오신 것을 환영합니다.</h4>
</div>

<div class="container mt-5">
  <div class="row">
    <div class="col-lg-8">
      <article>
        <input type="hidden" id="article-id" name="id" value="" />

        <header class="mb-4">
          <input type="text" class="form-control" placeholder="제목"
            id="title" name="title" value="" required />
        </header>

        <section class="mb-5">
          <!-- CKEditor5 가 이 div를 에디터로 교체함 -->
          <div id="contentTemp"></div>
          <!-- CKEditor 내용을 서버로 전송하기 위한 숨겨진 textarea (JS에서 동기화) -->
          <textarea class="form-control h-25" rows="10" placeholder="내용"
            id="content" name="content" required style="display:none;"></textarea>
        </section>

        <div class="container justify-content-between">
          <div class="float-left">
            <a href="/articles/list" class="btn btn-primary btn-sm">목록</a>
          </div>
          <!-- AI 도움받기 버튼 클릭 시 모달 오픈 -->
          <div class="float-right" style="margin-left: 5px">
            <button type="button" id="gemini-btn" class="btn btn-info btn-sm"
              data-toggle="modal" data-target="#modal-modal">
              AI도움받기
            </button>
          </div>
          <!-- article-id 값이 있을 때 [수정] 버튼 출력 -->
          <div class="float-right" style="margin-left: 5px">
            <button type="button" id="modify-btn" class="btn btn-primary btn-sm">수정</button>
          </div>
          <!-- article-id 값이 없을 때 [등록] 버튼 출력 -->
          <div class="float-right" style="margin-left: 5px">
            <button type="button" id="create-btn" class="btn btn-primary btn-sm">등록</button>
          </div>
        </div>
      </article>
    </div>
  </div>
</div>
<!-- ///// content 끝 ///// -->


<!-- ===================== AI 검색 모달 ===================== -->
<div class="modal fade" id="modal-modal">
  <div class="modal-dialog">
    <div class="modal-content">
      <div class="modal-header">
        <h4 class="modal-title">AI 수사반장</h4>
        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
          <span aria-hidden="true">&times;</span>
        </button>
      </div>
      <div class="modal-body">
        <p>
          <input type="text" id="query" class="form-control" placeholder="검색어를 입력하세요" />
        </p>
      </div>
      <div class="modal-footer justify-content-between">
        <button type="button" id="modal-close-btn" class="btn btn-default" data-dismiss="modal">Close</button>
        <button type="button" id="modal-create-btn" class="btn btn-primary">검색하기</button>
      </div>
    </div>
  </div>
</div>
<!-- ===================== 모달 끝 ===================== -->


<script type="text/javascript">
document.addEventListener("DOMContentLoaded", () => {

  // ===================== 요소 참조 =====================
  const createBtn      = document.getElementById("create-btn");
  const titleObj       = document.getElementById("title");
  const contentObj     = document.getElementById("content");
  const contentTempObj = document.querySelector("#contentTemp");
  const queryObj       = document.querySelector("#query");
  const modalCreateBtn = document.querySelector("#modal-create-btn");
  const geminiModalObj = document.querySelector("#modal-modal");
  const modalCloseBtnObj = document.querySelector("#modal-close-btn");
  

  // ===================== Gemini AI 검색 =====================
  // 요청 URI  : POST /api/gemini/search
  // 요청 Body : { "query": "검색어" }
  // 응답      : AI가 생성한 HTML 문자열
  if (modalCreateBtn) {
    modalCreateBtn.addEventListener("click", () => {

      const query = queryObj.value.trim(); // trim() : 앞뒤 공백 제거, 빈 값이면 "" 반환

      if (query === "") {
        // SweetAlert2 토스트 알림
        Swal.mixin({
          toast: true,
          position: "top-end",
          showConfirmButton: false,
          timer: 3000,
        }).fire({ icon: "warning", title: "검색어를 입력해주세요" });
        return;
      }

      // axios.post : fetch 대신 Axios 라이브러리로 POST 요청
      // response.data : Axios는 응답 본문을 자동 파싱해서 .data에 담아줌 (fetch의 response.json()과 동일)
      axios.post("/api/gemini/search", { query }, {
        headers: { "Content-Type": "application/json;charset=utf-8" },
      })
      .then((response) => {
        console.log("Gemini 응답 : ", response.data);

        // AI 응답(HTML 문자열)을 CKEditor 본문에 세팅
        window.editor.setData(response.data);

        // 부트스트랩 모달 닫기
		contentObj.value = response.data;
		modalCloseBtnObj.click();
      })
      .catch((error) => {
        console.error("Gemini 오류 : ", error);
      });

    });
  }


  // ===================== CKEditor5 초기화 =====================
  // ClassicEditor.create() : contentTemp div를 리치 텍스트 에디터로 교체
  ClassicEditor.create(contentTempObj, {
    ckfinder: {
      // 에디터 내 이미지 드래그&드롭 시 업로드될 서버 URI
      // ★ Spring Security 사용 시 CSRF 토큰을 쿼리스트링으로 붙여야 403 에러 방지
      uploadUrl: "/image/upload",
    },
  })
  .then((editor) => {
    // window.editor에 저장해야 다른 이벤트에서 editor.getData() / editor.setData() 사용 가능
    window.editor = editor;

    // CKEditor 렌더링 완료 후 .ck-blurred(포커스 없는 상태) 요소에 이벤트 등록
    document.querySelectorAll(".ck-blurred").forEach((el) => {

      // 키 입력 시마다 textarea에 동기화
      el.addEventListener("keydown", () => {
        contentObj.value = editor.getData();
        console.log("keydown 동기화 : " + contentObj.value);
      });

      // 포커스 아웃 시 textarea에 최종 동기화
      el.addEventListener("focusout", () => {
        contentObj.value = editor.getData();
        console.log("focusout 동기화 : " + contentObj.value);
      });

    });

    /* ── CKEditor5 전용 내장 이벤트 방식 (위 방식 대신 사용 가능) ──
    // 데이터 변경 시마다 감지 (keydown 대체)
    editor.model.document.on('change:data', () => {
      contentObj.value = editor.getData();
    });
    // 포커스 아웃 감지 (focusout 대체)
    editor.ui.focusTracker.on('change:isFocused', (evt, name, isFocused) => {
      if (!isFocused) contentObj.value = editor.getData();
    });
    ─────────────────────────────────────────────────────────────── */

  })
  .catch((error) => {
    console.error(error.stack);
  });


  // ===================== 등록 버튼 =====================
  // 요청 URI  : POST /api/articles
  // 요청 Body : { "title": "제목", "content": "내용" }  →  직렬화(JSON.stringify) 후 전송
  // 응답      : 저장된 article 객체 { id, title, content, ... }
  if (createBtn) {
    createBtn.addEventListener("click", function () {

      const data = {
        title  : titleObj.value,
        content: contentObj.value,
      };

      // 유효성 검사
      if (data.title === "") {
        alert("제목을 작성해주세요");
        titleObj.focus();
        titleObj.select();
        return;
      }
      if (data.content === "") {
        alert("내용을 작성해주세요");
        contentObj.focus();
        contentObj.select();
        return;
      }

      // fetch API로 POST 요청
      fetch("/api/articles", {
        method : "POST",
        headers: { "Content-type": "application/json;charset=utf-8" },
        body   : JSON.stringify(data), // JS 객체 → JSON 문자열 (직렬화)
      })
      .then((response) => response.json()) // JSON 문자열 → JS 객체 (역직렬화)
      .then((data) => {
        console.log("등록 완료 : ", data);
        location.href = `/articles/${data.id}`; // 등록된 글 상세 페이지로 이동
      })
      .catch((error) => {
        console.error("오류 : ", error);
      });

    });
  }

}); // DOMContentLoaded 끝
</script>

<%@ include file="../include/footer.jsp" %>
