package com_korit.kor_it_gov_spring_boot.dto.request;

import com_korit.kor_it_gov_spring_boot.entity.Post;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class PostReqDto {
    private String title;
    private String content;

    public Post toEntity() {
        return Post.builder()
                .title(title)
                .content(content)
                .build();
    }

}
