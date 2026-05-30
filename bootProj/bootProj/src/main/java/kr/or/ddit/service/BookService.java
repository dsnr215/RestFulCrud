package kr.or.ddit.service;

import java.util.List;
import java.util.Map;

import kr.or.ddit.vo.BookVO;

public interface BookService {
	/** [도서 등록]
	 * 파라미터 : BookVO{title=개똥이,category=소설,price=12000,contents=내용}
	 * 리턴타입 : int (insert, update, delete의 경우 int 타입으로 리턴)
	 */
	public int createPost(BookVO bookVO);

	//도서 상세
	public BookVO detail(int bookId);

	/**[도서 수정 실행]
	 * @param bookVO{bookId=2,title=개똥이,category=소설,price=12003,contents=내용} 
	 * @return int
	 */
	public int update(BookVO bookVO);
	/**[도서 삭제]
	 * @param bookId 
	 * 
	 * @return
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
}






