package kr.or.ddit.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import kr.or.ddit.service.ArticleService;
import kr.or.ddit.service.CustomUser;
import kr.or.ddit.vo.ArticleVO;
import kr.or.ddit.vo.UsersVO;
import lombok.extern.slf4j.Slf4j;

/**
 * 블로그 게시글 View 관련 요청을 처리하는 컨트롤러
 * - 모든 요청 URL은 /articles 로 시작
 * - 화면(JSP) 포워딩 역할만 담당 (데이터 처리는 ArticleService에 위임)
 */
@Controller
@RequestMapping("/articles")
@Slf4j
public class BlogViewController
{

	/** DI(의존성 주입) / IoC(제어의 역전) : Spring이 ArticleService 구현체를 자동으로 주입 */
	@Autowired
	ArticleService articleService;

	// ─────────────────────────────────────────────
	// [1] 게시글 목록 화면
	// GET /articles/list → article/articleList.jsp
	//
	// Authentication : Spring Security가 관리하는 인증 객체
	// └ auth.getPrincipal() → CustomUser (UserDetails 구현체)
	// └ customUser.getUsersVO() → 실제 회원 정보(UsersVO)
	// Principal : 로그인한 사용자의 이름(email)만 꺼낼 때 사용
	// └ principal.getName() → 로그인 시 사용한 이메일(username)
	//
	// ※ auth == null 이면 비로그인 상태 → 로그 생략
	// ─────────────────────────────────────────────
	@GetMapping("/list")
	public String list(Authentication auth, Principal principal)
	{

		if (auth != null)
		{
			// CustomUser : UserDetails를 구현한 우리 프로젝트의 인증 사용자 클래스
			CustomUser customUser = (CustomUser) auth.getPrincipal();
			UsersVO usersVO = customUser.getUsersVO(); // DB에서 가져온 회원 정보
			log.info("list - usersVO : {}", usersVO);

			// Principal.getName() == UsernamePasswordAuthenticationToken의 name (= 이메일)
			String email = principal.getName();
			log.info("list - email : {}", email);
		}

		return "article/articleList"; // JSP 포워딩
	}

	// ─────────────────────────────────────────────
	// [2] 게시글 작성 / 수정 폼 화면
	// GET /articles/new-article → article/newArticle.jsp
	//
	// ※ 현재는 '신규 작성' 모드만 구현된 상태
	// 추후 id 파라미터를 받아 '수정 모드'도 지원할 예정
	// ─────────────────────────────────────────────
	//@PreAuthorize("hasRole('ROLE_ADMIN')") // 메소드 실행 전 권한체크
	@PreAuthorize("isAuthenticated()")
	@GetMapping("/new-article")
	public String newArticle(Model model)
	{

		// [신규 작성 모드]
		// <form:form> 태그가 commandName(모델 객체)을 필요로 하므로,
		// 빈 ArticleVO 객체를 미리 model에 넣어 NullPointerException 방지
		model.addAttribute("articleVO", new ArticleVO(null, null));

		/*
		 * TODO: [수정 모드] - 추후 구현 예정
		 * - @RequestParam(required=false) Long id 파라미터 추가 필요
		 * - id != null 이면 DB에서 기존 글 조회 후 model에 담기
		 *   → JSP 입력창에 기존 제목/내용이 미리 채워진 상태로 폼이 열림
		 *
		 * 예시:
		 * if (id != null) {
		 *     ArticleVO articleVO = articleService.getArticle(id);
		 *     model.addAttribute("articleVO", articleVO);
		 * }
		 */

		return "article/newArticle"; // 신규 작성 · 수정 공용 폼 JSP
	}

	// ─────────────────────────────────────────────
	// [3] 게시글 상세 화면
	// GET /articles/{id} 예) /articles/7 → 7번 글 상세
	// 경로변수 {id} → @PathVariable → 매개변수 id
	// ─────────────────────────────────────────────
	@GetMapping("/{id}")
	public String getArticle(@PathVariable Long id, Model model, Authentication auth, Principal principal)
	{

		log.info("getArticle - 요청 id : {}", id);

		// 로그인 시 실행
		if (auth != null)
		{
			// 1. auth 이용 사용자 정보 보기
			// CustomUser의 객체 = principal
			CustomUser customUser = (CustomUser) auth.getPrincipal();
			UsersVO usersVO = customUser.getUsersVO(); // 로그인 한 사용자 정보
			log.info("getArticle-> usersVO : {}", usersVO);

			// 2. principal 이용 사용자 정보 보기(username : 로그인 아이디 만 주로)
			String email = principal.getName();
			log.info("getArticle->email : {}", email);
		}

		// DB 조회: SELECT * FROM ARTICLE WHERE ID = #{id}
		ArticleVO articleVO = articleService.getArticle(id);
		log.info("getArticle-> 조회 결과 : {}", articleVO);

		model.addAttribute("articleVO", articleVO); // JSP에 데이터 전달

		return "article/article"; // JSP 포워딩
	}

}
