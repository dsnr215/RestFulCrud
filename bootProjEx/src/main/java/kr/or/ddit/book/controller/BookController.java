package kr.or.ddit.book.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.servlet.ModelAndView;

import lombok.extern.slf4j.Slf4j;

@Slf4j // log.info 를 사용하기 위한 어노테이션
@Controller // 컨트롤러(request 를 받아들이는) 임을 알리기 위한 어노테이션
public class BookController
{
	public ModelAndView creat()
	{
		ModelAndView mav = new ModelAndView();

		return mav;
	}
}
