package com_korit.kor_it_gov_spring_boot.repository;

import com_korit.kor_it_gov_spring_boot.entity.Post;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository

public class PostRepository {
    private static PostRepository instance;
    private List<Post> posts;

    private PostRepository() {
        posts = new ArrayList<>();
    }

    public static PostRepository getInstance() {
        if (instance == null) {
            instance = new PostRepository();
        }
        return instance;
    }

    // 1. 추가하기
    public void addPost(Post post) {
        post.setPostId(posts.size() + 1);
        posts.add(post);
    }


    // 2. title중복확인
    public Post findByPostTitle(String title) {
        return posts.stream()
                .filter(user -> user.getTitle().equals(title))
                .findFirst()
                .orElse(null);
    }
    //3. 전체 리스트 조회
    public List<Post> findAllPostList() {
        return posts;
    }

    //단건 조회fdgdfgdfg
    public Post findPostByPostId(Integer postId) {
        return posts.stream()
                .filter(post -> post.getPostId().equals(postId))
                .findFirst()
                .orElse(null);
    }
    //키워드 조회(contains)
    public List<Post> findPostByKeyword(String keyword) {
        return posts.stream()
                .filter(post -> post.getTitle().contains(keyword))
                .toList();

    }

}
