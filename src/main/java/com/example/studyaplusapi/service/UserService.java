package com.example.studyaplusapi.service;

import com.example.studyaplusapi.dto.request.RegisterDTO;
import com.example.studyaplusapi.model.User;
import com.example.studyaplusapi.model.UserRole;
import com.example.studyaplusapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {
    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return userRepository.findByEmail(email);
    }

    public User register(RegisterDTO registerDTO) {
        if (userRepository.findByEmail(registerDTO.email()) != null) {
            throw new UsernameNotFoundException("Email Already Exists");
        }
        User user = new User();
        user.setName(registerDTO.name());
        user.setEmail(registerDTO.email());
        user.setPassword(new BCryptPasswordEncoder().encode(registerDTO.password()));
        LocalDateTime birthDate = registerDTO.birthDate();
        long age = ChronoUnit.YEARS.between(birthDate, LocalDateTime.now());
        int finalAge = (int) age;
        user.setBirthDate(birthDate);
        user.setAge(finalAge);
        user.setRole(UserRole.USER);
        User userSaved = this.userRepository.save(user);

        return userSaved;
    }
}
