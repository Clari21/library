package com.cujae.library.security.controller;

import com.cujae.library.security.config.JwtProperties;
import com.cujae.library.security.dto.JwtResponse;
import com.cujae.library.security.dto.LoginRequest;
import com.cujae.library.security.jwt.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

// Para la auth sin el ldap
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.BadCredentialsException;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

  private final AuthenticationManager authenticationManager;
  private final UserDetailsService userDetailsService;
  private final JwtService jwtService;
  private final JwtProperties jwtProperties;

  //////////////////////////////////////////////////////////
  @Value("${security.dev-auth-enabled:true}")
  private boolean devAuthEnabled;
  //////////////////////////////////////////////////////////

  @PostMapping("/login")
  public ResponseEntity<JwtResponse> login(@RequestBody LoginRequest request) {
    if (devAuthEnabled) {
      // Modo desarrollo: validación manual contra un mapa en memoria
      return devLogin(request);
    }

    // Modo "real": aquí irá la autenticación contra LDAP o DaoAuthenticationProvider
    Authentication auth = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
    );

    UserDetails userDetails = (UserDetails) auth.getPrincipal();
    String token = jwtService.generateToken(userDetails);
    return ResponseEntity.ok(new JwtResponse(token, jwtProperties.getExpirationMs()));
  }
  private ResponseEntity<JwtResponse> devLogin(LoginRequest request) {
    String username = request.getUsername();
    String password = request.getPassword();

    // 1) Usuarios de desarrollo (fake LDAP)
    // Aquí pon LOS ldap_uid QUE TENGAS en la tabla security.users
    // Ejemplos basados en tu captura:
    Map<String, String> devUsers = Map.of(
            "jdoe", "1234",
            "u98765", "1234",
            "u12345", "1234"
            // añade más si quieres
            // "uid=admin1,ou=people,dc=uni,dc=edu", "admin123"
    );

    String expectedPassword = devUsers.get(username);
    if (expectedPassword == null || !expectedPassword.equals(password)) {
      // Simulamos credenciales inválidas como si vinieran de LDAP
      throw new BadCredentialsException("Credenciales inválidas (modo DEV)");
    }

    // 2) Cargar los detalles de usuario desde tu BD (ldapUid = username)
    UserDetails userDetails = userDetailsService.loadUserByUsername(username);

    // 3) Generar el JWT igual que siempre
    String token = jwtService.generateToken(userDetails);

    JwtResponse response = new JwtResponse(token, jwtProperties.getExpirationMs());
    return ResponseEntity.ok(response);
  }

  /*@PostMapping("/login")
  public ResponseEntity<JwtResponse> login(@RequestBody LoginRequest request) {
    Authentication auth = authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
    );
    UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());
    String token = jwtService.generateToken(userDetails);
    return ResponseEntity.ok(new JwtResponse(token, jwtProperties.getExpirationMs()));
  }*/

}

