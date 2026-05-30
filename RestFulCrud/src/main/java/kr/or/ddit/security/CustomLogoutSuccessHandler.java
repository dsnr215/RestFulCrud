package kr.or.ddit.security;

import java.io.IOException;

import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

// [로그아웃 성공]
// 스프링 시큐리티에서 로그아웃 처리가 성공적으로 끝난 직후에 실행되는 클래스
@Slf4j
public class CustomLogoutSuccessHandler implements LogoutSuccessHandler {

    /**
     * onLogoutSuccess : 로그아웃이 성공했을 때 가로채서 실행할 로직을 작성하는 메서드
     * @param request        클라이언트(브라우저)의 요청 정보 (세션을 꺼낼 때 사용)
     * @param response       서버가 브라우저로 보낼 응답 정보 (페이지 이동 시 사용)
     * @param authentication 방금 전까지 로그인되어 있던 사용자의 인증 정보
     */
    @Override
    public void onLogoutSuccess(HttpServletRequest request, HttpServletResponse response,
            Authentication authentication) throws IOException, ServletException {

        // 1. 정상적으로 로그인되어 있던 사용자인지 확인
        if (authentication != null && authentication.getDetails() != null) {
            try {
                // 2. 보안의 핵심! 현재 사용자의 세션을 서버에서 강제로 파기(무효화)
                // (뒤로가기를 눌렀을 때 이전 페이지에 재접근되는 것을 방지)
                request.getSession().invalidate();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        response.setStatus(HttpServletResponse.SC_OK);
        response.sendRedirect("/login");
    }

}