package kr.or.ddit.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.extern.slf4j.Slf4j;

@RequestMapping("/notice")
@Slf4j
@Controller
//[공지게시판]
public class NoticeController
{
	// [목록] - 모두 접근 가능
	@GetMapping("/list")
	public String list()
	{
		return "notice/list";
	}

	/*
   	1. @PreAuthorize (사전 검사)
   	언제? 컨트롤러의 메서드가 실행되기 직전에 권한을 검사합니다.
   	특징: 가장 많이 쓰입니다. 만약 권한이 없다면 메서드 안의 코드는 단 한 줄도 실행되지 않고 바로 403(접근 거부) 에러를 뱉어냅니다.
   	비유: 건물 입구에 서 있는 경호원. "관리자(ADMIN) 신분증 없으면 아예 못 들어갑니다!"

   	2. @PostAuthorize (사후 검사)
   	언제? 컨트롤러의 메서드가 모두 실행된 후, 결과값을 화면(또는 호출자)으로 반환하기 직전에 검사합니다.
   	특징: 메서드 내부 로직은 일단 무조건 실행됩니다. 
   		주로 데이터베이스에서 꺼내온 결과물(returnObject)의 작성자와 현재 로그인한 사용자가 일치하는지 확인할 때 씁니다. 
   		만약 권한이 없으면 결과물을 주지 않고 에러를 냅니다.
   	비유: 보관소 직원. 일단 창고(DB)에 들어가서 물건을 찾아오긴 했는데, 내주기 직전에 "어? 이거 당신 물건이 아니네요?" 하고 안 주는 상황.
   	사용 예시: @PostAuthorize("returnObject.writer == authentication.name") (가져온 글의 작성자와 로그인한 유저의 아이디가 같을 때만 조회 허용)
	 */

	// @PreAuthorize("hasRole('ROLE_ADMIN')")
	// @PreAuthorize("hasRole('ROLE_ADMIN') or hasRole('ROLE_MEMBER')")
	// 2. 공지사항 등록 - 로그인(인증) 한 관리자 또는 회원(인가)만 접근 가능
	
	// @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MEMBER')")
	// @Secured({"ROLE_MEMBER","ROLE_ADMIN"})
	// 3. 공지사항 등록 - 로그인(인증) 한 관리자 이면서 회원(인가)만 접근 가능
	
	// @PreAuthorize("hasRole('ROLE_ADMIN') and hasRole('ROLE_MEMBER')")
	// 4. 로그인한 사용자만 접근 가능(권한과 상관 없음)
	
	// @PreAuthorize("isAuthenticated()")
	// 5. 로그인 안 한 사용자가 접근 가능 -> 로그인 한 사용자는 접근 불가
	
	// @PreAuthorize("isAnonymous()")
	// 6. 누구나 접근 가능(PreAuthorize 생략)
	
	// [글 등록] - 관리자만 접근 가능
	@PreAuthorize("hasRole('ROLE_ADMIN')") // 조건 검사 후 미충족 시 인터셉트
	@GetMapping("/regist")
	public String regist()
	{
		return "notice/regist";
	}
}
