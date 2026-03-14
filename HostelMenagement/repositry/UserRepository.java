package com.example.me.HostelMenagement.repositry;

import com.example.me.HostelMenagement.entity.type.AuthProviderType;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.me.HostelMenagement.entity.User;

//import java.lang.ScopedValue;
import java.util.Optional;


public interface UserRepository  extends JpaRepository<User,Long> {
    Optional<User> findByUsername(String username);

    Optional<User> findByProviderIdAndAuthProviderType(String providerId, AuthProviderType authProviderType);
}
