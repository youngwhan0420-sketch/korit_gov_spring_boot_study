package com_korit.kor_it_gov_spring_boot.dto.response;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class SigninRespDto {
    private String status;
    private String message;
}
