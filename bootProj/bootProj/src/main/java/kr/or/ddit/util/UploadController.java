package kr.or.ddit.util;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import kr.or.ddit.mapper.UploadMapper;
import kr.or.ddit.vo.FileDetailVO;
import kr.or.ddit.vo.FileGroupVO;
import lombok.extern.slf4j.Slf4j;

// 파일 업로드 & 파일 다운로드 전용 컨트롤러
// FILE_GROUP(1) : FILE_DETAIL(N) 구조로 DB에 저장
@Slf4j
@Controller
public class UploadController {

	// FILE_GROUP 테이블 INSERT -> fileGroupNo 생성 -> FILE_DETAIL 테이블 INSERT
	@Autowired
	UploadMapper uploadMapper;

	// D:/upload
	@Value("${file.uploadFolder}")
	String uploadFolder;

	// 파일의 웹 경로
	String pictureUrl = "";

	// ─────────────────────────────────────────────
	// 파일 업로드
	// ─────────────────────────────────────────────
	public Long multiFileUpload(MultipartFile[] multipartFiles) {
		log.info("multiFileUpload->multipartFiles : {}", multipartFiles);

		Long fileGroupNo = 0L;  // 파일 그룹 번호 (예: 20260429001)
		int result = 0;         // insert 결과 누적값
		int seq = 1;            // 그룹 내 파일 순번 (예: 20260429001 그룹의 1번째 파일)

		// 1. FILE_GROUP 테이블에 insert (1회 실행)
		FileGroupVO fileGroupVO = new FileGroupVO();
		// 실행 전 : fileGroupVO{fileGroupNo=0, fileRegdate=null}
		result += this.uploadMapper.insertFileGroup(fileGroupVO);
		// 실행 후 : fileGroupVO{fileGroupNo=20260429001, fileRegdate=null}
		// → selectKey 태그에 의해 fileGroupNo가 자동으로 채워짐
		fileGroupNo = fileGroupVO.getFileGroupNo();

		// MultipartFile : 스프링 프레임워크에서 제공하는 파일 객체 타입
		for (MultipartFile uploadFile : multipartFiles) {
			log.info("파일명 : " + uploadFile.getOriginalFilename());
			log.info("파일크기 : " + uploadFile.getSize());
			log.info("MIME타입 : " + uploadFile.getContentType()); // 예: image/png

			log.info("===========================================");

			// 연월일 폴더 생성 설계
			//                    D:\\upload     \\  2026\\04\\28
			File uploadPath = new File(this.uploadFolder, getFolder());

			// 연월일 폴더 생성 실행
			if (uploadPath.exists() == false) {
				uploadPath.mkdirs();
			}

			String uploadFileName = uploadFile.getOriginalFilename();

			// 같은 날 같은 이미지 업로드 시 파일 중복 방지 시작 ────────────
			// UUID : java.util.UUID → 랜덤값 생성
			UUID uuid = UUID.randomUUID();
			// 원래 파일 이름과 구분하기 위해 _ 를 붙임 (예: sdfjasd_개똥이.jpg)
			uploadFileName = uuid.toString() + "_" + uploadFileName;
			log.info("createPost->uploadFileName : {}", uploadFileName);
			// 같은 날 같은 이미지 업로드 시 파일 중복 방지 끝 ──────────────

			// saveFile 설계 : D:\\upload\\2026\\04\\28 + \\ + uuid_개똥이.jpg
			File saveFile = new File(uploadPath, uploadFileName);

			try {
				// 2. 파일 복사 실행 (설계대로)
				// 스프링파일객체.transferTo(설계)
				uploadFile.transferTo(saveFile);
			} catch (IllegalStateException | IOException e) {
				e.printStackTrace();
			}

			// 웹 경로 생성
			// getFolder()              : 2026\\04\\29
			// .replace("\\", "/")      : 2026/04/29
			// 최종 pictureUrl          : /2026/04/29/uuid_개똥이.jpg
			String pictureUrl = "/" + getFolder().replace("\\", "/") + "/" + uploadFileName;

			// 2. FILE_DETAIL 테이블에 insert (첨부파일 개수만큼 실행)
			FileDetailVO fileDetailVO = new FileDetailVO();
			fileDetailVO.setFileGroupNo(fileGroupNo);
			fileDetailVO.setFileSn(seq++);                    // 순번 세팅 후 증가 (1 → 2 → 3...)
			fileDetailVO.setFileOriginalName(uploadFileName); // UUID_파일명
			fileDetailVO.setFileSaveLocate(pictureUrl);       // 웹 경로
			fileDetailVO.setFileSize(uploadFile.getSize());
			// 확장자 추출 : lastIndexOf(".") + 1 → "." 이후 문자열 (예: jpg)
			fileDetailVO.setFileExt(
				uploadFile.getOriginalFilename()
					.substring(uploadFile.getOriginalFilename().lastIndexOf(".") + 1)
			);
			fileDetailVO.setFileMime(uploadFile.getContentType());
			fileDetailVO.setFileFancysize(makeFancySize(String.valueOf(uploadFile.getSize()))); // bytes → MB
			fileDetailVO.setFileSaveDate(null);
			fileDetailVO.setFileDowncount(0);

			result += this.uploadMapper.insertFileDetail(fileDetailVO);
		}

		return fileGroupNo;
	}
	
	/*[테이블]
    FILE_GROUP : FILE_DETAIL = 1 : N
    FILE_GROUP과 FILE_DETAIL 테이블의 중요한 컬럼 : FILE_GROUP_NO(20260429001)
     */
   public Long singleFileUpload(MultipartFile uploadFile) {
      log.info("singleFileUpload->uploadFile : {}", uploadFile);
      
      //파일 그룹 번호(20260429001) 초기화
      Long fileGroupNo = 0L;
      
      //insert 결과 누적값
      int result = 0;
      
      //ex)20260429001 그룹의 1번째 파일임을 초기화
      int seq = 1;
      
      //1. FILE_GROUP 테이블에 insert(1회 실행)
      FileGroupVO fileGroupVO = new FileGroupVO();
        //실행전 fileGroupVO{fileGroupNo=0,fileRegdate=null)
      result += this.uploadMapper.insertFileGroup(fileGroupVO);        
        //실행후 fileGroupVO{fileGroupNo=20260429001,fileRegdate=null) 왜냐하면 selectKey에 의해서..
        //selectKey 태그에 의해 fileGropuNo가 채워짐
      fileGroupNo = fileGroupVO.getFileGroupNo();
      
      //MultipartFile uploadFile : 스프링 프레임워크에서 제공하는 파일객체 타입
         log.info("파일명 : " + uploadFile.getOriginalFilename());//파일명
         log.info("파일크기 : " + uploadFile.getSize());//파일크기
         log.info("MIME타입 : " + uploadFile.getContentType());//Multipurpose Internet Mail Extensions. image/png
         
         log.info("===========================================");
         
         //연월일 폴더 생성 설계
            //                          D:\\upload        \\  2026\\04\\28
         File uploadPath = new File(this.uploadFolder        ,  getFolder());
         
         //연월일 폴더 생성 실행
         if(uploadPath.exists()==false) {
            uploadPath.mkdirs();
         }
         
         //파일명
         String uploadFileName = uploadFile.getOriginalFilename();
         
         //같은 날 같은 이미지 업로드 시 파일 중복 방지 시작----------------
            //java.util.UUID => 랜덤값 생성
         UUID uuid = UUID.randomUUID();
         
         //원래의 파일 이름과 구분하기 위해 _를 붙임(sdafjasdlfksadj_개똥이.jpg)
         uploadFileName = uuid.toString() + "_" + uploadFileName;
         log.info("createPost->uploadFileName : {}",uploadFileName);
         //같은 날 같은 이미지 업로드 시 파일 중복 방지 끝----------------
         
         //설계
            // , : \\ (파일 세퍼레이터)
            //saveFile : D:\\upload\\2026\\04\\28    +  \\ + asdfljk_개똥이.jpg
         File saveFile = new File(uploadPath         ,    uploadFileName);
         
         try {
            //2.파일 복사 실행(설계대로)
            //스프링파일객체.transferTo(설계)
            uploadFile.transferTo(saveFile);
         } catch (IllegalStateException | IOException e) {
            e.printStackTrace();
         }
         
          //웹경로
         //getFolder() : 2026\\04\\29
            //getFolder().replace("\\", "/") : 2025/02/21
            // /2025/02/21/sdaflkfdsaj_개똥이.jpg
                //localhost/upload/2026/01/27/sdaflkfdsaj_개똥이.jpg
                //       D:/upload/2026/01/27/sdaflkfdsaj_개똥이.jpg
         String pictureUrl = 
               "/" + getFolder().replace("\\", "/") + "/" + uploadFileName;
         
         //2. FILE_DETAIL 테이블에 insert(첨부파일의 개수만큼 실행)
         FileDetailVO fileDetailVO = new FileDetailVO();
          /*
             //실행전 fileGroupVO{fileGroupNo=0,fileRegdate=null)
            //실행후 fileGroupVO{fileGroupNo=20250226001,fileRegdate=null) 왜냐하면 selectKey에 의해서..
            result += this.itemMapper.insertFileGroup(fileGroupVO);
              */
         fileDetailVO.setFileGroupNo(fileGroupNo);
         fileDetailVO.setFileSn(seq++);//1 -> 세팅 -> 2
         fileDetailVO.setFileOriginalName(uploadFileName);//UUID + "_" + 파일명
         fileDetailVO.setFileSaveLocate(pictureUrl);//웹경로 /2026/04/29/sdaflkfdsaj_개똥이.jpg
         fileDetailVO.setFileSize(uploadFile.getSize());
         //sdaflkfdsaj_개똥이.jpg
         fileDetailVO.setFileExt(
               uploadFile.getOriginalFilename().substring(uploadFile.getOriginalFilename().lastIndexOf(".")+1)
         );//jpg(확장자)
         fileDetailVO.setFileMime(uploadFile.getContentType());//MIME타입
         fileDetailVO.setFileFancysize(makeFancySize(String.valueOf(uploadFile.getSize())));//bytes->MB
         fileDetailVO.setFileSaveDate(null);
         fileDetailVO.setFileDowncount(0);
         
         //FILE_DETAIL 테이블에 insert
         result += this.uploadMapper.insertFileDetail(fileDetailVO);
      
      return fileGroupNo;
   }//end singleFileUpload

	// ─────────────────────────────────────────────
	// 파일 다운로드
	// GET /download?fileName=/2026/05/04/uuid_phone01.jpg
	// ─────────────────────────────────────────────
	@RequestMapping(value = "/download", method = RequestMethod.GET)
	public ResponseEntity<Resource> download(
			@RequestParam(value = "fileName", required = true) String fileName) {

		log.info("download->fileName : {}", fileName);

		// 실제 파일 경로로 Resource 생성
		// D:\\upload + /2026/05/04/uuid_phone01.jpg
		Resource resource = new FileSystemResource(this.uploadFolder + fileName);

		// 경로를 제외한 순수 파일명 (예: uuid_phone01.jpg)
		// 사용자가 다운로드할 때 보게 될 파일명
		String resourceName = resource.getFilename();

		// 다운로드는 응답 헤더(파일명) + 응답 바디(파일 데이터)를 통해 진행
		HttpHeaders headers = new HttpHeaders();
		try {
			// Content-Disposition: attachment → 브라우저가 다운로드 창을 띄움
			// (없으면 브라우저가 이미지를 화면에 그냥 보여버림)
			// 한글 파일명 깨짐 방지 : UTF-8로 읽어서 ISO-8859-1로 변환
			headers.add("Content-Disposition",
				"attachment;filename=" + new String(resourceName.getBytes("UTF-8"), "ISO-8859-1"));
		} catch (UnsupportedEncodingException e) {
			log.info(e.getMessage());
		}

		// 응답 바디(파일 데이터) + 응답 헤더 + HTTP 200 묶어서 반환
		return new ResponseEntity<Resource>(resource, headers, HttpStatus.OK);
	}

	// ─────────────────────────────────────────────
	// 파일 크기를 읽기 쉬운 단위로 변환 (예: "1059000" → "1.01 MB")
	// ─────────────────────────────────────────────
	public String makeFancySize(String bytes) {
		log.info("bytes : " + bytes);
		String retFormat = "0";
		Double size = Double.parseDouble(bytes); // 문자열 → 실수 변환 (예: 1059000.0)

		String[] s = { "bytes", "KB", "MB", "GB", "TB", "PB" };

		if (bytes != "0") {
			// log₁₀₂₄(size) 로 단위 인덱스 계산
			System.out.println("Math.log(size) : " + Math.log(size)); // 13.872835624583544
			System.out.println("Math.log(1024) : " + Math.log(1024)); // 6.931471805599453
			int idx = (int) Math.floor(Math.log(size) / Math.log(1024)); // 2 → MB
			DecimalFormat df = new DecimalFormat("#,###.##");
			System.out.println("Math.floor(idx) : " + Math.floor(idx)); // 2.0
			double ret = (size / Math.pow(1024, Math.floor(idx)));
			System.out.println("ret : " + ret); // 1.0099...
			retFormat = df.format(ret) + " " + s[idx]; // 예: "1.01 MB"
		} else {
			retFormat += " " + s[0];
		}

		return retFormat;
	}

	// ─────────────────────────────────────────────
	// 연/월/일 폴더 경로 반환 (예: 2026\05\04)
	// ─────────────────────────────────────────────
	public String getFolder() {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		Date date = new Date();
		String str = sdf.format(date); // 예: 2026-05-04
		log.info("getFolder->str : " + str);

		// 2026-05-04 → 2026\\05\\04 (윈도우 파일 구분자로 변환)
		log.info("getFolder-> (1) : " + str.replace("-", "\\"));
		log.info("getFolder-> (2) : " + str.replace("-", File.separator));

		return str.replace("-", File.separator);
	}

}