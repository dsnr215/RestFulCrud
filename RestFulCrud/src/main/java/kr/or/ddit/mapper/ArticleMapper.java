package kr.or.ddit.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

import kr.or.ddit.vo.ArticleVO;

//목적 : SQL 실행
@Mapper
public interface ArticleMapper {

	//ARTICLE 테이블에 insert
	public int save(ArticleVO articleVO);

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





