package com.example.zpi.payload;

import com.example.zpi.entity.AccountRole;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CurrentUserDto {
    private Long accountId;
    private Long personId;
    private String login;
    private AccountRole role;
    private String firstName;
    private String lastName;
    private String academicTitle;
}
