package kr.or.ddit.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

import kr.or.ddit.vo.BookVO;
import kr.or.ddit.vo.FileDetailVO;
import kr.or.ddit.vo.FileGroupVO;

@Mapper
public interface BookMapper {

	/** [도서 등록]
	 * 파라미터 : BookVO{title=개똥이,category=소설,price=12000,contents=내용}
	 * 리턴타입 : int (insert, update, delete의 경우 int 타입으로 리턴)
	 */
	public int createPost(BookVO bookVO);

	/** [도서 상세] 
	 * @param bookId
	 * @return BookVO{bookId=1,title=개똥이,category=소설,price=12000,contents=내용,insertDate=2026-04-21}
	 */
	public BookVO detail(int bookId);

	/**[도서 수정 실행]
	 * @param bookVO{bookId=2,title=개똥이,category=소설,price=12003,contents=내용} 
	 * @return int
	 */
	public int update(BookVO bookVO);

	/**[도서 삭제 실행]
	 * @param bookId 
	 * @return int
	 */
	public int delete(int bookId);

	/**[도서 목록]
	 * @return List<BookVO>
	 */
	public List<BookVO> list(Map<String,Object> map);

	/**[전체 행의 수] 
	 * @param map
	 * @return int
	 */
	public int getTotal(Map<String, Object> map);
	
	/**[FILE_GROUP 테이블에 INSERT] 
	 * @param fileGroupVO
	 * @return int
	 */
	public int insertFileGroup(FileGroupVO fileGroupVO);

	/**[FILE_DETAIL 테이블에 insert) 
	 * @param fileDetailVO
	 * @return int
	 */
	public int insertFileDetail(FileDetailVO fileDetailVO);
	
}








