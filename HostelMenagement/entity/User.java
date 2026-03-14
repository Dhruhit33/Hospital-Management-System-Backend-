package com.example.me.HostelMenagement.entity;

import com.example.me.HostelMenagement.entity.type.AuthProviderType;
import com.example.me.HostelMenagement.entity.type.RoleType;
import com.example.me.HostelMenagement.service.RolePermissionMapping;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.validator.constraints.ru.INN;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "app_user",indexes = {
        @Index(name = "provider_id_provider_Type",columnList = "providerId,authProviderType")
})
public class User implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @JoinColumn(unique = true)
    private String username;

    private String password;

    private String providerId;
    @Enumerated(EnumType.STRING)
    private AuthProviderType authProviderType;


    @ElementCollection(fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    Set<RoleType> roles = new HashSet<>();


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
//        return roles.stream()
//                .map(roles -> new SimpleGrantedAuthority("ROLE_" +roles.name()))
//                .collect(Collectors.toSet());
        Set<SimpleGrantedAuthority> authorities = new HashSet<>();
        roles.forEach(
                role -> {
                    Set<SimpleGrantedAuthority> permissions = RolePermissionMapping.getAuthoritiesForEach(role);
                    authorities.addAll(permissions);
                    authorities.add(new SimpleGrantedAuthority("ROLE_" + role.name()));
                }
        );
        return authorities;
    }

}












