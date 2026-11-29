package com.example.task_tracker.service;

import com.example.task_tracker.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

private final UserRepository userRepository;

public CustomUserDetailsService(UserRepository userRepository){
    this.userRepository=userRepository;
}

public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
    var user = userRepository.findByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException("User does not exist: "+ username));
    return org.springframework.security.core.userdetails.User.builder()
            .username(user.getUsername())
            .password(user.getPassword())
            .roles(user.getRole() != null ? user.getRole() : "USER")
            .build();

}


}
