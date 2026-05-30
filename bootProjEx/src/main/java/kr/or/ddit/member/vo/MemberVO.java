package kr.or.ddit.member.vo;

import java.sql.Date;

import lombok.Data;

@Data
public class MemberVO
{
	// @formatter:off
	private int rnum;       // RNUM
	private String memId; 	// MEM_ID
	private String memName; // MEM_NAME
	private String memTel;  // MEM_TEL
	private String memAddr; // MEM_ADDR
	// @formatter:on
}
