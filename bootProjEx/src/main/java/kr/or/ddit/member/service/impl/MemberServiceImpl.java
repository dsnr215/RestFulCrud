package kr.or.ddit.member.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kr.or.ddit.member.mapper.MemberMapper;
import kr.or.ddit.member.service.MemberService;
import kr.or.ddit.member.vo.MemberVO;

@Service
public class MemberServiceImpl implements MemberService
{
	@Autowired
	MemberMapper memMapper;

	@Override
	public int createPost(MemberVO memberVO)
	{
		return this.memMapper.createPost(memberVO);
	}

	@Override
	public MemberVO detail(String memId)
	{
		return this.memMapper.detail(memId);
	}

	@Override
	public int update(MemberVO memberVO)
	{
		return this.memMapper.update(memberVO);
	}

	@Override
	public int delete(String memId)
	{
		return this.memMapper.delete(memId);
	}

	@Override
	public List<MemberVO> list(Map<String, Object> map)
	{
		return this.memMapper.list(map);
	}

	@Override
	public int totalList(Map<String, Object> map)
	{
		return this.memMapper.totalList(map);
	}

}
