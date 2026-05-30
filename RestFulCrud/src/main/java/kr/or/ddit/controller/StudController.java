package kr.or.ddit.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.extern.slf4j.Slf4j;

@RequestMapping("/stud")
@Slf4j
@Controller
//[학생게시판]
public class StudController
{
	// [목록] - 모두 접근 가능
	@GetMapping("/list")
	public String list()
	{
		return "stud/list";
	}

	// [글 등록] - 학생만 접근 가능
	//@Secured({"ROLE_ADMIN","ROLE_MEMBER"})
	//@PreAuthorize("hasRole('ROLE_ADMIN') or hasRole('ROLE_MEMBER')")
	@PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_MEMBER')")
	@GetMapping("/regist")
	public String regist()
	{
		return "stud/regist";
	}
}
