package kr.or.ddit.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import kr.or.ddit.service.BookService;
import kr.or.ddit.vo.BookVO;
import lombok.extern.slf4j.Slf4j;

//클리스 레벨에서 요청 매핑
@RequestMapping("/jstl")
@Slf4j
@Controller
public class JstlController {
	
	//D.I / IoC
	@Autowired
	BookService bookService;

	/* [JSTL - JSP Standard Tag Library 01]
	 * 요청URI : /jstl/jstlEx01
	 * 요청파라미터 : 
	 * 요청방식 : get
	 */
	@GetMapping("/jstlEx01") //메서드 레벨에서 요청 매핑
	public String jstlEx01(Model model) {
		
		//Controller에서 전달받은 과일 목록 배열(변수명: fruitList)이 있습니다. 
		List<String> fruitList = new ArrayList<String>();
		fruitList.add("사과");
		fruitList.add("귤");
		fruitList.add("바나나");
		//fruitList[사과, 귤, 바나나]
		log.info("jstlEx01->fruitList : {}",fruitList);
		
		model.addAttribute("fruitList", fruitList);
		
		//forwarding : jsp 응답
		return "jstl/jstlEx01";
	}//end jstlEx01
	
	/* [JSTL - JSP Standard Tag Library 02]
	 * 요청URI : /jstl/jstlEx02
	 * 요청파라미터 : 
	 * 요청방식 : get
	 */
	@GetMapping("/jstlEx02") //메서드 레벨에서 요청 매핑
	public String jstlEx02(Model model) {
		
		//Controller에서 전달받은 과일 목록 배열(변수명: fruitList)이 있습니다. 
		List<String> fruitList = new ArrayList<String>();
		fruitList.add("사과");
		fruitList.add("귤");
		fruitList.add("바나나");
		//fruitList[사과, 귤, 바나나]
		log.info("jstlEx02->fruitList : {}",fruitList);
		
		model.addAttribute("fruitList", fruitList);
		
		Map<String,Object> map = new HashMap<String,Object>();
		map.put("currentPage", 1);
		map.put("keyword", "");
		List<BookVO> boardList = this.bookService.list(map);
		log.info("jstlEx02->boardList : {}", boardList);
		
		model.addAttribute("boardList", boardList);
		
		//문제 3)
		Map<String,Object> userMap = new HashMap<String,Object>();
		//(예: key="name", value="홍길동"). 
		userMap.put("name", "홍길동");
		userMap.put("age", 22);
		userMap.put("location", "대전");
		
		//userMap{name=홍길동, location=대전, age=22}
		//Map : HashTable(구버전. 잘 안씀) HashMap(순서 보장x) SortedMap(key값 기준으로 자동 정렬) 모두 중복이 안 됨
		log.info("jstlEx02->userMap : {}", userMap);
		
		model.addAttribute("userMap", userMap);
		
		//문제 4)
		//문자열 리스트 tagList (예: ["자바", "스프링", "JSP"])
		List<String> tagList = new ArrayList<String>();
		tagList.add("자바");
		tagList.add("스프링");
		tagList.add("JSP");
		//tagList[자바,스프링,JSP]
		log.info("jstlEx02->tagList : {}", tagList);
		
		model.addAttribute("tagList", tagList);
				
		//forwarding : jsp 응답
		return "jstl/jstlEx02";
	}//end jstlEx02
	
}







