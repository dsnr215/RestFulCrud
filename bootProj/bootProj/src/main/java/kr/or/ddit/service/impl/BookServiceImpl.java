package kr.or.ddit.service.impl;

import java.io.File;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import kr.or.ddit.mapper.BookMapper;
import kr.or.ddit.service.BookService;
import kr.or.ddit.util.UploadController;
import kr.or.ddit.vo.BookVO;
import kr.or.ddit.vo.FileDetailVO;
import kr.or.ddit.vo.FileGroupVO;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class BookServiceImpl implements BookService {

	//D.I(난 졸려. 커피 주입) / I.C(휴머노이드야 만들어진 커피한잔 가져다줘)
	@Autowired
	BookMapper bookMapper;
	
	@Autowired
	UploadController uploadController;
	
	//file.uploadFolder=D:/upload
	@Value("${file.uploadFolder}")
	String uploadFolder;
	
	//응집도(동일 기능)는 높이고, 결합도(의존)는 낮춤
	@Override
	public int createPost(BookVO bookVO) {
		//첨부파일들
		MultipartFile[] uploadFiles = bookVO.getUploadFiles();
		log.info("createPost->uploadFiles : {}",uploadFiles);
		
		//사용자가 파일을 선택해야지만 실행
		if(uploadFiles!=null) {
			// 첫번째 파일
			if(uploadFiles[0].getOriginalFilename().length()>0) {
				//파일업로드 + FILE_GROUP 1건 INSERT + FILE_DETAIL N건 INSERT
				//FILE_GROUP : FILE_DETAIL = 1 : N
				Long fileGroupNo = this.uploadController.multiFileUpload(uploadFiles);
				log.info("createPost->fileGroupNo : {}",fileGroupNo);
				
				//bookVO에 fileGroupNo 프로퍼티 추가, BOOK테이블에 FILE_GROUP_NO 컬럼 추가
				bookVO.setFileGroupNo(fileGroupNo);
			}
		}//end if
		
		return this.bookMapper.createPost(bookVO);
	}
	

	//fancySize 리턴("1059000")	
  	public String makeFancySize(String bytes) {
  		log.info("bytes : " + bytes);
  		String retFormat = "0";
  		//숫자형문자->실수형으로 형변환(1059000)
  		Double size = Double.parseDouble(bytes);//1059000.0
  		
  		String[] s = { "bytes", "KB", "MB", "GB", "TB", "PB" };
  		
  		if (bytes != "0") {
  		  //bytes->KB
  		  //Math.log(1059000) : 13.8728
  		  //	13.8728 / 1024 : 
  			System.out.println("Math.log(size) : " + Math.log(size)); //13.872835624583544
  			System.out.println("Math.log(1024) : " + Math.log(1024)); //6.931471805599453
  		  int idx = (int) Math.floor(Math.log(size) / Math.log(1024));//2.0
  		  DecimalFormat df = new DecimalFormat("#,###.##");
  		  System.out.println("Math.floor(idx) : " + Math.floor(idx));//2.0
  		  double ret = ((size / Math.pow(1024, Math.floor(idx))));
  		  System.out.println("ret : " + ret);//1.0099411010742188
  		  retFormat = df.format(ret) + " " + s[idx];//1.01 MB
  		} else {
  		  retFormat += " " + s[0];
  		}
  		
  		return retFormat;
  	}

	//도서 상세
	@Override
	public BookVO detail(int bookId) {
		return this.bookMapper.detail(bookId);
	}

	/**[도서 수정 실행]
	 * @param bookVO{bookId=2,title=개똥이,category=소설,price=12003,contents=내용} 
	 * @return int
	 */
	@Override
	public int update(BookVO bookVO) {
		return this.bookMapper.update(bookVO);
	}

	//오버라이드 : 부모클래스의 특정 메소드를 상속받아 재정의함
	@Override
	public int delete(int bookId) {
		//					메서드 호출
		return this.bookMapper.delete(bookId);
	}

	/**[도서 목록]
	 * @return List<BookVO>
	 */
	@Override
	public List<BookVO> list(Map<String,Object> map) {
		return this.bookMapper.list(map);
	}

	/**[전체 행의 수] 
	 * @param map
	 * @return int
	 */
	@Override
	public int getTotal(Map<String, Object> map) {
		return this.bookMapper.getTotal(map);
	}

	//연 월 일 폴더 생성 메서드
	private String getFolder() {
		//2026-04-28 형식(format) 지정
        //간단 날짜 형식
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        //날짜 객체 생성(java.util 패키지)
        Date date = new Date();
        String str = sdf.format(date);//2026-04-28
        //str : 2026-04-28
        log.info("getFolder->str : {}", str);

        // '\\' : 윈도우 파일 세퍼레이터
        //str : 2026-04-28 -> 2026\\04\\28
        log.info("getFolder-> (1) : " + str.replace("-", "\\"));
        log.info("getFolder-> (2) : " + str.replace("-", File.separator));
		
		return str.replace("-", File.separator);
	}//end getFolder
}






