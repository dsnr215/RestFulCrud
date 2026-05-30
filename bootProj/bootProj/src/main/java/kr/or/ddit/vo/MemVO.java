package kr.or.ddit.vo;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Data;

//자바빈 클래스(=도메인 클래스)
//PoJo(Plain(단순한, 원래의) oriented(지향) Java Object)
/*
Bean Validation이 제공하는 제약 애너테이션
//int타입의 validate => jakarta.validation.constraints.NotNull
//String타입의 validate => org.hibernate.validator.constraints.NotBlank
///
- NotNull : 빈 값 체크(int타입)
- NotBlank : null 체크, trim후 길이가 0인지 체크(String타입)
- Size : 글자 수 체크
- Email : 이메일 주소 형식 체크
- Past : 오늘보다 과거 날짜(ex. 생일)
- Future : 미래 날짜 체크(ex. 예약일)
- AssertFalse : false 값만 통과 가능
- AssertTrue : true 값만 통과 가능
- DecimalMax(value=) : 지정된 값 이하의 실수만 통과 가능
- DecimalMin(value=) : 지정된 값 이상의 실수만 통과 가능
- Digits(integer=,fraction=) : 대상 수가 지정된 정수와 소수 자리수보다 적을 경우 통과 가능
- Future : 대상 날짜가 현재보다 미래일 경우만 통과 가능
- Past : 대상 날짜가 현재보다 과거일 경우만 통과 가능
- Max(value) : 지정된 값보다 아래일 경우만 통과 가능
- Min(value) : 지정된 값보다 이상일 경우만 통과 가능
- NotNull : null 값이 아닐 경우만 통과 가능
- Null : null일 겨우만 통과 가능
- Pattern(regex=, flag=) : 해당 정규식을 만족할 경우만 통과 가능
- Size(min=, max=) : 문자열 또는 배열이 지정된 값 사이일 경우 통과 가능
- Valid : 대상 객체의 확인 조건을 만족할 경우 통과 가능


골뱅이Range(min = 1, message="정렬순서를 입력해주세요")
	private int orderNo;

//- 문자열을 다룰 때 사용
//Size(min=?, max=?) // 최소 길이, 최대 길이 제한
//- 숫자를 다룰 때 사용
//Positive // 양수만 허용
//PositiveOrZero // 양수와 0만 허용
//Negative // 음수만 허용
//NegativeOrZero // 음수와 0만 허용
*/
//id=a001,passwd=1234,name=개똥이,phone=010-123-1234,email=test@test.com
//컨트롤러에서 Validated 애너테이션을 사용하여 MemVO을 검증하고 있으므로
//	MemVO 자바빈 클래스 내부의 필드(프로퍼티)에 검증 규칙(Bean Validation)을 적용해야 함
@Data
public class MemVO {
	// null이 아니고, 공백을 제외한 길이가 0보다 커야 함 (필수 입력)
	@NotBlank(message="아이디는 필수 입력 값입니다.")
	//아이디는 4자 이상 15자 이하로 입력해주세요.
	@Size(min=4, max=15, message="아이디는 4자 이상 15자 이하로 입력해주세요.")
	private String id;
	//비밀번호는 필수 입력 값입니다
	@NotBlank(message="비밀번호는 필수 입력 값입니다.")
	private String passwd;
	//이름은 필수 입력 값입니다.
	@NotBlank(message="이름은 필수 입력 값입니다.")
	private String name;
	//전화번호는 필수 입력 값입니다
	@NotBlank(message="전화번호는 필수 입력 값입니다")
	private String phone;
	//이메일은 필수 입력 값입니다
	@NotBlank(message="이메일은 필수 입력 값입니다")
	//이메일 형식
	@Email(message="올바른 이메일 형식이 아닙니다.")
	private String email;
	
	//MemVO : FileGroupVO = 1 : 1
	//1명의 회원이 1개의 파일그룹을 갖는다
	private FileGroupVO fileGroupVO;
}




