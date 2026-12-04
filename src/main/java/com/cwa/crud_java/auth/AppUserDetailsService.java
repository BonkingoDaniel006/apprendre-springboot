package com.cwa.crud_java.auth;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AppUserDetailsService implements UserDetailsService {
    private final AppUserRepository users;

    public AppUserDetailsService(AppUserRepository users) {
        this.users = users;
    }

    @Override
    public UserDetails loadUserByUsername(String email) {
        String normalizedEmail = email.trim().toLowerCase(java.util.Locale.ROOT);
        AppUser account = users.findByEmail(normalizedEmail)
            .orElseThrow(() -> new UsernameNotFoundException("Identifiants invalides"));

        return User.withUsername(account.getEmail())
            .password(account.getPasswordHash())
            .authorities("ROLE_" + account.getRole().name())
            .build();
    }
}