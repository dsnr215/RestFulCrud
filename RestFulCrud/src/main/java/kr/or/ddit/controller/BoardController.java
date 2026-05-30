package kr.or.ddit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import kr.or.ddit.mapper.BoardMapper;
import kr.or.ddit.service.BoardService;
import kr.or.ddit.vo.BoardVO;
import lombok.extern.slf4j.Slf4j;

/**
 * 로그인 / 회원가입 화면 요청을 처리하는 컨트롤러
 * 뷰 리졸버 : /WEB-INF/views/ + {viewName} + .jsp 로 조립 후 포워딩
 */
@RestController
@Slf4j
@RequestMapping("/board")
public class BoardController
{
	@Autowired
	BoardService boardService;

	/** [목록 조회]
	 * 
	 * @return List<BoardVO>
	 */
	@GetMapping("/list")
	public List<BoardVO> list()
	{
		return boardService.brdListRead();
	}

	/** [상세 조회]
	 * 
	 * @param brdNo
	 * @return BoardVO
	 */
	@GetMapping("/detail/{brdNo}")
	public BoardVO detail(@PathVariable(value = "brdNo")int brdNo)
	{
		return boardService.brdDetailRead(brdNo);
	}

	/** [등록 - get]
	 * 
	 * @return
	 */
	@GetMapping("/create")
	public String create()
	{
		return "board/create";
	}

	/** [등록 - post]
	 * 
	 * @param boardVO
	 * @return
	 */
	@PostMapping("/create")
	public String createPost(BoardVO boardVO)
	{
		boardService.brdCreate(boardVO);

		return "redirect:/board/list"; // 저장 후 목록으로
	}

	/** [수정]
	 * 
	 * @param boardVO
	 * @return
	 */
	@PostMapping("/update")
	public String update(BoardVO boardVO)
	{
		int result = boardService.brdUpdate(boardVO);

		return "redirect:/board/detail?brdNo=" + boardVO.getBrdNo();
	}

	/** [삭제]
	 * 
	 * @param brdNo
	 * @return
	 */
	public String delete(@RequestParam(value = "brdNo", required = true) int brdNo)
	{
		int result = boardService.brdDelete(brdNo);
		
		return "redirect:/board/list";
	}
}