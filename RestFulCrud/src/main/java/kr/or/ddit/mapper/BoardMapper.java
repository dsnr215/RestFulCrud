package kr.or.ddit.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

import kr.or.ddit.vo.BoardVO;

@Mapper
public interface BoardMapper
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
