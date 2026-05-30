package kr.or.ddit.vo;

import jakarta.validation.constraints.NotBlank;

//@formatter:off
//Record: 불변 객체 + Getter/ToString 자동 생성해주는 최신 문법
public record GeminiSearchRequest(
		@NotBlank(message = "검색어는 필수 입력 값입니다") // null, 빈칸 차단
		String query, // 검색어
		Boolean isDetailed // 상세 답변 요청 여부 옵션
//@formatter:on
)
{
	// Compact Constructor: 객체 생성 시 추가 검증 로직 작성
	public GeminiSearchRequest
	{
		if (query != null && query.length() > 200)
			throw new IllegalArgumentException("검색어는 200자를 넘을 수 없습니다.");
	}
}