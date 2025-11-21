package com_korit.kor_it_gov_spring_boot.service;

import com_korit.kor_it_gov_spring_boot.dto.request.PostReqDto;
import com_korit.kor_it_gov_spring_boot.dto.response.ApiRespDto;
import com_korit.kor_it_gov_spring_boot.dto.response.PostRespDto;
import com_korit.kor_it_gov_spring_boot.entity.Post;
import com_korit.kor_it_gov_spring_boot.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {
    private static PostService instance;

    @Autowired // 객체주입 알아서 해준다.
    private PostRepository postRepository;

    private PostService() {
        postRepository = PostRepository.getInstance();
    }

    public static PostService getIInstance() {
        if(instance == null) {
            instance = new PostService();
        }
        return instance;
    }

    // 2. title 중복확인
    public PostRespDto addPost(PostReqDto postReqDto) {
        if(postRepository.findByPostTitle(postReqDto.getTitle()) != null) {
            return new PostRespDto("failed", "중복된 Title입니다.");
        }
        postRepository.addPost(postReqDto.toEntity());
        return new PostRespDto("success", "게시글 추가완료");
    }


    // 전체 조회
    public ApiRespDto<List<Post>> getPostAll() {
        return new ApiRespDto<>("success", "전체조회", postRepository.findAllPostList());
    }

    //단건 조회
    public ApiRespDto<Post> getPostByPostId(Integer postId) {

    }


    //keyword 조회
}

