package com.cujae.library.security.service;

import com.cujae.library.security.domain.UserEntity;
import com.cujae.library.security.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

  private final UserRepository userRepository;

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    // username == ldapUid
    UserEntity u = userRepository
            .findByLdapUidIgnoreCaseAndDeletedAtIsNull(username)
            .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));

    boolean enabled = "active".equalsIgnoreCase(u.getStatus());
    Collection<? extends GrantedAuthority> auths = buildAuthorities(u);

    // Password dummy porque NO guardamos contraseña local
    return User.withUsername(u.getLdapUid())
            .password("{noop}N/A")            // <-- no se usa con LDAP, pero UserDetails lo exige
            .authorities(auths)
            .disabled(!enabled)
            .accountExpired(false)
            .accountLocked(false)
            .credentialsExpired(false)
            .build();
  }

  private Collection<? extends GrantedAuthority> buildAuthorities(UserEntity u) {
    // TODO: mapear roles reales desde security.user_roles -> "ROLE_XXX"
    return List.of(new SimpleGrantedAuthority("ROLE_USER"));
  }
}
