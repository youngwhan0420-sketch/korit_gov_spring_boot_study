package com_korit.kor_it_gov_spring_boot.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class User {
    private Integer UserId;
    private String username;
    private String password;
    private String email;

}
