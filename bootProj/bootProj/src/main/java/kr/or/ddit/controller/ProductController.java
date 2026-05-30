package kr.or.ddit.controller;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.sun.net.httpserver.Request;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.or.ddit.service.CustomUser;
import kr.or.ddit.service.ProductService;
import kr.or.ddit.vo.ProductVO;
import kr.or.ddit.vo.UsersVO;
import lombok.extern.slf4j.Slf4j;

@RequestMapping("/product")
@Slf4j
@Controller
public class ProductController
{

	// D.I / IoC
	@Autowired
	ProductService productService;

	// Controller - Service - ServiceImpl - Mapper - XML - DB
	/** [상품 목록]
	 * 요청URI : /product/products 
	 * 요청파라미터 : 
	 * 요청방식 : get
	 */
	@GetMapping("/products")
	public String products(Model model)
	{

		List<ProductVO> productVOList = this.productService.products();
		log.info("products->productVOList : {}", productVOList);

		// 데이터도 함께 전달
		model.addAttribute("productVOList", productVOList);

		// forwarding : jsp응답
		return "product/products";
	}// end products

	/** [상품 등록]
	 * 요청URI : /product/addProduct
	 * 요청파라미터 : 
	 * 요청방식 : get
	 */
	@GetMapping("/addProduct")
	public String addProduct()
	{
		// forwarding : jsp 응답
		return "product/addProduct";
	}// end addProduct

	/** [상품 등록]
	 * 요청URI : /product/processAddProduct
	 * 요청파라미터 : request{productId=P1239,pname=갤럭시39,unitPrice=1200000,...
	 * 					 , productImage=파일객체}
	 * 요청방식 : post
	 * 
	 * "선생님! ProductVO 같은 건 어노테이션(ModelAttribute) 안 써도 잘만 들어가던데요?!"
	 * "여러분! 스프링은 어노테이션이 없을 때 매개변수의 타입을 보고 눈치껏 행동합니다.
		1. ProductVO, UserDTO 같은 일반 객체일 때: '아, 사용자가 만든 클래스네? 
		폼(Form)에서 넘어온 데이터를 여기에 채워 달라는 거구나!' 하고 자동으로 
		@ModelAttribute 방식을 적용해서 파라미터를 쏙쏙 넣어줍니다.
		2. Map, Model, ModelMap 일 때: '이건 스프링이 화면(JSP)과 통신할 때 쓰는 전용 객체들이잖아? 
		파라미터 받는 용도가 아니지!' 하고 텅 빈 객체를 던져줍니다.
		따라서, 스프링의 이 눈치(기본 동작)를 깨고 '아니야! 이 Map은 파라미터를 받을 거야!' 
		라고 강제로 알려주기 위해 이마에 @RequestParam 이라는 부적을 꼭 붙여주어야 하는 것입니다!"
	 */
	@PostMapping("/processAddProduct")
	public String processAddProduct(@ModelAttribute ProductVO productVO)
	{
		/*
		ProductVO(productId=P1251, pname=개똥이, unitPrice=12000, description=개똥이 여행, manufacturer=Apple
		, category=Smart Phone, unitsInStock=1000, condition=New, filename=null, quantity=0
		, productImage=파일객체)
		 */
		log.info("processAddProduct->productVO : {}", productVO);

		int result = this.productService.processAddProduct(productVO);
		log.info("processAddProduct->result : {}", result);
		/*
		ProductVO(productId=P1267, pname=개똥이, unitPrice=12000, description=개똥이 여행, manufacturer=Apple
		, category=Smart Phone, unitsInStock=1000, condition=New, filename=null, quantity=0)
		 */
		log.info("processAddProduct->productVO(후) : {}", productVO);

		// redirect : 새로운 URI를 재요청
		return "redirect:/product/addProduct";
	}

	/** [상품 상세]
	 * 요청URI : /product/product?productId=P1236
	 * 요청파라미터 : productId=P1236
	 * 요청방식 : get
	 */
	@GetMapping("/product")
	public String product(@RequestParam(value = "productId", required = true) String productId, Model model)
	{
		log.info("product->productId : {}", productId);

		ProductVO productVO = this.productService.product(productId);
		log.info("product->productVO : {}", productVO);

		model.addAttribute("productVO", productVO);

		// forwarding : jsp응답
		return "product/product";
	}// end product

	/** [상품 수정]
	 * 요청URI : /product/edit?productId=P1236
	 * 요청파라미터 : productId=P1236
	 * 요청방식 : get
	 */
	@GetMapping("/edit")
	public String edit(@RequestParam(value = "productId", required = true) String productId, Model model)
	{
		log.info("product->productId : {}", productId);

		ProductVO productVO = this.productService.product(productId);
		log.info("product->productVO : {}", productVO);

		model.addAttribute("productVO", productVO);

		// forwarding : jsp응답
		return "product/edit";
	}// end edit

	/** [상품 수정]
	 *  요청URI : /product/processEditProduct
	 *	요청파라미터 : request{productId=P1239,pname=갤럭시39,unitPrice=1200000,...}
	 *	요청방식 : post
	 *
	 *  골뱅이ModelAttribute 는 생략 가능(VO 매개변수 시 사용 가능)
	 *  
	 *  좋은 프로젝트란? 유지보수가 편한 깔끔한 코드, 안정적인 성능, 소통이 잘 되는 개발자
	 *  문제 발생 시 어떻게할까? 
	 *   - 내가 해결할 수 있는가? 이벤트(시간, 연봉을 통해 해결 가능)
	 *   - 내가 해결할 수 없는가? 이슈(시간, 인력을 통해 해결 가능)
	 */
	@PostMapping("/processEditProduct")
	public String processEditProduct(@ModelAttribute ProductVO productVO)
	{
		log.info("processEditProduct->productVO : {}", productVO);

		// 상품 수정 실행
		int result = this.productService.processEditProduct(productVO);
		log.info("processEditProduct->result : {}", result); // 1(행 수정됨)

		// 상세로 이동(새로운 URI를 재요청)
		// redirect : 새로운 URI를 재요청
		return "redirect:/product/product?productId=" + productVO.getProductId();
	}// end processEditProduct

	/** [상품 삭제]
	* 요청URI : /product/processDeleteProduct
	* 요청파라미터 : request{productId=P1239,pname=갤럭시39,unitPrice=1200000,...}
	* 요청방식 : post
	*/
	@PostMapping("/processDeleteProduct")
	public String processDeleteProduct(ProductVO productVO)
	{
		log.info("processDeleteProduct->productVO : {}", productVO);

		// 상품 삭제 실행
		int result = this.productService.processDeleteProduct(productVO);
		log.info("processDeleteProduct->result : {}", result);

		// 상세x, 목록o
		// 새로운 URI 재요청
		return "redirect:/product/products";
	}

	/** [상품 주문]
	 * @req_URI /addCart?
	 * @req_Param productId
	 * @req_Mapping post
	 * 
	 * @return redirect:/product/product?productId=#{id}
	 */
	@PostMapping("/addCart")
	public String addCart(ProductVO productVO, HttpServletRequest request)
	{
		log.info("addCart-> productVO : {}", productVO);

		String productId = productVO.getProductId();
		log.info("addCart-> productId : {}", productId);

		// 요청파라미터 값이 null이면 상품 목록으로 이동
		if (productId == null || productId.trim().equals(""))
		{
			return "redirect:/prooduct/products";
		}

		// P1234 상품이 있는지 찾아보자
		ProductVO product = this.productService.product(productId);// 상품 상세
		log.info("addCart->product : {}", product);// P1234에 해당되는 상품 객체를 리턴

		// [상품이 없음] 예외처리 페이지로 이동
		if (product == null)
			return "redirect:/product/exceptionNoProductId";

		// request객체에 들어있는 session을 가져오자
		// 장바구니(세션) => 세션의 명 : cartlist
		// session.getAttribute("cartlist") => Object
		HttpSession session = request.getSession();
		ArrayList<ProductVO> list = (ArrayList<ProductVO>) session.getAttribute("cartlist"); // 장바구니 안에 있는 상품들

		// 장바구니가 없다면 cartlist라는 세션명으로 생성
		if (list == null)
		{
			list = new ArrayList<ProductVO>();
			session.setAttribute("cartlist", list);
		}

		// 장바구니가 있다면.. 다음을 실행하자
		int cnt = 0;

		// 1) 장바구니에 P1234 상품이 이미 들어있는 경우
		// private int quantity;
		// 상품을 장바구니에 담은 개수
		// quantity를 1 증가

		// 2) 장바구니에 P1234 상품이 없는 경우
		// 장바구니에 상품을 넣어주고 quantity를 1로 처리
		// list : 장바구니에 들어있는 상품 목록
		for (int i = 0; i < list.size(); i++)
		{
			/*
			장바구니 => list => list.size() : 2
			get(0) : P1234|상품명1|3|...
			get(1) : P1235|상품명2|1|...
			 */
			/*
			파라미터로 넘어온 productId
			P1234
			 */
			if (list.get(i).getProductId().equals(productId))
			{
				// 장바구니에 이미 상품이 있더라..
				cnt++;
				list.get(i).setQuantity(list.get(i).getQuantity() + 1);
			}
		} // end for

		// 장바구니에 해당 상품이 없다면..
		if (cnt == 0)
		{
			// n번줄에서 P1234의 상품을 찾았음
			product.setQuantity(1);

			// 장바구니에 신규로 상품을 1개 담음
			list.add(product);
		}

		// 장바구니(ArrayList<ProductVO> list) 확인
		for (ProductVO vo : list)
			log.info("addCart-> vo(장바구니 상품) : {}", vo);

		return "redirect:/product/product?productId=" + productVO.getProductId();
	}

	/* [장바구니 확인]
	   요청URI : /product/cart
	   요청파라미터 : 
	   요청방식 : get
	   */
	@GetMapping("/cart")
	public String cart(HttpServletRequest request, Model model)
	{
		// 1. 세션의 고유 아이디(장바구니 번호)
		HttpSession session = request.getSession();
		String cartId = session.getId();// ASDSLFADSKJSDSADFLKJS
		log.info("cart->cartId : {}", cartId);

		// 2. 세션에서 장바구니(cartlist)를 꺼내보자. /addCart의 session.setAttribute("cartlist",
		// list)
		ArrayList<ProductVO> cartList = (ArrayList) session.getAttribute("cartlist");
		log.info("cart->cartList : {}", cartList);

		model.addAttribute("cartId", cartId);
		model.addAttribute("cartList", cartList);

		// forwarding : cart.jsp를 응답
		return "product/cart";
	}// end cart

	@GetMapping("/removeCart")
	public String removeCart(@RequestParam(value = "productId", required = true) String productId,
			HttpServletRequest request)
	{
		log.info("removeCart->productId : {}", productId);

		// productId 가 없는 경우 목록으로 이동
		if (productId == null || productId.trim().equals(""))
			return "redirect:/product/products";

		// 상품 검색
		ProductVO product = this.productService.product(productId);
		log.info("removeCart->product : {}", product);

		// 상품이 없는경우 exception
		if (product == null)
			return "redirect:/product/exceptionNoProductId";

		// 세션의 장바구니 불러오기
		HttpSession session = request.getSession();
		ArrayList<ProductVO> cartList = (ArrayList) session.getAttribute("cartlist");

		// productId 확인 후 제외처리
		for (ProductVO i : cartList)
		{
			if (i.getProductId().equals(productId))
			{
				if (i.getQuantity() > 1)
					i.setQuantity(i.getQuantity() - 1);
				else
					cartList.remove(i);
				break;
			}
		}

		return "redirect:/product/cart";
	}

	// [장바구니 목록 삭제]
	@GetMapping("/deleteCart")
	public String deleteCart(@RequestParam(value = "cartId", required = true) String cartId, HttpServletRequest request)
	{
		// 요청된 세션 아이디(조작 가능)
		log.info("deleteCart->cartId : {}", cartId);

		if (cartId == null || cartId.trim().equals(""))
			return "redirect:/product/cart";

		HttpSession session = request.getSession();

		// 서버에 저장되어 있는 세션객체의 고유 아이디
		String currentCartId = session.getId();

		// 장바구니를 비우기
		if (cartId.equals(currentCartId))
		    session.removeAttribute("cartlist");

		return "redirect:/product/cart";
	}

	// [배송 정보]
	@GetMapping("/shippingInfo")
	public String shippingInfo(@RequestParam(value = "cartId", required = true) String cartId, Authentication auth,
			Model model)
	{
		log.info("shippingInfo->cartId : {}", cartId);

		if (auth != null)
		{
			CustomUser customUser = (CustomUser) auth.getPrincipal();

			// 로그인 사용자 정보 + 권한 + 첨부파일
			UsersVO usersVO = customUser.getUsersVO();
			log.info("shippingInfo->usersVO : {}", usersVO);

			model.addAttribute("usersVO", usersVO);
		}
		model.addAttribute("cartId", cartId);

		return "product/shippingInfo";
	}

	// [배송 정보 - post]
	@PostMapping("/processShippingInfo")
	public String processShippingInfo(@RequestParam Map<String, Object> map, HttpServletRequest request,
			HttpServletResponse response, Model model)
	{
		log.info("processShippingInfo->map : {}", map);

		Cookie[] cookies = request.getCookies();

		// 방법1) 람다(forEach)
		// - 실무용
		int idx = 0;

		// 새 쿠키 직접 생성해서 추가
		map.forEach((key, value) -> {
		    Cookie cookie = new Cookie("Shipping_" + key, URLEncoder.encode(value.toString(), StandardCharsets.UTF_8));
			cookie.setMaxAge(24 * 60 * 60);
			response.addCookie(cookie);
		});

		// 방법2) 향for, entrySet()
		// - 전통방식, break/contiune 필요시 사용
//		for (Map.Entry<String, Object> entry : map.entrySet())
//			log.info("key: {}, value: {}", entry.getKey(), entry.getValue());

		// 방법3) 향for, keySet()
		// - key만 필요할때 사용
//		for (String key : map.keySet())
//			log.info("key: {}, value: {}", key, map.get(key));

		// 세션 사용 (장바구니 상품 목록)
		HttpSession session = request.getSession();

		ArrayList<ProductVO> cartList = (ArrayList<ProductVO>) session.getAttribute("cartlist");
		log.info("processShippingInfo->cartList : {}", cartList);

		model.addAttribute("cartList", cartList);

		return "product/orderConfirmation";
	}

	// [주문 완료 페이지]
	@GetMapping("/thankCustomer")
	public String thankCustomer(HttpServletRequest request, HttpServletResponse response, Model model)
	{
		// 쿠키, 세션 가져오기
		Cookie[] cookies = request.getCookies();
		HttpSession session = request.getSession();

		// 쿠키 null 체크
		if (cookies == null)
			return "redirect:/product/shippingInfo?cartId=" + session.getId();

		// 쿠키 전달
		Map<String, Object> map = new HashMap<String, Object>();

		for (int i = 0; i < cookies.length; i++)
			map.put(cookies[i].getName(), URLDecoder.decode(cookies[i].getValue(), StandardCharsets.UTF_8));

		log.info("processShippingInfo-> map : {}", map);
		model.addAttribute("map", map);

		// 장바구니 비우기
		session.removeAttribute("cartlist");

		// 쿠키 제거
		for (Cookie i : cookies)
		{
			i.setMaxAge(0); // 쿠키 유효시간 0으로 설정 - 즉시만료
			response.addCookie(i); // 수명 만료시킨 상태로 다시 전달 - 브라우저에서 삭제됨
		}

		return "product/thankCustomer";
	}

	// [장바구니 없는 경우]
	@GetMapping("/exceptionNoProductId")
	public String exceptionNoProductId(HttpServletRequest request, Model model)
	{
		// http://localhost/product.jsp
		StringBuffer requestURL = request.getRequestURL();
		// productId=Z1237
		String queryString = request.getQueryString();

		// StringBuffer 타입을 String타입으로 형변환
		String requestURLStr = requestURL.toString();

		log.info("exceptionNoProductId->requestURLStr : {}", requestURLStr);
		log.info("exceptionNoProductId->queryString : {}", queryString);

		// 완성된 URI : http://localhost/product.jsp?productId=Z1237
		String result = requestURLStr + "?" + queryString;

		model.addAttribute("result", result);

		// forwarding : jsp 응답
		return "product/exceptionNoProductId";
	}

}// end ProductController
