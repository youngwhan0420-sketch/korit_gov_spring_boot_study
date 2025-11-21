package com_korit.kor_it_gov_spring_boot.dto.request;

import com_korit.kor_it_gov_spring_boot.entity.User;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SignupReqDto {
    private String usermame;
    private String password;
    private String email;

    public User toEntity() {
        return User.builder()
                .username(usermame)
                .password(password)
                .email(email)
                .build();
    }
}
