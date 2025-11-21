package com_korit.kor_it_gov_spring_boot.dto.request;

import com_korit.kor_it_gov_spring_boot.entity.Member;
import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class AddMemberReqDto { // signup.html에 폼태그안에 name이랑 age 쓰니까 두개만 추가한다.
    private String name;
    private int age;

    public Member toEntity() {
        return Member.builder()
                .name(name)
                .age(age)
                .build();
    }
}
