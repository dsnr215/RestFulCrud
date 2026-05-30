package kr.or.ddit.mapper;

import org.apache.ibatis.annotations.Mapper;

import kr.or.ddit.vo.FileDetailVO;
import kr.or.ddit.vo.FileGroupVO;

@Mapper
public interface UploadMapper {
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
