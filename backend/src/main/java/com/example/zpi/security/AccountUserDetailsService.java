package com.example.zpi.security;

import com.example.zpi.entity.Account;
import com.example.zpi.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AccountUserDetailsService implements UserDetailsService {
    private final AccountRepository accountRepository;


    @Override
    public UserDetails loadUserByUsername(String username){
      return accountRepository.findByLogin(username).map(AccountUserDetails::new)
              .orElseThrow(() -> new UsernameNotFoundException("Nie znaleziono konta: " + username));
    }
}
