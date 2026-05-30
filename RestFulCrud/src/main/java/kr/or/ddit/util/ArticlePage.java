package kr.or.ddit.util;

import java.util.List;

import lombok.Data;

// 페이징 관련 정보 + 게시글 목록 데이터를 함께 담는 유틸 클래스
@Data
public class ArticlePage<T> {

	private int total;              // 전체 글 수 (예: 272)
	private int currentPage;        // 현재 페이지 번호 (예: 1)
	private int totalPages;         // 전체 페이지 수 (예: 28)
	private int blockSize = 5;      // 한 블록의 크기 → [1][2][3][4][5] [다음]
	private int startPage;          // 블록 시작 번호 (예: 1, 6, 11...)
	private int endPage;            // 블록 종료 번호 (예: 5, 10, 15...)
	private String mode = "";       // 검색 선택 (제목, 내용 등)
	private String keyword = "";    // 검색어
	private String url = "";        // 요청 URL
	private List<T> content;        // select 결과 데이터 (예: List<ArticleVO>)
	private String pagingArea = ""; // 비동기 전용 페이징 HTML 문자열

	// ─────────────────────────────────────────────
	// 동기 전용 생성자
	// ─────────────────────────────────────────────
	public ArticlePage(int total, int currentPage, int size, String keyword, List<T> content) {
		this.total = total;
		this.currentPage = currentPage;
		this.keyword = keyword;
		this.content = content;

		if (total == 0) {
			totalPages = 0; // 전체 페이지 수
			startPage = 0;  // 블록 시작번호
			endPage = 0;    // 블록 종료번호
		} else {
			// 전체 페이지 수 = 전체글 수 / 한 화면에 보여질 목록 행 수
			// 예) 27 = 272 / 10
			this.totalPages = this.total / size;

			// 나머지가 있으면 페이지 1 증가 (예: 272 % 10 = 2 → 28페이지)
			if (this.total % size > 0) {
				this.totalPages++;
			}

			// 블록 시작번호 공식 : currentPage / blockSize * blockSize + 1
			this.startPage = this.currentPage / this.blockSize * this.blockSize + 1;

			// currentPage % blockSize == 0 일 때 보정
			if (this.currentPage % this.blockSize == 0) {
				this.startPage -= this.blockSize;
			}

			// 블록 종료번호 = 시작번호 + (블록크기 - 1)
			// 예) [1][2][3][4][5][다음]
			this.endPage = this.startPage + (this.blockSize - 1);

			// 종료번호가 전체 페이지 수를 초과하면 보정
			if (this.endPage > this.totalPages) {
				this.endPage = this.totalPages;
			}
		}
	}

	// ─────────────────────────────────────────────
	// 비동기 전용 생성자 (오버로딩 : mode 파라미터 추가)
	// 페이징 HTML(pagingArea)을 서버에서 직접 만들어서 반환
	// ─────────────────────────────────────────────
	public ArticlePage(int total, int currentPage, int size, String keyword, List<T> content, String mode) {
		this.total = total;
		this.currentPage = currentPage;
		this.keyword = keyword;
		this.content = content;

		if (total == 0) {
			totalPages = 0;
			startPage = 0;
			endPage = 0;
		} else {
			this.totalPages = this.total / size;
			if (this.total % size > 0) {
				this.totalPages++;
			}

			this.startPage = this.currentPage / this.blockSize * this.blockSize + 1;
			if (this.currentPage % this.blockSize == 0) {
				this.startPage -= this.blockSize;
			}

			this.endPage = this.startPage + (this.blockSize - 1);
			if (this.endPage > this.totalPages) {
				this.endPage = this.totalPages;
			}

			// ───── 페이징 블록 HTML 생성 시작 ─────
			this.pagingArea += "<div class='row'>"
					+ "<div class='col-sm-12 col-md-7'>";
			this.pagingArea += "<div class='dataTables_paginate paging_simple_numbers' id='example2_paginate'>"
					+ "<ul class='pagination'>";

			// Previous 버튼 : 첫 번째 블록이면 disabled
			String strHide = "";
			if (this.startPage < 6) {
				strHide = "disabled";
			}
			this.pagingArea += "<li class='paginate_button page-item previous " + strHide + "' id='example2_previous'>";
			this.pagingArea += "<a href='/articles/list?currentPage=" + (this.startPage - 5)
					+ "&mode=" + mode
					+ "&keyword=" + keyword + "'"
					+ " aria-controls='example2' data-dt-idx='0' tabindex='0' class='page-link'>Previous</a></li>";

			// 페이지 번호 버튼 : 현재 페이지는 active 처리
			String str = "";
			for (int pNo = this.startPage; pNo <= this.endPage; pNo++) {
				if (this.currentPage != pNo) {
					str = "";
				} else {
					str = "active";
				}
				this.pagingArea += "<li class='paginate_button page-item " + str + "'>";
				this.pagingArea += "<a href='/articles/list?currentPage=" + pNo
						+ "&mode=" + mode
						+ "&keyword=" + keyword + "'"
						+ " aria-controls='example2' data-dt-idx='" + pNo + "' tabindex='0' class='page-link'>" + pNo + "</a></li>";
			}

			// Next 버튼 : 마지막 블록이면 disabled
			String strEHide = "";
			if (this.endPage >= this.totalPages) {
				strEHide = "disabled";
			}
			this.pagingArea += "<li class='paginate_button page-item next " + strEHide + "' id='example2_next'>";
			this.pagingArea += "<a href='/articles/list?currentPage=" + (this.startPage + 5)
					+ "&mode=" + mode
					+ "&keyword=" + keyword + "'"
					+ " aria-controls='example2' data-dt-idx='7' tabindex='0' class='page-link'>Next</a></li>";

			this.pagingArea += "</ul></div></div></div>";
			// ───── 페이징 블록 HTML 생성 끝 ─────
		}
	}

}