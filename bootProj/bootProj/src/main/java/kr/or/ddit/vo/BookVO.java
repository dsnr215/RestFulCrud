package kr.or.ddit.vo;

import java.util.Date;

import org.springframework.web.multipart.MultipartFile;

import lombok.Data;

//자바빈 클래스 : 자바빈 규약(프로퍼티, 기본생성자, getter/setter메서드)을 지키는 클래스
@Data
public class BookVO {
	//프로퍼티
	private int    rnum;//행번호
	private int    bookId; //도서 아이디(BOOK_ID)
	private String title; //제목
	private String category; //카테고리
	private int    price;	//가격
	private String contents;	//도서 내용
	private Date   insertDate;	//등록 일자(INSERT_DATE)
	private MultipartFile[] uploadFiles; //스프링 파일 객체 타입 배열
	private Long   fileGroupNo; //파일 그룹 번호
	
	//중첩된 자바빈
	//BOOK : FILE_GROUP = 1 : 1
	private FileGroupVO fileGroupVO;
	
	//기본 생성자
	//public BookVO() {}

	//getter/setter 메서드
	/*
	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public String getContents() {
		return contents;
	}

	public void setContents(String contents) {
		this.contents = contents;
	}

	@Override
	public String toString() {
		return "BookVO [title=" + title + ", category=" + category + ", price=" + price + ", contents=" + contents
				+ "]";
	}
	*/
	
}
