package kr.or.ddit.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import kr.or.ddit.mapper.ProductMapper;
import kr.or.ddit.service.ProductService;
import kr.or.ddit.util.UploadController;
import kr.or.ddit.vo.ProductVO;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	ProductMapper productMapper;
	
	//파일업로드 전용 객체 의존성 주입
	@Autowired
	UploadController uploadController;
	
	/**
	 * 상품 목록 
	 * @return List<ProductVO>
	 */
	@Override
	public List<ProductVO> products() {
		return this.productMapper.products();
	}

	/** 상품 등록
	 * @param 
		ProductVO(productId=P1251, pname=개똥이, unitPrice=12000, description=개똥이 여행, manufacturer=Apple
		, category=Smart Phone, unitsInStock=1000, condition=New, filename=null, quantity=0
		, productImage=파일객체)
	 * @return int
	 */
	@Override
	public int processAddProduct(ProductVO productVO) {
		
		int result = 0;
		
		MultipartFile[] productImage = productVO.getProductImage();
		log.info("processAddProduct->productImage : {}", productImage);		
		
		//이미지 파일을 선택했을 때에만 실행
		if(productImage!=null&&productImage[0].getOriginalFilename().length()>0) {
			//클라이언트 -> 서버로 파일업로드 + 
			//FILE_GROUP 테이블 INSERT + FILE_DETAIL 테이블 다중 INSERT
			//리턴 : Long fileGroupNo
			Long fileGroupNo = this.uploadController.multiFileUpload(productImage);
			log.info("processAddProduct->fileGroupNo : {}", fileGroupNo);
			
			productVO.setFileGroupNo(fileGroupNo);
		}//end if
		
		return this.productMapper.processAddProduct(productVO);
	}

	/** 상품 상세
	 * @param String
	 * @return ProductVO
	 */
	@Override
	public ProductVO product(String productId) {
		return this.productMapper.product(productId);
	}

	/** 상품 수정 실행
	 * @param productVO
	 * @return int
	 */
	@Override
	public int processEditProduct(ProductVO productVO) {
		return this.productMapper.processEditProduct(productVO);
	}

	/** 상품 삭제 실행
	 * @param productVO
	 * @return int
	 */
	@Override
	public int processDeleteProduct(ProductVO productVO) {
		return this.productMapper.processDeleteProduct(productVO);
	}

}
