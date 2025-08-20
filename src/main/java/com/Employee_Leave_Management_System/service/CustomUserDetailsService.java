package com.Employee_Leave_Management_System.service;
import com.Employee_Leave_Management_System.entity.User;
import com.Employee_Leave_Management_System.repository.UserRepository;
import com.Employee_Leave_Management_System.security.CustomUserDetails;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) {
        User user = userRepository.findByUsername(username);

        // Return CustomUserDetails object which implements UserDetails
        return new CustomUserDetails(user);
    }
}
