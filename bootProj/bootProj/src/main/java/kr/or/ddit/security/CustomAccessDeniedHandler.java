package kr.or.ddit.security;

import java.io.IOException;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

// [권한 부족 - 403 Forbidden]
// 로그인은 되어 있지만 자신의 권한(Role) 밖의 페이지에 접근하려다 차단되었을 때 실행되는 클래스
@Slf4j
public class CustomAccessDeniedHandler implements AccessDeniedHandler {

    /**
     * handle : 접근이 거부되었을 때 가로채서 실행할 로직을 작성하는 메서드
     * @param request               클라이언트의 요청 정보 (어떤 URL을 요청했는지 확인 가능)
     * @param response              서버의 응답 정보 (다른 페이지로 강제 이동 시 사용)
     * @param accessDeniedException 접근 거부 예외 객체
     *                                └ getMessage() → 보통 "Access is denied" 메시지 출력
     */
    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response,
            AccessDeniedException accessDeniedException) throws IOException, ServletException {

        // 1. 개발자가 콘솔에서 권한 거부 예외 발생을 확인할 수 있도록 로그 출력
        log.info("handle : {}", accessDeniedException.getMessage());

        // 2. 기본 하얀 403 에러 페이지 대신, 직접 만든 접근 거부 페이지로 이동
        response.sendRedirect("/accessError");
    }

}