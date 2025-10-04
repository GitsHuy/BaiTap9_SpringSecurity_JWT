package vn.iotstar.springboot3.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import vn.iotstar.springboot3.repository.UserInfoRepository;
import vn.iotstar.springboot3.service.UserInfoService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // Cấu hình UserDetailsService để lấy user từ database (Demo 2)
    @Bean
    public UserDetailsService userDetailsService(UserInfoRepository repository) {
        return new UserInfoService(repository);
    }
    
    // Bean để mã hóa mật khẩu
    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Cấu hình SecurityFilterChain để bảo vệ các HTTP request
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/user/new", "/hello").permitAll() // Cho phép truy cập không cần xác thực
                        .requestMatchers("/customer/**").authenticated() // Yêu cầu xác thực
                )
                .formLogin(Customizer.withDefaults())
                .build();
    }
    
    // Cấu hình AuthenticationProvider sử dụng UserDetailsService và PasswordEncoder
    @Bean
    public AuthenticationProvider authenticationProvider(UserInfoRepository repository){
        DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider();
        authenticationProvider.setUserDetailsService(userDetailsService(repository));
        authenticationProvider.setPasswordEncoder(passwordEncoder());
        return authenticationProvider;
    }
}