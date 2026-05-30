package kr.or.ddit.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import kr.or.ddit.mapper.UsersMapper;
import kr.or.ddit.service.UserService;
import kr.or.ddit.util.UploadController;
import kr.or.ddit.vo.UsersVO;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class UserServiceImpl implements UserService
{
	@Autowired
	UsersMapper usersMapper;
	@Autowired
	UploadController uploadController;

	@Override
	public UsersVO findByEmail(String email)
	{
		return this.usersMapper.findByEmail(email);
	}

	/** [프로필 이미지 변경]
	 * 1. 파일업로드 + FILE_GROUP(1행 INSERT) + FILE_DETAIL(1행 INSERT)
	 * 2. UPDATE USERS
	 *    SET    FILE_GROUP_NO = 20260522001
	 *    WHERE  EMAIL = 'admin@test.com'
	 */
	public int profile(UsersVO usersVO)
	{
		MultipartFile uploadFile = usersVO.getUploadFile();

		// 1. 파일 업로드
		long fileGroupNo = this.uploadController.singleFileUpload(uploadFile);
		log.info("profile-> fileGroupNo : {}", fileGroupNo);

		usersVO.setFileGroupNo(fileGroupNo);

		// 2. update users
		int result = this.usersMapper.profile(usersVO);

		return result;
	}
}
