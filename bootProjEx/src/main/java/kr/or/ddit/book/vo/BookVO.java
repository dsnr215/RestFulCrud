package kr.or.ddit.book.vo;

import java.sql.Date;

import lombok.Data;

@Data
public class BookVO
{
	// @formatter:off
	private int bookId; 	 // 도서아이디(BOOK_ID)
	private String title;	 // 제목(TITLE)
	private String category; // 카테고리(CATEGORY)
	private int price;		 // 가격(PRICE)
	private String content;	 // 도서 내용(CONTENTS)
	private Date insertDate; // 등록일자(INSERT_DATE)
	// @formatter:on
}
