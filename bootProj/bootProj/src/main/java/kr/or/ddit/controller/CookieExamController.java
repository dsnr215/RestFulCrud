package kr.or.ddit.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping("/cookies")
public class CookieExamController
{
	// [cookie01]
	@GetMapping("/cookie01")
	public String cookie01()
	{
		return "cookies/cookie01";
	}

	// [cookie01 post]
	@PostMapping("/cookie01_process")
	// @formatter:off
	public String cookie01_process(
			HttpServletRequest request, 
			@RequestParam Map<String, Object> map,
			@RequestParam(value = "id") String id, @RequestParam(value = "pw") String pw, 
			HttpServletResponse response)
	// @formatter:on
	{
		// HttpServletRequest
		String idr = request.getParameter("id");
		String pwr = request.getParameter("pw");
		log.info("cookie01_process_request-> idr: {}, pwr: {}", idr, pwr);

		// map
		if (map != null)
		{
			String idm = (String) map.get("id");
			String pwm = (String) map.get("pw");
			log.info("cookie01_process_map-> idm: {}, pwm: {}", idm, pwm);
		}

		// @reqParam value
		log.info("cookie01_process_requestParam-> id: {}, pw: {}", id, pw);

		// 계정 확인
		if (id.equals("admin") && pw.equals("1234"))
		{
			// 쿠키 객체 생성
			Cookie cookie_id = new Cookie("userID", id);
			Cookie cookie_pw = new Cookie("userPW", pw);

			// response 내장 객체를 통해 쿠키를 서버로부터 클라이언트로 리턴 받음
			response.addCookie(cookie_id);
			response.addCookie(cookie_pw);

			log.info("cookie01_process-> 쿠키 설정 성공");
		}

		return "redirect:/cookies/cookie01";
	}

	@GetMapping("/cookie02")
	public String cookie02(HttpServletRequest req, Model model)
	{
		// 모든 쿠키 정보
		Cookie[] cookies = req.getCookies();
		model.addAttribute("cookies", cookies);

		// 현재 설정된 쿠키 갯수
		log.info("cookie02->쿠키개수 : {}", cookies.length);

		// 쿠키 속성 이름
		for (int i = 0; i < cookies.length; i++)
		{
			log.info("쿠키[" + i + "] : " + cookies[i]);
			log.info("쿠키[" + i + "] 속성 명 :  : " + cookies[i].getName());
			log.info("쿠키[" + i + "] 값 : : " + cookies[i].getValue());
		}

		return "cookies/cookie01";
	}

	@GetMapping("/removeCookies")
	public String removeCookies(HttpServletRequest req, HttpServletResponse res, Model model)
	{
		// 모든 쿠키 정보
		Cookie[] cookies = req.getCookies();

		if (cookies != null)
		{
			for (Cookie i : cookies)
			{
				i.setMaxAge(0); // 쿠키 유효시간 0으로 설정 - 즉시만료
				res.addCookie(i); // 수명 만료시킨 상태로 다시 전달 - 브라우저에서 삭제됨

			}
		}
		return "redirect:/cookies/cookie02";
	}
}
