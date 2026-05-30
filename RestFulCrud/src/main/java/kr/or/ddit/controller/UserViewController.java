package kr.or.ddit.controller;

import java.io.IOException;
import java.security.Principal;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletResponse;
import kr.or.ddit.mapper.UsersMapper;
import kr.or.ddit.service.CustomUser;
import kr.or.ddit.service.UserService;
import kr.or.ddit.vo.UsersVO;
import lombok.extern.slf4j.Slf4j;

/**
 * 로그인 / 회원가입 화면 요청을 처리하는 컨트롤러
 * 뷰 리졸버 : /WEB-INF/views/ + {viewName} + .jsp 로 조립 후 포워딩
 */
@Controller
@Slf4j
public class UserViewController
{
	@Autowired
	UserService userService;

	// 로그인 쿼리 실행용
	@Autowired
	UsersMapper usersMapper;

	/**
	 * SecurityConfig에서 @Bean으로 등록한 BCryptPasswordEncoder DI
	 * → 비밀번호 단방향 암호화에 사용
	 */
	@Autowired
	BCryptPasswordEncoder bCryptPasswordEncoder;

	// ─────────────────────────────────────────────
	// GET /login → login.jsp
	// ※ 개발 중 비밀번호 인코딩 테스트용 로그 포함
	// (실제 서비스 시 제거 필요)
	// ─────────────────────────────────────────────
	@GetMapping("/login")
	public String login()
	{
		String password = "java";
		log.info("login - password : {}", password);
		log.info("login - 인코딩 password : {}", bCryptPasswordEncoder.encode(password));

		return "login";
	}

	// ─────────────────────────────────────────────
	// GET /signup → signup.jsp
	// ─────────────────────────────────────────────
	@GetMapping("/signup")
	public String signup()
	{
		return "signup";
	}

	/** [마이페이지]
	 * 요청URI : /mypage
	 * 요청파라미터 : 
	 * 요청방식 : get
	 */
	@GetMapping("/mypage")
	public String mypage(Authentication auth, HttpServletResponse response)
	{
		if (auth != null)
		{
			// 인증객체(auth)로부터 로그인 된 사용자 정보(userVO) 꺼내기
			CustomUser customUser = (CustomUser) auth.getPrincipal();
			UsersVO usersVO = customUser.getUsersVO();

			log.info("mypage - usersVO : {}", usersVO);
		}
		else
		{
			return "redirect:/login";
		}

		// forwarding : jsp 응답
		return "mypage";
	}

	/* [프로필 이미지 변경 : 파일업로드, DB작업]
	요청URI : /mypage/profile
	요청파라미터 : formData{uploadFile=파일객체}
	요청방식 : post
	
	formData : RequestBody를 쓰지 않음
	JSON String : RequestBody를 쓴다
	
	일반Controller의 경우 비동기 방식은 Responsebody를 필수로 써야함
	Object map{result=1} => ResponseBody => JSON String{result:1}
	*/
	@ResponseBody
	@PostMapping("/mypage/profile")
	public Map<String, Object> profile(MultipartFile uploadFile, Principal principal, Authentication auth)
	{
		log.info("profile-> uploadFile : {}", uploadFile);

		CustomUser customUser = (CustomUser) auth.getPrincipal();
		UsersVO usersVO = customUser.getUsersVO();
		log.info("profile-> usersVO : {}", usersVO);

		/*
		 * 1. 파일업로드 + FILE_GROUP(1행 insert) + FILE_DETAIL(1행 insert)
		 * 2. update users
		 * 	  set	file_group_no = 202605220011
		 * 	  where email = 'admin@test.com'
		 */
		usersVO.setUploadFile(uploadFile);
		int result = this.userService.profile(usersVO);

		// 1. 업데이트 된 최신 UsersVO 정보를 다시 조회
		UsersVO newUsersVO = this.usersMapper.findByEmail(usersVO.getEmail());
		log.info("profile-> newUsersVO : {}", newUsersVO);

		// 2. 최신 UsersVO 객체를 담아서 새로운 CustomUser 객체를 만듦
		CustomUser newCustomUser = new CustomUser(newUsersVO);
		log.info("profile-> newCustomUser : {}", newCustomUser);

		// 3. Authentication auth : 현재 로그인 되어 있는 기존 객체

		// 4. 새로운 Authentication 토큰을 조립함
		Authentication newAuth = new UsernamePasswordAuthenticationToken(newCustomUser, auth.getCredentials(),
				newCustomUser.getAuthorities());
		log.info("profile-> newAuth : {}", newAuth);

		// 5. 스프링 시큐리티 컨텍스트(세션)에 새로운 토큰을 덮어씌움(핵심)
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("result", result);

		// 데이터 응답
		return map;
	}

}