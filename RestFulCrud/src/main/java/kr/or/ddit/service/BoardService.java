package kr.or.ddit.service;

import java.util.List;

import kr.or.ddit.vo.BoardVO;

public interface BoardService
{
	// 전체 목록 조회
	public List<BoardVO> brdListRead();

	// 상세 조회
	public BoardVO brdDetailRead(int brdNo);

	// 등록
	public int brdCreate(BoardVO boardVO);

	// 수정
	public int brdUpdate(BoardVO boardVO);

	// 삭제
	public int brdDelete(int brdNo);
}
