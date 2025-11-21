package com_korit.kor_it_gov_spring_boot.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class Post {
    private Integer postId;
    private String title;
    private String content;


}

/*
* 추가
* title 중복확인
*
* 조회
* 전체 리스트 조회
*
* 단건 조회(postid)
*
* keyword 조회(keyword => title 포함여부)
* */
