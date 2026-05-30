package kr.or.ddit.security;

import java.io.IOException;

import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

// [로그인 성공]
// 스프링 시큐리티에서 인증이 성공적으로 끝난 직후에 실행되는 클래스
@Slf4j
public class CustomLoginSuccessHandler implements AuthenticationSuccessHandler {

    /**
     * onAuthenticationSuccess : 로그인이 성공했을 때 가로채서 실행할 로직을 작성하는 메서드
     * @param request        클라이언트(브라우저)의 요청 정보
     * @param response       서버가 브라우저로 보낼 응답 정보 (페이지 이동 시 사용)
     * @param authentication 방금 인증이 완료된 사용자의 인증 정보
     *                         └ authentication.getPrincipal() → CustomUser
     *                             └ customUser.getUsersVO() → 회원 정보(UsersVO)
     */
    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
            Authentication authentication) throws IOException, ServletException {

        log.info("인증 완료 : {}", authentication);

        // 로그인 성공 시 이동할 페이지
        // (역할별로 다른 페이지로 분기하려면 authentication.getAuthorities() 활용)
        response.sendRedirect("/product/products");
    }

}