package kr.or.ddit.service;

import java.util.List;

import kr.or.ddit.vo.ProductVO;

public interface ProductService {

	/**
	 * 상품 목록 
	 * @return List<ProductVO>
	 */
	public List<ProductVO> products();

	/** 상품 등록
	 * @param productVO
	 * @return int
	 */
	public int processAddProduct(ProductVO productVO);

	/** 상품 상세
	 * @param String
	 * @return ProductVO
	 */
	public ProductVO product(String productId);

	/** 상품 수정 실행
	 * @param productVO
	 * @return int
	 */
	public int processEditProduct(ProductVO productVO);

	/** 상품 삭제 실행
	 * @param productVO
	 * @return int
	 */
	public int processDeleteProduct(ProductVO productVO);
	
}
