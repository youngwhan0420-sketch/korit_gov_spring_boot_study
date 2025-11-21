package com_korit.kor_it_gov_spring_boot.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class SigninReqDto {
    private String username;
    private String password;

}
