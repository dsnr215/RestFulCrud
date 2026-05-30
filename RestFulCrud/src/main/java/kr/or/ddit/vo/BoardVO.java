package kr.or.ddit.vo;

import java.sql.Date;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class BoardVO
{
	private int brdNo;
	
	@NotBlank(message = "제목은 필수입니다")
	@Size(min = 2, max = 50, message = "제목은 2~50자여야 합니다")
	private String title;
	
	@NotBlank(message = "내용은 필수입니다")
	private String content;
	
	private int writerId;
	private Date regDate;
}
