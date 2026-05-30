package kr.or.ddit.member.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import kr.or.ddit.member.service.MemberService;
import kr.or.ddit.member.util.ArticlePage;
import kr.or.ddit.member.vo.MemberVO;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class MemberController
{
	@Autowired
	MemberService memService;

	// GET /insert -> 도서 등록 폼 표시
	// @RequestMapping: URL과 HTTP 메서드를 함께 지정 - GET/POST 모두 하나의 어노테이션으로 담당
	@RequestMapping(value = "/create", method = RequestMethod.GET)
	public ModelAndView create()
	{
		// ModelAndView: 데이터(Model)와 뷰 이름(View)을 함께 반환하는 객체
		ModelAndView mav = new ModelAndView();

		// forwarding(JSP 응답) 처리
		// setViewName: JSP 데이터파일 경로지정
		// - prefix/sulffix 와 조합되어 전체 경로 완성(/WEB-INF/views/book/insert.jsp)
		mav.setViewName("member/create"); // views > member > create.jsp

		return mav;
	}

	/** [등록]
	 * 
	 * @URI /create
	 * @요청방식 post
	 * @param memVO
	 * @param mav
	 * 
	 * @return mav
	 */
	@RequestMapping(value = "/create", method = RequestMethod.POST)
	public ModelAndView createPost(MemberVO memVO, ModelAndView mav)
	{
		// memVO 확인
		log.info("createPost-> memVO : {}", memVO);

		// 데이터 입력 성공여부 확인
		int createRes = this.memService.createPost(memVO);
		log.info("createPost-> createRes : {}", createRes);

		// 등록 실패: 등록 화면으로 재이동
		if (createRes > 0)
			mav.setViewName("redirect:/detail?memId=" + memVO.getMemId());
		// 등록 성공: 등록한 id의 상세페이지로 이동
		else
			mav.setViewName("redirect:/create"); // mav: model(데이터) + view(jsp경로)

		return mav;
	}

	/** [상세]
	 * 
	 * @URI /detail?memId=#{memId}
	 * @요청방식 get
	 * @param memId
	 * @param mav
	 * 
	 * @return mav
	 */
	@RequestMapping(value = "/detail", method = RequestMethod.GET)
	public ModelAndView detail(@RequestParam(value = "memId", required = true) String memId, ModelAndView mav)
	{
		// @RequestParam: URL의 쿼리 파라미터 ?memId=값 을 memId 변수에 자동으로 담아줌
		// required = true: memId가 없으면 400 에러

		log.info("detail-> memId : {}", memId);

		MemberVO memVO = this.memService.detail(memId);

		// mav 에 뷰(jsp)로 전달할 데이터를 담음
		mav.addObject("memberVO", memVO);
		// forwarding(jsp응답)
		mav.setViewName("member/detail");

		return mav;
	}

	/** [수정-GET]
	 * 
	 * @URI /update?memId=#{memId}
	 * @요청방식 get
	 * @param memId
	 * @param mav
	 * 
	 * @return mav
	 */
	@RequestMapping(value = "/update", method = RequestMethod.GET)
	public ModelAndView update(@RequestParam(value = "memId", required = true) String memId, ModelAndView mav)
	{
		// param memId 확인
		log.info("update(GET)-> memId : {}", memId);

		// 상세 글 가져오기
		MemberVO memVO = this.memService.detail(memId);
		log.info("update(GET)-> memVO : {}", memVO);

		// ModelAndView 타입 객체 mav 에 뷰(update.jsp)로 전달할 데이터를 담음
		mav.addObject("memberVO", memVO);
		mav.setViewName("member/update");

		return mav;
	}

	/** [수정-POST]
	 * 
	 * @param memVO
	 * @param mav
	 * @return
	 */
	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public ModelAndView update(MemberVO memVO, ModelAndView mav)
	{
		// param memVO 확인
		log.info("update(POST)-> memVO : {}", memVO);

		// 실행 결과 저장
		int res = this.memService.update(memVO);
		log.info("update-> res : {}", res);

		// 성공
		if (res > 0)
			mav.setViewName("redirect:/detail?memId=" + memVO.getMemId());
		// 실패
		else
			mav.setViewName("redirect:/update?memId=" + memVO.getMemId());

		return mav;
	}

	/** [삭제]
	 * 
	 * @param memId
	 * @param mav
	 * @return mav
	 */
	@RequestMapping(value = "/delete", method = RequestMethod.POST)
	public ModelAndView delete(String memId, ModelAndView mav)
	{
		// param memId 확인
		log.info("delete-> memId : {}", memId);

		// 실행 결과 저장
		int res = this.memService.delete(memId);
		log.info("delete-> res : {}", res);

		// 성공
		if (res > 0)
			mav.setViewName("redirect:/list");
		// 실패
		else
			mav.setViewName("redirect:/detail?memId=" + memId);

		return mav;
	}

	
	@RequestMapping(value="/list")
	public ModelAndView list(ModelAndView mav,
			@RequestParam(value = "currentPage", required = false, defaultValue = "1") int currentPage,
			@RequestParam(value = "mode", required = false, defaultValue = "") String mode,
			@RequestParam(value = "keyword", required = false, defaultValue = "") String keyword)
	{
		return mav;
	}
}
