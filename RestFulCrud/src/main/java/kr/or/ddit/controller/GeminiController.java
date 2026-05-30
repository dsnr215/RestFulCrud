package kr.or.ddit.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;
import kr.or.ddit.vo.GeminiSearchRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequestMapping("/api/gemini")
@RestController // @ResponseBody 포함되있음
public class GeminiController
{
	private final ChatClient chatClient;

	// 생성자 주입
	// - ChatClient.Builder를 받아서 ChatClient 생성
	// (ChatModel=AI통신 / ChatClient=매니저 로 역할 분리됨)
	public GeminiController(ChatClient.Builder builder)
	{
		chatClient = builder.build();
	}

	/** [AI 검색 요청 처리]
	 * 
	 * @req_URI /api/gemini/search
	 * @param request - Record DTO(@Valid로 유효성 자동 검사): JSONString {"query":"질문내용", "isDetailed":false}
	 * @return AI의 응답 텍스트
	 */
	@PostMapping("/search")
	public String search(@RequestBody @Valid GeminiSearchRequest request)
	{
		// Map 방식과 달리 Record는 오타 위험 없이 컴파일 시점에 체크됨
		String userQuery = request.query();
		log.info("search-> userQuery: ", userQuery);

		// 시스템 프롬프트
		String systemMessage = "당신은 친절한 IT 선생님입니다. "
			    + "답변은 반드시 HTML <div> 태그로만 감싸서 출력해주세요. "
			    + "마크다운 문법(```html 등)은 절대 사용하지 마세요. "
			    + "순수 HTML만 반환하세요.";

		// 질문 전송 후 응답 반환
		return chatClient.prompt() //
				.system(systemMessage) // 시스템 역할 부여
				.user(userQuery) // 사용자 질문 입력
				.call().content(); // 응답 내용 반환
	}

	@GetMapping("/searchTest")
	public String searchTest()
	{
		return "OK";
	}
}
