package com.example.zpi.controller;

import com.example.zpi.entity.Account;
import com.example.zpi.entity.Person;
import com.example.zpi.payload.CurrentUserDto;
import com.example.zpi.security.AccountUserDetails;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @GetMapping("/me")
    public ResponseEntity<CurrentUserDto> getCurrentUser(@AuthenticationPrincipal AccountUserDetails userDetails){
        Account account = userDetails.getAccount();
        Person person = account.getPerson();
        return ResponseEntity.ok(new CurrentUserDto(account.getId(), person.getId(), account.getLogin(), account.getAccountRole(), person.getFirstName(), person.getLastName(), person.getAcademicTitle()));
    }

}
