package kr.or.ddit.member.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

import kr.or.ddit.member.vo.MemberVO;

@Mapper
public interface MemberMapper
{
	/** [등록]
	 * 
	 * @param memberVO - {memId=, memName=, memTel=, memAddr=, regDt=, atchFileId=}
	 * @return : int (insert, update, delete의 경우 int 타입으로 리턴)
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
	public int update(MemberVO memId);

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
