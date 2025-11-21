package com_korit.kor_it_gov_spring_boot.controller;

import com_korit.kor_it_gov_spring_boot.dto.request.PostReqDto;
import com_korit.kor_it_gov_spring_boot.dto.response.ApiRespDto;
import com_korit.kor_it_gov_spring_boot.dto.response.PostRespDto;
import com_korit.kor_it_gov_spring_boot.entity.Post;
import com_korit.kor_it_gov_spring_boot.repository.PostRepository;
import com_korit.kor_it_gov_spring_boot.service.PostService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


/*
* Inversion of Control => 제어의 역선
* 객체 생성과 제어의 주도권을 개발자가 아닌, 스프링 부트가 갖는 것
* Ioc Container => 스프링 부트가 만든 객체들을 담아두고 관리하는 창고
* 필요한 곳이 있으면 꺼내서 넣어준다.
* IoC Container에서 해당 객체를 찾아서 자동으로 넣어주니까 우리는 new 하면서 객체 생성할 필요가 없다.
* 이미 서버가 실행될 때 ioc컨테이너에 객체들이 생성되어 보관되어있다.
*
* Dependency IInjection => DI의존성 주입
* 필요한 객체(의존성)를 직접 만들지 않고, 외부에서 대신 넣어주는 것*/
@RestController
@RequestMapping("/post") // 경로에 모두 post가 붙게된다.
public class PostController {
    private final PostRepository postRepository;
    private PostService postService;


    public PostController(PostRepository postRepository) {
       postService = PostService.getIInstance();
        this.postRepository = postRepository;
    }

    //전체 조회
    @GetMapping("/all")
    public ResponseEntity<ApiRespDto<?>> getPostAll() {
        return ResponseEntity.ok(postService.getPostAll());
    }

    //단건 조회
    @GetMapping("/get")
    public ResponseEntity<ApiRespDto<?>> getPostByPostId(@RequestParam Integer postId) {
        return ResponseEntity.ok(postService.getPostByPostId(postId));

    }

    //
    @PostMapping("/post")
    public ResponseEntity<PostRespDto> post(@RequestBody PostReqDto postReqDto) {
        return ResponseEntity.ok(postService.addPost(postReqDto));
    }
    @GetMapping("/keyword")
    public ResponseEntity<ApiRespDto<?>> get PostListByKeyword(@RequestParam String keyword) {
        return ResponseEntity.ok(postService.getPostByPostKeyword(keyword));
    }
}
