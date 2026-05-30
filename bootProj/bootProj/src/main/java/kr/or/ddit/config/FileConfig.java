package kr.or.ddit.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import lombok.extern.slf4j.Slf4j;

//스프링에게 설정 파일임을 알려주자
@Slf4j
@Configuration
public class FileConfig implements WebMvcConfigurer {
	/*	웹 주소와 파일의 위치 매핑
	 *  주소줄에 이렇게 쓰면 localhost/upload/2026/04/28/sfdlkfjsd_개똥이.jpg
	 *  D:/upload/2026/04/28/sfdlkfjsd_개똥이.jpg
	 * */
	
	/* [리소스 핸들러 설정: 파일 접근 경로 매핑]
	 * 목적: 웹 브라우저에서 접근하는 URL 경로와 서버의 실제 파일 저장 경로를 연결해주는 역할
	 * * 예시 시나리오:
	 * 1. 클라이언트 요청(URL): http://localhost/upload/2026/04/28/개똥이.jpg
	 * 2. 스프링의 매핑 해석: "/upload/" 패턴이네? -> 실제 경로는 "D:/upload/" 구나!
	 * 3. 실제 파일 접근: D:/upload/2026/04/28/개똥이.jpg 파일을 찾아서 전송
	 */
	//부모 메서드 재정의
	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) {
		log.info("addResourceHandlers 실행!");
		
		// 1. 웹 브라우저에서 입력할 URL 패턴 지정
		// "/upload/**" 의미: /upload/ 뒤에 오는 모든 하위 경로를 다 포함하겠다는 뜻
		registry.addResourceHandler("/upload/**")
		// 2. 실제 파일이 저장된 물리적 경로 지정 (매핑)
		// "file:///" 접두어: 로컬 파일 시스템(내 컴퓨터 하드디스크)을 가리킴
		// 주의: 윈도우 경로라도 마지막에 반드시 슬래시(/)로 끝나야 함
				.addResourceLocations("file:///D:/upload/");
	}//end addResourceHandlers
}//end FileConfig








