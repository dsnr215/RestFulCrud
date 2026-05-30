package kr.or.ddit.vo;

import java.util.Date;
import java.util.List;

import lombok.Data;

@Data
public class FileGroupVO {
	private Long fileGroupNo;
	private Date fileRegdate;
	
	//중첩된 자바빈
	//FileGroupVO : FileDetailVO = 1 : N
	private List<FileDetailVO> fileDetailVOList;
}
