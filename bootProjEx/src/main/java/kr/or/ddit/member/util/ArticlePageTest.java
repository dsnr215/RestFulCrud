package kr.or.ddit.member.util;

import java.util.List;

import lombok.Data;

@Data
public class ArticlePageTest<T> // List에 제너릭 추가 시 class 에도 해줘야함
{
	// @formatter:off
	// 페이지
	private int total; 				// 전체 글 수
	private int currentPage; 		// 현재 페이지 번호
	private int totalPages; 		// 전체 페이지 수

	// 페이징 블록
	private int blockSize = 5; 		// 블록 크기
	private int startPage; 			// 블록의 시작 페이지 번호
	private int endPage; 			// 블록의 종료 페이지 번호

	// 필터
	private String mode = "";		// 검색 조건 필터
	private String keyword = "";	// 검색어
	private List<T> content; 		// select 결과 데이터(List<BookVO>)
	// @formatter:on

	public ArticlePageTest(int total, int currentPage, int size, String keyword, List<T> content)
	{
		this.total = total;
		this.currentPage = currentPage;
		this.keyword = keyword;
		this.content = content;

		// 글이 없는 경우
		if (total == 0)
		{
			totalPages = 0; // 전체 페이지 수
			startPage = 0; // 블록 시작번호
			endPage = 0; // 블록 종료번호
		}
		else
		{
			// 전체 페이지 수 설정
			// 전체 페이지 수 = 전체 글 수 / 한 화면에 보여질 목록의 행 수
			this.totalPages = this.total / size;
			
			// 나머지가 있다면, 페이지를 1 증가
			
		}
	}
}
