package com_korit.kor_it_gov_spring_boot.controller;

import com_korit.kor_it_gov_spring_boot.dto.request.SigninReqDto;
import com_korit.kor_it_gov_spring_boot.dto.request.SignupReqDto;
import com_korit.kor_it_gov_spring_boot.dto.response.SigninRespDto;
import com_korit.kor_it_gov_spring_boot.dto.response.SignupRespDto;
import com_korit.kor_it_gov_spring_boot.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {
    private UserService userService;

    public AuthController() {
        userService = UserService.getInstance();
    }

    @PostMapping("/signup")
    public ResponseEntity<SignupRespDto> signup(@RequestBody SignupReqDto signupReqDto) {
        return ResponseEntity.ok(userService.signup(signupReqDto));
    }
    @PostMapping("/signin")
    public ResponseEntity<SigninRespDto> signin(@RequestBody SigninReqDto signinReqDto) {
        return ResponseEntity.ok(userService.signin(signinReqDto));
    }
}
//
//    /*
//    * 파라미터가 없으면 400에러가 뜬다.
//    * 타입이 안맞거나 이름이 불일치 할때 에러가 뜬다.
//    *
//    * 민감한 정보는 쓰지 않도록 해야한다.  */
//    @GetMapping("/get")
//    public String getUser(@RequestParam String userId) {
//        System.out.println("쿼리 파라미터로 들어온 값: " + userId);
//        return "쿼리 파라미터로 들어온 값: " + userId;
//    }
//
//    @GetMapping("/get/name")
//    public String getUsername(@RequestParam(defaultValue = "홍길동") String username, @RequestParam(required = false) Integer age) {//false가 되어있으면 age가 들어와도 되고 안들어와도 된다.
//        //이러면 username에 들어오는 값이 홍길동이 된다. Integer를 int로 하면 에러가 뜬다. int는 nul값을 가질 수 가 없기 때문에
//        return username + age;
//    }
    /*
    * value = 을 통해 파라미터의 키 이름을 다르게 설정 가능하고
    * dafaultValue = 를 통해 값을 넣지 않았을 때 기본값을 설정 가능
    * required = false 를 통해 필수가 아니게 설정 가능
    * 단, 필수가 아닐때 자료형이 Wrapper class 자료형이어야 한다. (null이 들어와야 하기 때문)
    *
    * 요청을 보낼때 포스트는 리퀘스트바디로 겟은 리퀘스트 파람으로 */

//    @PostMapping("/signup")
//    public String signup(@RequestBody SignupReqDto signupReqDto) {
//        System.out.println(signupReqDto);
//        return signupReqDto.getUsermame() + "님 회원가입이 완료되었습니다.";
//    }
    /*
    * @RequestBody는
    * HTTP요청의 바디에 들어있는 JSON데이터를 자바객체(DTO)로 변환해서 주입해주는 어노테이션이다.
    * 클라이언트가 JSON형식으로 데이터를 보내면 서버에서 JSON을 파싱해 알아서 DTO에 대해서 매핑 후 주입
    * 단, JSON데이터의 키와 객체의 멤버변수의 이름과 일치 시켜야 한다.*/
//    @PostMapping("/signin")
//    public String signin(@RequestBody SigninReqDto signinReqDto) {
//        return "로그인 성공: " + signinReqDto.getUsername() + "님 반갑습니다.";
//    }

    /*
    * ResponseEntity
    * HTTP 응답 전체를 커스터마이징을 해서 응답할 수 있는 스프링 클래스이다.
    * 상태코드(400, 200등등..), 응답바디, 응답헤더 등등을 보낼 수 있다.\
    * 200, 400, 401(인증 실패), 403(접근권한 없음), 404, 500
    * */
//    @PostMapping("/signup")
//    public ResponseEntity<SignupRespDto> signup(@RequestBody SignupReqDto signupReqDto) {
//        if (signupReqDto.getUsermame() == null || signupReqDto.getUsermame().trim().isEmpty()) {
//            SignupRespDto signupRespDto = new SignupRespDto("failed", "username을 입력하세요");
//            return ResponseEntity.badRequest().body(signupRespDto); //bad는 400
//
//        } else if (signupReqDto.getPassword() == null || signupReqDto.getPassword().trim().isEmpty()) {
//            SignupRespDto signupRespDto = new SignupRespDto("failed", "비밀번호를 입력하세요");
//            return ResponseEntity.badRequest().body(signupRespDto); // 배드는 바디 꼭 넣어줘야 한다.
//        }
//        SignupRespDto signupRespDto = new SignupRespDto("success", "회원가입 성공");
//        return ResponseEntity.ok(signupRespDto); //ok는 바로 바디데이터가 들어가서 안써줘도 된다.
//    }



