package kr.or.ddit.service;

import java.util.List;
import java.util.Map;

import kr.or.ddit.vo.ArticleVO;
import kr.or.ddit.vo.UsersVO;

public interface UserService
{
	// email로 사용자 정보를 가져옴
	public UsersVO findByEmail(String email);

	public int profile(UsersVO usersVO);
}
