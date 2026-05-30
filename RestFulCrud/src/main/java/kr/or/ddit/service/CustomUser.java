package kr.or.ddit.service;

import java.util.Collection;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;

import kr.or.ddit.vo.UsersVO;

// 우리 프로젝트의 사용자 정의 인증 객체
// - User(스프링 시큐리티 제공)를 상속받아 UsersVO(DB 조회 결과)를 함께 보관
// - 로그인 성공 후 principal = CustomUser 객체가 됨
//   → Controller에서 auth.getPrincipal()로 꺼내 UsersVO에 접근 가능
public class CustomUser extends User {

    private UsersVO usersVO;

    // 기본 생성자 : username, password, authorities를 직접 넘길 때 사용
    public CustomUser(String username, String password, Collection<? extends GrantedAuthority> authorities) {
        super(username, password, authorities);
    }

    // 주 생성자 : UsersVO → 시큐리티 User 필드로 변환하여 부모 생성자에 전달
    //   email            → username
    //   password         → password
    //   userAuthVOList   → authorities (예: "ROLE_CEO" → SimpleGrantedAuthority)
    public CustomUser(UsersVO usersVO) {
        super(
            usersVO.getEmail(),
            usersVO.getPassword(),
            usersVO.getUserAuthVOList().stream()
                .map(userAuthVO -> new SimpleGrantedAuthority(userAuthVO.getAuth()))
                .collect(Collectors.toList())
        );
        this.usersVO = usersVO; // 원본 회원 정보 보관 (나중에 꺼내 쓰기 위해)
    }

    public UsersVO getUsersVO() {
        return usersVO;
    }

    public void setUsersVO(UsersVO usersVO) {
        this.usersVO = usersVO;
    }

}