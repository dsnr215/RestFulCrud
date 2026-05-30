package kr.or.ddit.member.service;

import java.util.List;
import java.util.Map;

import kr.or.ddit.member.vo.MemberVO;

public interface MemberService
{
	/** [회원 등록]
	 * 
	 * @param memberVO - {memId=, memName=, memTel=, memAddr=, regDt=, atchFileId=}
	 * @return int
	 */
	public int createPost(MemberVO memberVO);

	/** [회원 상세]
	 * 
	 * @param memId
	 * @return MemberVO
	 */
	public MemberVO detail(String memId);

	/** [회원 수정]
	 * 
	 * @param memId
	 * @return MemberVO
	 */
	public int update(MemberVO memberVO);

	/** [회원 삭제]
	 * 
	 * @param memId
	 * @return int
	 */
	public int delete(String memId);

	/** [목록]
	 * 
	 * @param map
	 * @return List<MemberVO>
	 */
	public List<MemberVO> list(Map<String, Object> map);

	/** [전체 행의 수]
	 * 
	 * @param map
	 * @return int
	 */
	public int totalList(Map<String, Object> map);
}
