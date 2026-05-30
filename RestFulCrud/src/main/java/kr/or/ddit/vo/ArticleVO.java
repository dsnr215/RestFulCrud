package kr.or.ddit.vo;

import java.util.Date;

import lombok.Data;

@Data
public class ArticleVO
{
	private int id;
	private String title;
	private String content;
	private Date createdAt;// 날짜형
	private String createdAtStr;// 날짜형 문자
	private String email;

	// 기본생성자(Shift + Alt + s)
	public ArticleVO(String title, String content)
	{
		this.title = title;
		this.content = content;
	}

}
