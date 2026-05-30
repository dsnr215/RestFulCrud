package kr.or.ddit.util;

import java.util.List;

import lombok.Data;

//페이징 관련 정보 + 게시글 정보
@Data
public class ArticlePage<T> {
	//전체글 수
	private int total;//272
	// 현재 페이지 번호
	private int currentPage; //1
	// 전체 페이지수 
	private int totalPages; //272(정수) / 10(정수) = 27(.2) => 27 + 1 => 28
	// 블록의 크기
	private int blockSize = 5;	//[1][2][3][4][5] [다음]
	// 블록의 시작 번호
	private int startPage;	//[1],[6],[11]...
	//블록의 종료 번호
	private int endPage;	//[5],[10],[15]...
	//검색 선택(제목, 내용..)
	private String mode = "";
	//검색어
	private String keyword = "";
	//요청URL
	private String url = "";
	//select 결과 데이터
	private List<T> content; //List<BookVO>, List<MemberVO>..
	//페이징 처리
	private String pagingarea = "";
	
	//생성자(Constructor) : 페이징 정보를 생성
	//Shift + Alt + s
	public ArticlePage(int total, int currentPage, int size, String keyword, List<T> content) {
		this.total = total;
		this.currentPage = currentPage;
		this.keyword = keyword;
		this.content = content;
		
		//전체글 수가 0이면?
		if(total==0) {
			totalPages = 0;//전체 페이지 수
			startPage = 0;//블록 시작번호
			endPage = 0; //블록 종료번호
		}else {//글이 있다면
			//전체 페이지 수   = 전체글 수   / 한 화면에 보여질 목록의 행 수
			//27(정수)       =  272(정수) /   10(정수)
			this.totalPages = this.total / size; //27
			
			//나머지(2행)가 있다면, 페이지를 1 증가
			if(this.total % size > 0) {//나머지 2
				this.totalPages++; //28페이지
			}
			
			//페이지 블록 시작번호를 구하는 공식
			// 블록시작번호   = 현재페이지     / 블록크기(5) * 블록크기 + 1
			this.startPage = this.currentPage / this.blockSize * this.blockSize + 1;
			
			//현재페이지 % 블록크기 => 0일 때 보정
			if(this.currentPage % this.blockSize == 0) {
				this.startPage -= this.blockSize;
			}
			
			//블록종료번호 = 시작페이지번호 + (블록크기 - 1)
			//[1][2][3][4][5][다음]
			this.endPage = this.startPage + (this.blockSize - 1);
			
			//종료블록번호 > 전체페이지수 => 종료블록번호에 전체페이지수로 보정
			if(this.endPage > this.totalPages) {
				this.endPage = this.totalPages;
			}
		}//end if
	}//end ArticlePage
	
}
