package kr.or.ddit.controller;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import kr.or.ddit.service.BookService;
import kr.or.ddit.util.ArticlePage;
import kr.or.ddit.vo.BookVO;
import lombok.extern.slf4j.Slf4j;

/*
Controller 어노테이션
개발자가 스프링 프레임워크에게 이 클래스는 웹 브라우저의 요청(request)을 받아들이는
컨트롤러야 라고 알려주는 것임
스프링 프레임워크(디자인패턴-MVC + 라이브러리-common-fileupload.jar) 이 클래스가 컨트롤러구나 라고
인지를 해서 자바빈을(java bean)으로 등록하여 관리
ex) /notice/list
*/
@Slf4j
@Controller
public class BookController {
	
	//D.I, IoC
	@Autowired
	BookService bookService;
	
	// ==========================================================
    // [Create] 책 등록 화면 열기 (GET)
	// 요청URI : /create
	// 요청파라미터 : 
	// 요청방식 : get
    // ==========================================================
    // 브라우저 주소창에 직접 치거나 링크를 누르는 것은 무조건 GET 방식입니다.
	//@GetMapping("/create")
	@RequestMapping(value="/create", method=RequestMethod.GET)
	public ModelAndView create() {
		/*
         * [ModelAndView 객체]
         * 컨트롤러가 일처리를 끝내고 화면(View-jsp)과 그 화면에 뿌려줄 데이터(Model)를 
         * 한꺼번에 담아서 반환할 수 있는 아주 유용한 '쟁반' 같은 객체입니다.
         */
		ModelAndView mav = new ModelAndView();
		
		//forwarding : jsp 응답
		// 뷰의 이름(경로)을 지정합니다. (ex: /WEB-INF/views/book/create.jsp 를 찾아감)
		mav.setViewName("book/create");
		
		return mav;
	}//end create
	
	/* [글 등록]
		요청URI : /create
		요청파라미터(HTTP파라미터,쿼리스트링) : request{title=개똥이의 모험, category=소설, price=12000,contents=내용,uploadFiles=파일객체들}
		요청방식 : post
		
		get방식 : 주소표시줄에 요청파라미터가 노출됨
		post방식 : 주소표시줄에 요청파라미터가 노출되지 않음. 주소창에 변화 없이
					데이터만 서버로 전달 됨
					
		Model : 데이터  / View : jsp 경로
		
		1. <input type="file" 					  name="uploadFiles" multiple />
		스프링 프레임워크 전용 파일 객체 타입 : MultipartFile[] uploadFiles;
		
		2. <input type="file"				   name="uploadFile" />
		스프링 프레임워크 전용 파일 객체 타입 : MultipartFile uploadFile;
	 */
	// @RequestParam Map<String, Object> map
	@RequestMapping(value="/create",method=RequestMethod.POST)
	public ModelAndView createPost(BookVO bookVO, ModelAndView mav) {
		log.info("createPost->uploadFiles : {}", bookVO.getUploadFiles());
		
        // 화면 폼에서 넘어온 데이터들(title, category, price, contents 등)을 
        // 이름표(Key)와 값(Value)의 쌍으로 이루어진 VO에 자동으로 싹 다 담아줍니다.
		//bookVO{bookId=0,title=개똥이의 모험, category=소설, price=12000,contents=내용}
		log.info("createPost->bookVO : {}", bookVO);
        
        // DB에 데이터를 넣고, 방금 추가된 책의 PK 번호(bookId)를 반환받습니다.
		int result = this.bookService.createPost(bookVO);
		log.info("createPost->result : {}", result);
		//bookVO{bookId=1,title=개똥이의 모험, category=소설, price=12000,contents=내용}
        
            if(result<1) { // DB 등록 실패: 다시 책 등록 화면으로 쫓아냅니다(새로운 URI재요청). (redirect)
            	//mav : model(데이터) + view(jsp경로)
            	mav.setViewName("redirect:/create");
            }else {// DB 등록 성공: 방금 등록한 책의 상세 페이지로 이동시킵니다.
            	mav.setViewName("redirect:/detail?bookId="+bookVO.getBookId());
            }//end if
		return mav;
	}//end createPost

	/**[도서 상세]
	 * 요청URI : /detail?bookId=1
	 * 요청파라미터 : bookId=1
	 * 요청방식 : get
	 */
	// /detail?bookId=1 : URI
	// 주소창을 통해 파라미터가 서버로 전달되는 형태를 쿼리 스트링(Query String)이라고 함
	//파라미터 목록 : bookId=1
	//{"bookId","1"}
	//@RequestParam 어노테이션에 의해 쿼리 스트링을 읽어들일 수 있음.
	//스프링은 http 메소드를 구분하지 않고 파라미터를 GET, POST 동일한 방법으로 읽을 수 있게함
	//required=true : 필수
	@RequestMapping(value="/detail",method=RequestMethod.GET)
	public ModelAndView detail(
			@RequestParam(value="bookId",required=true) int bookId,
			ModelAndView mav
			) {
		log.info("detail->bookId : {}", bookId);
		
		//[상세 글 가져오기]
		BookVO bookVO = this.bookService.detail(bookId);
		log.info("detail->bookVO : {}", bookVO);
		
		//ModelAndView 타입 객체 mav 에 뷰(detail.jsp)로 전달할 데이터를 담음
		/*
		 * 1이 들어있는 bookId변수를 Controller에서 Service(ServiceImpl)로 파라미터로 전달하면
		 * ServiceImpl의 detail 메서드에서 int타입의 매개변수 bookId가 1이라는 값을 받고 Mapper로 파라미터를 또 전달하면
		 * Mapper의 detail 메서드에서 int타입의 매개변수 bookId가 1이라는 값을 받아 매퍼xml의 id="detail"인 select 태그 내의
		 * SQL을 실행한다. 결과를 BookVO 타입의 bookVO객체로 담아 return해주면 역방향으로
		 * Mapper, Service(ServiceImpl), Controller로 return된다.
		 */
		mav.addObject("bookVO", bookVO);
		mav.setViewName("book/detail"); //views>book>detail.jsp
		
		//forwarding : jsp응답
		return mav;
	}//end detail
	
	/** [도서 수정 모드]
	 * 요청URI : /update?bookId=2
	   요청파라미터(HTTP 파라미터, 쿼리스트링) : bookId=2
	   요청방식 : get
	   
	   required=true : bookId=2(o) / 생략 불가 / bookId= (x)
	   
	   bookId=2에서 2는 숫자형 문자. 스프링에서 int 타입으로 자동 형변환 함
	 */
	@RequestMapping(value="/update",method=RequestMethod.GET)
	public ModelAndView update(
			@RequestParam(value="bookId",required=true) int bookId,
			ModelAndView mav
			) {
		log.info("update->bookId : {}", bookId);//2
		
		//[상세 글 가져오기]
		BookVO bookVO = this.bookService.detail(bookId);
		log.info("detail->bookVO : {}", bookVO);
		
		//ModelAndView 타입 객체 mav 에 뷰(update.jsp)로 전달할 데이터를 담음
		mav.addObject("bookVO", bookVO);
		mav.setViewName("book/update"); //views>book>update.jsp
		
		//forwarding : jsp응답
		return mav;
	}//end update
	
	/** [도서 수정 실행]
	 * 요청URI : /update
		요청파라미터 : request{bookId=2,title=개똥이,category=소설,price=12003,contents=내용} 
		요청방식 : post
		
		UPDATE BOOK
		SET    TITLE='개똥이',CATEGORY='소설',PRICE=12003,CONTENTS='내용'
		WHERE  BOOK_ID = 2
	 */
	@RequestMapping(value="/update",method = RequestMethod.POST)
	public ModelAndView update(BookVO bookVO, RedirectAttributes rttr,
			ModelAndView mav) {
		//bookVO{bookId=2,title=개똥이,category=소설,price=12003,contents=내용} 
		log.info("update->bookVO : {}", bookVO);
		//I/U/D의 resultType은 생략
		int result = this.bookService.update(bookVO);
		log.info("update->result : {}", result);
		
		if(result > 0) {//수정 성공
			//mav.setViewName("redirect:/detail?bookId="+bookId);
			//page, request, session, application
			//request.setAttribute("data", bookVO);
			rttr.addAttribute("message", "수정완료");//임시적으로 사용. 1회성.
			//도서 상세 URL을 재요청
			mav.setViewName("redirect:/detail?bookId="+bookVO.getBookId());
		}else {//수정 실패
			rttr.addAttribute("message", "수정실패");//임시적으로 사용. 1회성.
			mav.setViewName("redirect:/update?bookId="+bookVO.getBookId());
		}
		return mav;
	}//end update
	
	/**요청URI : /delete
		요청파라미터 : request{bookId=132}
		요청방식 : post
	 * required=true : 필수
	 */
	@RequestMapping(value="/delete",method=RequestMethod.POST)
	public ModelAndView delete(
			BookVO bookVO,
			@RequestParam(value="bookId",required=true) int bookId,
			ModelAndView mav
			) {
		//bookVO{bookId=132,title=null....}
		log.info("delete->bookVO : {}", bookVO);
		//bookId=132
		log.info("delete->bookId : {}", bookId);
		//도서 삭제(I/U/D의 resultType은 생략)
		int result = this.bookService.delete(bookId);//1
		log.info("delete->result : {}", result);
		
		//redirect 새로운 URL을 재요청
		mav.setViewName("redirect:/list");
		
		return mav;
	}
	
	/**
	 * [도서 목록 조회]
	 * 브라우저에서 아래와 같은 다양한 형태로 요청이 들어올 때 모두 이 메서드가 실행됩니다.
	 * 1) /list                (파라미터 아예 없음)
	 * 2) /list?currentPage=&mode=&keyword=   (파라미터 이름은 있는데 값이 없음)
	 * 3) /list?currentPage=3&mode=title&keyword=개똥이  (3페이지를 보여달라고 명확히 요청함)
	 * 
	 * required=false : 선택(아몰랑)
	 */
	@RequestMapping(value="/list", method=RequestMethod.GET)
	public ModelAndView list(ModelAndView mav,
	        /* * ★ [@RequestParam 상세 설명] ★
	         * 화면(URL)에서 넘어오는 쿼리 스트링(파라미터)을 자바의 변수에 쏙 넣어주는 역할을 합니다.
	         * * 1. value="currentPage"
	         * URL에서 '?currentPage=숫자' 부분의 'currentPage'라는 이름표를 찾아서 가져오라는 뜻입니다.
	         * * 2. required=false (선택 사항 여부)
	         * - true(기본값): 이 파라미터가 없으면 400 에러(Bad Request)가 발생합니다.
	         * - false: 이 파라미터가 안 넘어와도 에러를 내지 않고 유연하게 넘어갑니다. (처음 메뉴를 클릭해서 들어올 때는 페이지 번호가 없으므로 false가 필수입니다!)
	         * * 3. defaultValue="1" (기본값 설정 ★가장 중요★)
	         * 만약 파라미터가 안 넘어오거나(/list), 빈 값으로 넘어오면(/list?currentPage=) 
	         * 이 변수(currentPage)에 기본으로 "1"을 채워 넣으라는 안전장치입니다.
	         * (참고: int 타입에는 null이 들어갈 수 없으므로, defaultValue가 없으면 500 에러가 납니다.)
	         */
	        @RequestParam(value="currentPage", required=false, defaultValue="1") int currentPage,
	        @RequestParam(value="mode",required=false,defaultValue="") String mode,
	        @RequestParam(value="keyword",required=false,defaultValue="") String keyword) {
	    log.info("list->currentPage : {}",currentPage);		
	    log.info("list->mode : {}",mode);		
	    log.info("list->keyword : {}",keyword);		
	    /* Map의 종류
		 * 맵다.. 				하..     하..       쏘.. 맵다
		 * Map  			  HashMap Hashtable  SortedMap ->구현->TreeMap
		 * 순서   			  x       x                            x      
		 * 정렬   			  x       x                            o      
		 * null허용(key/value) o/o     x/x                          x/o    
		 */
	    // 1. 서비스로 보낼 맵(Map) 바구니 생성
	    Map<String,Object> map = new HashMap<String,Object>();
	    
	    // 사용자가 요청한 페이지 번호(또는 기본값 1)를 맵에 담습니다.
	    // (나중에 MyBatis 매퍼에서 LIMIT, OFFSET 등을 계산할 때 이 값을 사용하게 됩니다.)
	    map.put("currentPage", currentPage);
	    map.put("mode", mode);
	    map.put("keyword", keyword);
	    //map{currentPage=1,mode="",keyword=""}
	    log.info("list->map : {}",map);		
	    
	    // 2. DB에서 해당 페이지의 도서 목록을 가져옵니다.
	    List<BookVO> bookVOList = this.bookService.list(map);
	    
	    // 제대로 가져왔는지 콘솔에 로그를 찍어 확인합니다. (디버깅 용도)
	    log.info("list->bookVOList : {}", bookVOList);
	    
	    // 3. 화면(JSP)으로 데이터와 뷰 경로 전달
	    // JSP 파일에서 ${bookVOList} 라는 이름으로 꺼내어 반복문(<c:forEach>)을 돌릴 수 있게 담아줍니다.
	    //전체 행의 수
	    //map{currentPage=1,mode="",keyword=""}
	    int total = this.bookService.getTotal(map);
	    log.info("list->total : {}", total);
	    
	    //public ArticlePage(int total, int currentPage, int size, String keyword, List<T> content) {
	    ArticlePage<BookVO> articlePage = 
	    	new ArticlePage<BookVO>(total, currentPage, 10, null, bookVOList);
	    log.info("list->articlePage : {}",articlePage);
	    
	    mav.addObject("bookVOList", bookVOList);
	    mav.addObject("articlePage", articlePage);//페이징 처리
	    
	    // 뷰 리졸버(View Resolver)를 통해 /WEB-INF/views/book/list.jsp 를 찾아가도록 경로를 설정합니다.
	    mav.setViewName("book/list");
	    
	    // 완성된 쟁반(데이터+화면경로)을 스프링에게 반환합니다.
	    return mav;
	}
}
















