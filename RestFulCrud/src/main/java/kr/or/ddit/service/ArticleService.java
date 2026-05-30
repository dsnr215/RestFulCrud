package kr.or.ddit.service;

import java.util.List;
import java.util.Map;

import kr.or.ddit.vo.ArticleVO;

public interface ArticleService {

	//ARTICLE 테이블에 insert
	public int save(ArticleVO articleVO);

	//SI : System Integration(통합)-개발
	//SM : System Maintenance(유지보수)
	//글 목록
	public List<ArticleVO> findAll(Map<String, Object> map);
	//글 상세
	public ArticleVO getArticle(Long id);

	//글 수정 실행
	public int updatePut(ArticleVO articleVO);

	//글 삭제 실행
	public int delete(int id);

	//행의 개수(카디널리티)
	public int getTotal(Map<String, Object> map);
	
}
