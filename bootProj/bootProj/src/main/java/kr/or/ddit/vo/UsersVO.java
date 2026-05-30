package kr.or.ddit.vo;

import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.multipart.MultipartFile;

import lombok.Data;

@Data
public class UsersVO implements UserDetails
{
	private int id;
	private String name;
	private String email;
	private String password;
	private Date createdAt;
	private Date updatedAt;
	private String enabled; // 사용여부(기본 '1')
	private Long fileGroupNo;
	private MultipartFile uploadFile;

	// UsersVO : UserAuthVO = 1 : N 관계
	private List<UserAuthVO> userAuthVOList;

	// UsersVO : FileGroupVO = 1 : 1 관계
	private FileGroupVO fileGroupVO;

	// 권한들 반환
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities()
	{
		// GrantedAuthority : interface
		// SimpleGrantedAuthority : 구현 클래스
		// ["user"]
		return List.of(new SimpleGrantedAuthority("user"));
	}

	// 사용자의 id를 반환(고유한 값)
	@Override
	public String getUsername()
	{
		return this.email;
	}

	// 사용자의 패스워드 반환
	@Override
	public String getPassword()
	{
		return password;
	}

	// 계정 만료 여부 반환
	@Override
	public boolean isAccountNonExpired()
	{
		// 만료되었는지 확인하는 로직
		return true; // true -> 만료되지 않았음
	}

	// 계정 잠금 여부 반환
	@Override
	public boolean isAccountNonLocked()
	{
		// 계정 잠금되었는지 확인하는 로직
		return true; // true -> 잠금되지 않았음
	}

	// 패스워드의 만료 여부 반환
	@Override
	public boolean isCredentialsNonExpired()
	{
		// 패스워드가 만료되었는지 확인하는 로직
		return true; // true -> 만료되지 않았음
	}

	// 계정 사용 가능 여부 반환
	@Override
	public boolean isEnabled()
	{
		// 계정의 사용 가능한지 확인하는 로직
		return true; // true -> 사용 가능
	}
}// end UsersVO
