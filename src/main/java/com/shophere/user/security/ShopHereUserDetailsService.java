package com.shophere.user.security;

import com.shophere.user.entity.User;
import com.shophere.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ShopHereUserDetailsService implements UserDetailsService {

    private final UserRepository repository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        User user = repository.findByEmail(email.trim().toLowerCase()).orElseThrow(
                () -> new UsernameNotFoundException("User not found"));

        return new ShopHereUserDetails(user);
    }
}
