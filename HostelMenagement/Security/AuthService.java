package com.example.me.HostelMenagement.Security;

import com.example.me.HostelMenagement.dto.LoginRequestDto;
import com.example.me.HostelMenagement.dto.LoginResponceDto;
import com.example.me.HostelMenagement.dto.SignUpRequestDto;
import com.example.me.HostelMenagement.dto.SignupResponseDto;
import com.example.me.HostelMenagement.entity.Patinet;
import com.example.me.HostelMenagement.entity.type.AuthProviderType;
import com.example.me.HostelMenagement.entity.type.RoleType;
import com.example.me.HostelMenagement.repositry.PatinetRepositry;
import com.example.me.HostelMenagement.repositry.UserRepository;
import com.example.me.HostelMenagement.entity.User;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Set;


@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final Authutil authutil;
    private final PatinetRepositry patinetRepositry;







//    public LoginResponceDto login(LoginRequestDto loginRequestDto) {
//        Authentication authentication = authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword())
//        );
//
//        UserDetails user = (UserDetails) authentication.getPrincipal();
//        assert user != null;
//        String token = authutil.genrateAccesssTokan((User) user);
//
//
//
//        return new LoginResponceDto(token, ((User) user).getId());
//    }




    public LoginResponceDto login(LoginRequestDto loginRequestDto) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequestDto.getUsername(),
                        loginRequestDto.getPassword()
                )
        );

        User user = (User) authentication.getPrincipal();

        String token = authutil.genrateAccesssTokan(user);

        return new LoginResponceDto(token, user.getId());
    }

    public User signUpInterval(SignUpRequestDto signupRequestDto, AuthProviderType authProviderType, String providerId){
        User existingUser;
        existingUser = userRepository
                .findByUsername(signupRequestDto.getUsername())
                .orElse(null);

        if (existingUser != null) {
            throw new IllegalArgumentException("User already exists");
        }

        User newUser = User.builder()
                .username(signupRequestDto.getUsername())
                .providerId(providerId)
                .authProviderType(authProviderType)
                .roles(signupRequestDto.getRoles())
                .build();
        if(authProviderType == AuthProviderType.EMAIL){
            newUser.setPassword(passwordEncoder.encode(signupRequestDto.getPassword()));
        }

        userRepository.save(newUser);
        Patinet patinet = Patinet.builder()
                        .name(signupRequestDto.getName())
                        .email(signupRequestDto.getUsername())
                        .user(newUser)
                        .build();

        patinetRepositry.save(patinet);



        return newUser;
    }







//    public SignupResponseDto signup(LoginRequestDto signupRequestDto) {
//
//        User Euser = userRepository.findByUsername(signupRequestDto.getUsername()).orElse(null);
//
//        if (Euser != null) {
//            throw new IllegalArgumentException("User already exists");
//        }
//
//
//
//        User newUser = userRepository.save(User.builder()
//                .username(signupRequestDto.getUsername())
//                .password(signupRequestDto.getPassword())
//                .build()
//        );
//
//
//
//
//
//        return  new SignupResponseDto(newUser.getId(), newUser.getUsername());
//    }
public SignupResponseDto signup(SignUpRequestDto signupRequestDto) {



    User user = signUpInterval(signupRequestDto,AuthProviderType.EMAIL,null);

    return new SignupResponseDto(user.getId(), user.getUsername());
}




    @Transactional
    public ResponseEntity<LoginResponceDto> handleOAuth2LoginRequest(OAuth2User oAuth2User, String ragistrstionId) {
        //1.provider type and provieer id
        //2.save the providertype and provider id info with user
        //3.if the user has a accoutn tha directly login if not then sign up and  login;
        String name = oAuth2User.getAttribute("name");


        AuthProviderType authProviderType = authutil.getProviderTypeFromRegistrationId(ragistrstionId);
        String providerId  = authutil.determineProviderIdFromOAuth2User(oAuth2User,ragistrstionId);


        User user  = userRepository.findByProviderIdAndAuthProviderType(providerId,authProviderType).orElse(null);
        String email = oAuth2User.getAttribute("email");

        User emailUser = userRepository.findByUsername(email).orElse(null);

        if(emailUser == null && user == null){
            //sign up flow
            String username = authutil.detrmineUsernameFromOAuth2User(oAuth2User,ragistrstionId,providerId);
            user = signUpInterval(new SignUpRequestDto(username,null,name,Set.of(RoleType.PATIENT)),authProviderType,providerId);


        }else if(user != null){
            if(email != null && !email.isBlank() && !email.equals(user.getUsername())){
                user.setUsername(email);
                userRepository.save(user);
            }
        }else{
            throw new BadCredentialsException("This email is already registerrd eith provider" + emailUser.getProviderId());
        }

        LoginResponceDto loginResponceDto = new LoginResponceDto(authutil.genrateAccesssTokan(user), user.getId());
        return ResponseEntity.ok(loginResponceDto);

    }
}

