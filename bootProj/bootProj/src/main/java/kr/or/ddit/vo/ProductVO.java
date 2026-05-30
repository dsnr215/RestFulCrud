package kr.or.ddit.vo;

import org.springframework.web.multipart.MultipartFile;

import lombok.Data;

//자바빈 클래스(프로퍼티, 기본생성자, getter/setter메서드)
@Data
public class ProductVO {
	private String productId;
	private String pname;
	private int unitPrice;
	private String description;
	private String manufacturer;
	private String category;
	private int unitsInStock;
	private String condition;
	private String filename;
	private int quantity;
	private Long fileGroupNo;//파일 그룹 번호
	
	//스프링 프레임워크에서 제공해주는 파일객체타입의 파일들
	//<input type="file" name="productImage" 
	//id="uploadFiles" class="form-control" multiple />
	private MultipartFile[] productImage;
	
}





