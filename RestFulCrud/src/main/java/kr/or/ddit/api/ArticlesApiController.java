package kr.or.ddit.api;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import kr.or.ddit.service.ArticleService;
import kr.or.ddit.util.ArticlePage;
import kr.or.ddit.vo.ArticleVO;
import lombok.extern.slf4j.Slf4j;

// @RestController : @Controller + @ResponseBody
// → 모든 메서드의 반환값이 JSON으로 응답됨 (뷰 경로 반환 X)
@RequestMapping("/api")
@Slf4j
@RestController
public class ArticlesApiController {

	// D.I / IoC
	@Autowired
	ArticleService articleService;

	// ─────────────────────────────────────────────
	// [글 목록]
	// GET /api/articles?currentPage=1&keyword=
	// required=false : 파라미터가 없어도 defaultValue로 동작
	// ─────────────────────────────────────────────
	@GetMapping("/articles")
	public ArticlePage<ArticleVO> articlesList(
			@RequestParam(value = "currentPage", required = false, defaultValue = "1") int currentPage,
			@RequestParam(value = "keyword", required = false, defaultValue = "") String keyword) {

		Map<String, Object> map = new HashMap<String, Object>();
		map.put("currentPage", currentPage);
		map.put("keyword", keyword);
		// map{currentPage=1, keyword=""}
		log.info("articlesList->map : {}", map);

		// ARTICLE 테이블 전체 조회
		List<ArticleVO> articleVOList = this.articleService.findAll(map);
		log.info("articlesList->articleVOList : {}", articleVOList);

		// 전체 행 수 (페이징 계산용)
		int total = this.articleService.getTotal(map);
		log.info("articlesList->total : {}", total);

		// 페이지네이션
		// ArticlePage(전체글수, 현재페이지, 한페이지당행수, 검색어, 목록, 모드)
		ArticlePage<ArticleVO> articlePage
			= new ArticlePage<ArticleVO>(total, currentPage, 3, keyword, articleVOList, "asyncronous");
		log.info("articlesList->articlePage : {}", articlePage);

		return articlePage; // RestController → JSON으로 자동 변환 후 응답
	}

	// ─────────────────────────────────────────────
	// [글 등록]
	// POST /api/articles
	// 요청 Body(JSON) → @RequestBody → ArticleVO로 변환
	// 예) {"title":"개똥이의 모험","content":"즐거운 모험"}
	// ─────────────────────────────────────────────
	@PostMapping("/articles")
	public ResponseEntity<ArticleVO> articles(@RequestBody ArticleVO articleVO) {
		// articleVO{id=0, title=제목, content=내용1, createdAt=null}
		log.info("articles->articleVO : {}", articleVO);

		// ARTICLE 테이블에 INSERT
		int result = this.articleService.save(articleVO);
		log.info("articles->result : {}", result);

		//                       응답 데이터   HTTP 상태코드 200(성공)
		return new ResponseEntity<ArticleVO>(articleVO, HttpStatus.OK);
	}

	// ─────────────────────────────────────────────
	// [글 상세]
	// GET /api/articles/{id}  예) /api/articles/7
	// 경로변수 {id} → @PathVariable → 매개변수 id
	// ─────────────────────────────────────────────
	@GetMapping("/articles/{id}")
	public ArticleVO getArticle(@PathVariable(value = "id") Long id) {
		log.info("getArticle->id : {}", id);

		// SELECT * FROM ARTICLE WHERE ID = #{id}
		ArticleVO articleVO = this.articleService.getArticle(id);
		log.info("getArticle->articleVO : {}", articleVO);

		return articleVO; // 데이터 리턴
	}

	// ─────────────────────────────────────────────
	// [글 수정]
	// PUT /api/articles/{id}/updatePut
	// 요청 Body(JSON) → @RequestBody → ArticleVO로 변환
	// 예) {"id":3,"title":"개똥이의 여행2","content":"<p>내용</p>"}
	// ─────────────────────────────────────────────
	@PutMapping("/articles/{id}/updatePut")
	public ArticleVO updatePut(
			@PathVariable(value = "id") Long id,
			@RequestBody ArticleVO articleVO) {

		log.info("updatePut->id : {}", id);
		log.info("updatePut->articleVO : {}", articleVO);

		// ARTICLE 테이블 UPDATE
		int result = this.articleService.updatePut(articleVO);
		log.info("updatePut->result : {}", result);

		// 수정 후 최신 데이터 재조회해서 반환
		articleVO = this.articleService.getArticle(id);
		log.info("updatePut->articleVO : {}", articleVO);

		return articleVO;
	}

	// ─────────────────────────────────────────────
	// [글 삭제]
	// DELETE /api/articles/{id}/delete
	// 응답 : Map → JSON {"result":1}
	// ─────────────────────────────────────────────
	@DeleteMapping("/articles/{id}/delete")
	public Map<String, Object> delete(@PathVariable(value = "id") int id) {
		log.info("delete->id : {}", id);

		// 글 삭제 실행 (1 : 성공 / 0 : 실패)
		int result = this.articleService.delete(id);

		Map<String, Object> map = new HashMap<String, Object>();
		map.put("result", result);
		// map{"result":1}
		log.info("delete->map : {}", map);

		return map; // 데이터 응답
	}

}