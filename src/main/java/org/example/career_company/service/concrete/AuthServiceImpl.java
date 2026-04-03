package org.example.career_company.service.concrete;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.career_company.dto.response.UserResponseDto;
import org.example.career_company.entity.User;
import org.example.career_company.enums.Role;
import org.example.career_company.repository.UserRepository;
import org.example.career_company.service.abstrac.AuthService;
import org.example.career_company.dto.request.LoginRequestDto;
import org.example.career_company.dto.request.RegisterRequestDto;
import org.example.career_company.dto.response.AuthResponseDto;
import org.example.career_company.util.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    @Override
    @Transactional
    public AuthResponseDto register(RegisterRequestDto dto) {

        System.out.println("DEBUG - DTO obyekti gəldi: " + dto);
        if (dto != null) {
            System.out.println("DEBUG - Gələn Username: [" + dto.getUsername() + "]");
            System.out.println("DEBUG - Gələn Email: [" + dto.getEmail() + "]");
            System.out.println("DEBUG - Gələn Password: [" + dto.getPassword() + "]");
        } else {
            System.out.println("DEBUG - XƏTA: DTO OBYEKTİ NULL-DUR!");
        }


        log.info("Registering user. Username: {}, Email: {}",
                (dto != null ? dto.getUsername() : "null"),
                (dto != null ? dto.getEmail() : "null"));

        if (dto == null || dto.getUsername() == null || dto.getPassword() == null) {
            log.error("Register xətası: DTO məlumatları boşdur!");
            throw new RuntimeException("XƏTA: Şifrə və ya İstifadəçi adı Java tərəfə çatmadı! DTO-da Getter-ləri yoxla.");
        }

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(Role.USER);

        userRepository.save(user);
        log.info("User registered successfully: {}", user.getEmail());

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());
        return new AuthResponseDto(token, "Uğurla qeydiyyatdan keçdiniz");
    }

    @Override
    public AuthResponseDto login(LoginRequestDto dto) {


        User user = userRepository.findByUsername(dto.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException(dto.getUsername()));
        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(dto.getUsername(), dto.getPassword()));

        if (authentication.isAuthenticated()) {
            return new AuthResponseDto(jwtUtil.generateToken(user.getUsername(),user.getRole().name()),"Success:") ;
        }
        return new AuthResponseDto(user.getEmail(),user.getUsername());


    }
}