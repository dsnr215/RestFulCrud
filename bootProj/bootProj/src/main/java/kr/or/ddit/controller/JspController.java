package kr.or.ddit.controller;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import kr.or.ddit.vo.MemVO;
import lombok.extern.slf4j.Slf4j;

//스프링에게 이 클래스는 컨트롤러라고 알려줌
//스프링이 자바빈으로 등록(메모리에 객체로 만들어 미리 올려줌)해줌
@Slf4j
@Controller
public class JspController {
	
	/* [선언문 연습01]
	 * 요청URI : /ch02/declaration01
	 * 요청파라미터 : 
	 * 요청방식 : get
	 *
	 * GetMapping(value="/ch02/declaration01") : 속성이 value 속성 1개 -> 속성명 생략가능
	 */
	@GetMapping("/ch02/declaration01")
	public String declaration01() {
		//forwarding : jsp 응답
		return "ch02/declaration01";
	}//end declaration01
	
	/* [선언문 연습02]
	 * 요청URI : /ch02/declaration02
	 * 요청파라미터 : 
	 * 요청방식 : get
	 *
	 * GetMapping(value="/ch02/declaration02") : 속성이 value 속성 1개 -> 속성명 생략가능
	 */
	@GetMapping("/ch02/declaration02")
	public String declaration02() {
		//forwarding : jsp 응답
		return "ch02/declaration02";
	}//end declaration02
	
	/* [스크립틀릿 연습01]
	 * 요청URI : /ch02/scriptlet01
	 * 요청파라미터 : 
	 * 요청방식 : get
	 */
	@GetMapping("/ch02/scriptlet01")
	public String scriptlet01() {
		//forwarding : jsp 응답
		return "ch02/scriptlet01";
	}//end scriptlet01
	
	/* [스크립틀릿 연습02]
	 * 요청URI : /ch02/scriptlet02
	 * 요청파라미터 : 
	 * 요청방식 : get
	 */
	@GetMapping("/ch02/scriptlet02")
	public String scriptlet02() {
		//forwarding : jsp 응답
		return "ch02/scriptlet02";
	}//end scriptlet02
	
	/* [스크립틀릿 연습03]
	 * 요청URI : /ch02/scriptlet03
	 * 요청파라미터 : 
	 * 요청방식 : get
	 */
	@GetMapping("/ch02/scriptlet03")
	public String scriptlet03() {
		//forwarding : jsp 응답
		return "ch02/scriptlet03";
	}//end scriptlet03
	
	/* [표현문 연습01]
	 * 요청URI : /ch02/expression01
	 * 요청파라미터 : 
	 * 요청방식 : get
	 */
	@GetMapping("/ch02/expression01")
	public String expression01() {
		//forwarding : jsp 응답
		return "ch02/expression01";
	}//end expression01
	
	/* [쇼핑몰 시작페이지]
	 * 요청URI : /welcome
	 * 요청파라미터 : 
	 * 요청방식 : get
	 */
	@GetMapping("/welcome")
	public String welcome() {
		//forwarding : jsp 응답
		return "welcome";
	}//end welcome
	
	/* [include연습01]
	 * 요청URI : /ch03/include01
	 * 요청파라미터 : 
	 * 요청방식 : get
	 */
	@GetMapping("/ch03/include01")
	public String include01() {
		//forwarding : jsp 응답
		return "ch03/include01";
	}//end include01
	
	/* [include연습02]
	 * 요청URI : /ch03/include02
	 * 요청파라미터 : 
	 * 요청방식 : get
	 */
	@GetMapping("/ch03/include02")
	public String include02() {
		//forwarding : jsp 응답
		return "ch03/include02";
	}//end include02
	
	/* [validation연습01]
	 * 요청URI : /ch08/validation01
	 * 요청파라미터 : 
	 * 요청방식 : get
	 */
	@GetMapping("/ch08/validation01")
	public String validation01() {
		//forwarding : jsp 응답
		return "ch08/validation01";
	}//end include08
	
	/* [validation연습02]
	 * 요청URI : /ch08/validation02
	 * 요청파라미터 : 
	 * 요청방식 : get
	 */
	@GetMapping("/ch08/validation02")
	public String validation02() {
		//forwarding : jsp 응답
		return "ch08/validation02";
	}//end validation02
	
	/**
	 * 요청URI : /ch08/validation02_process
	 * 요청파라미터 : request{id=a001,passwd=java}
	 * 요청방식 : post
	 * 
	 * 요청파라미터를 map 매개변수로 받으려 한다면 꼭! RequestParam 애너테이션을 써야함
	 * 🚨 핵심 원인: "스프링의 오해 (동명이인)"
		스프링 MVC에서 Map은 두 가지 완전히 다른 역할로 사용될 수 있습니다.
		1. 화면(JSP)으로 데이터를 보낼 때 사용하는 'Model(모델)' 역할의 빈 바구니
		2. 클라이언트(브라우저)가 보낸 '파라미터'를 담아오는 바구니
		스프링은 컨트롤러 메서드의 매개변수에 어노테이션 없이 그냥 Map이 적혀 있으면, 
		무조건 1번(화면으로 보낼 데이터를 담을 빈 바구니)으로 인식해 버립니다!
	 */
	@PostMapping("/ch08/validation02_process")
	public String validation02_process(
			//2. 클라이언트(브라우저)가 보낸 '파라미터'를 담아오는 바구니
			@RequestParam Map<String,Object> map, 
			Model model) {
		//map : {id=a001, passwd=java}
		log.info("validation02_process->map : {}", map);
		
		//1. 화면(JSP)으로 데이터를 보낼 때 사용하는 'Model(모델)' 역할의 빈 바구니
		model.addAttribute("map", map);
		
		//redirect : 새로운 URI 재요청
		return "redirect:/ch08/validation02";
	}
	
	/* [validation연습03]
	 * 요청URI : /ch08/validation03
	 * 요청파라미터 : 
	 * 요청방식 : get
	 */
	@GetMapping("/ch08/validation03")
	public String validation03() {
		//forwarding : jsp 응답
		return "ch08/validation03";
	}//end validation03
	
	@PostMapping("/ch08/validation03_process")
	public String validation03_process(
			//2. 클라이언트(브라우저)가 보낸 '파라미터'를 담아오는 바구니
			@RequestParam Map<String,Object> map, 
			Model model) {
		//map : {id=a001, passwd=java}
		log.info("validation03_process->map : {}", map);
		
		//1. 화면(JSP)으로 데이터를 보낼 때 사용하는 'Model(모델)' 역할의 빈 바구니
		model.addAttribute("map", map);
		
		//redirect : 새로운 URI 재요청
		return "redirect:/ch08/validation03";
	}
	
	/* [validation연습04]
	 * 요청URI : /ch08/validation04
	 * 요청파라미터 : 
	 * 요청방식 : get
	 */
	@GetMapping("/ch08/validation04")
	public String validation04() {
		//forwarding : jsp 응답
		return "ch08/validation04";
	}//end validation04
	
	/* [validation연습04_2]
	 * 요청URI : /ch08/validation04_2
	 * 요청파라미터 : 
	 * 요청방식 : get
	 */
	@GetMapping("/ch08/validation04_2")
	public String validation04_2() {
		//forwarding : jsp 응답
		return "ch08/validation04_2";
	}//end validation04_2
	
	/* [validation연습04_3]
	 * 요청URI : /ch08/validation04_3
	 * 요청파라미터 : 
	 * 요청방식 : get
	 */
	@GetMapping("/ch08/validation04_3")
	public String validation04_3() {
		//forwarding : jsp 응답
		return "ch08/validation04_3";
	}//end validation04_3
	
	/* [validation연습05]
	 * 요청URI : /ch08/validation05
	 * 요청파라미터 : 
	 * 요청방식 : get
	 */
	@GetMapping("/ch08/validation05")
	public String validation05(@ModelAttribute MemVO memVO) {
		
		memVO.setId("a001");
		memVO.setName("개똥이");
		//forwarding : jsp 응답
		return "ch08/validation05";
	}//end validation05
	
	/**
	 * 요청URI : /ch08/validation05_process
     * 요청파라미터 : request{id=a001,passwd=1234,name=개똥이,phone=010-123-1234,email=test@test.com}
     * 요청방식 : post
     * 
     * VO는 ModelAttribute 애너테이션
     * Map은 RequestParam 애너테이션
	 */
	//골뱅이Validated : 입력값 검증 기능을 활성화
	/* p.384
	  BindingResult에는 요청 파라미터의 바인딩 오류와 입력값 검증(숫자타입의 멤버변수에 문자가 옴)  
	  오류 정보가 저장됨
	   - hasErrors() : 오류 발생 시 true를 반환 
	 */
	//입력값 검증을 할 도메인 클래스(ArticleVO)에 골뱅이Validated를 지정함
	//입력값 검증 대상의 도메인 클래스 직후에 BindingResult를 정의함. 
	//BindingResult에는 요청 파라미터 데이터의 바인딩(set..) 오류와 
	// 입력값 검증 오류 정보가 저장됨
	@PostMapping("/ch08/validation05_process")
	public String validation05_process(
			@ModelAttribute @Validated MemVO memVO, 
			BindingResult result,
			@RequestParam Map<String,Object> map
			) {
		/*
		map : {id=a001, passwd=1234, name=개똥이, phone=010-123-1234, phone1=010
		, phone2=123, phone3=1234, email=chemusic12@gmail.com}
		 */
		log.info("validation05_process->map : {}", map);
		/*
		MemVO(id=a001, passwd=1234, name=개똥이, phone=010-123-1234, email=chemusic12@gmail.com)
		 */
		log.info("validation05_process->memVO : {}", memVO);
		
		log.info("result.hasErrors() : {}", result.hasErrors());
		//검증 결과 오류 발생 시
		if(result.hasErrors()) {
			//검사 결과 오류 확인
			List<ObjectError> allErrors = result.getAllErrors();
			//객체와 관련된 오류
 			List<ObjectError> globalErrors = result.getGlobalErrors(); 			
			//멤버변수와 관련된 오류
  			List<FieldError> fieldErrors = result.getFieldErrors();
  			
  			for(ObjectError objectError : allErrors) {
  				log.info("allError : " + objectError);
  			}
  			
  			for(ObjectError objectError : globalErrors) {
  				log.info("objectError : " + objectError);
  			}
  			
  			for(FieldError fieldError : fieldErrors) {
  				log.info("fieldError : " + fieldError);
  			}
  			
  			//redirect로는 안되고, forwarding으로만 됨
  			// 이때 스프링이 에러 정보가 담긴 result와 사용자가 방금 입력했던
  			//memVO 데이터를 뷰로 알아서 같이 끌고 갑니다. (데이터 유지)
  			return "ch08/validation05";
		}
		
		//redirect : 새로운 URI를 재요청
		//return "redirect:/ch08/validation05";
		
		//forwarding : jsp응답
		return "ch08/validation05";
	}
	
}//end JspController












