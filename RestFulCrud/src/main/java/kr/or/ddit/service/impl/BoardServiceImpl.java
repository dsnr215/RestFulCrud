package kr.or.ddit.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kr.or.ddit.mapper.BoardMapper;
import kr.or.ddit.service.BoardService;
import kr.or.ddit.vo.BoardVO;

@Service
public class BoardServiceImpl implements BoardService
{
	@Autowired
	BoardMapper boardMapper;

	@Override
	public List<BoardVO> brdListRead()
	{
		return boardMapper.brdListRead();
	}

	@Override
	public BoardVO brdDetailRead(int brdNo)
	{
		return boardMapper.brdDetailRead(brdNo);
	}

	@Override
	public int brdCreate(BoardVO boardVO)
	{
		return boardMapper.brdCreate(boardVO);
	}

	@Override
	public int brdUpdate(BoardVO boardVO)
	{
		return boardMapper.brdUpdate(boardVO);
	}

	@Override
	public int brdDelete(int brdNo)
	{
		return boardMapper.brdDelete(brdNo);
	}

}
