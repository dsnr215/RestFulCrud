package kr.or.ddit.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kr.or.ddit.mapper.ArticleMapper;
import kr.or.ddit.service.ArticleService;
import kr.or.ddit.vo.ArticleVO;

@Service
public class ArticleServiceImpl implements ArticleService {

	@Autowired
	ArticleMapper articleMapper;
	
	//ARTICLE 테이블에 insert
	@Override
	public int save(ArticleVO articleVO) {
		return this.articleMapper.save(articleVO);
	}

	//글 목록
	@Override
	public List<ArticleVO> findAll(Map<String,Object> map) {
		return this.articleMapper.findAll(map);
	}

	//글 상세
	@Override
	public ArticleVO getArticle(Long id) {
		return this.articleMapper.getArticle(id);
	}

	//글 수정 실행
	@Override
	public int updatePut(ArticleVO articleVO) {
		return this.articleMapper.updatePut(articleVO);
	}
	
	//글 삭제 실행
	@Override
	public int delete(int id) {
		return this.articleMapper.delete(id);
	}

	//행의 개수(카디널리티)
	@Override
	public int getTotal(Map<String, Object> map) {
		return this.articleMapper.getTotal(map);
	}
	
}

















