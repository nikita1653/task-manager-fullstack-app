package com.assignment.backend.service;
import com.assignment.backend.model.Role; import com.assignment.backend.model.User; import com.assignment.backend.repo.RoleRepository; import com.assignment.backend.repo.UserRepository; import org.springframework.beans.factory.annotation.Autowired; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.stereotype.Service;
@Service public class AuthService {
  @Autowired private UserRepository userRepository; @Autowired private RoleRepository roleRepository; @Autowired private PasswordEncoder passwordEncoder;
  public User register(String username,String email,String password){
    User u=new User(username,email,passwordEncoder.encode(password));
    Role role = roleRepository.findByName("ROLE_USER").orElseGet(()->roleRepository.save(new Role("ROLE_USER")));
    u.getRoles().add(role); return userRepository.save(u);
  }
  public java.util.Optional<User> findByEmail(String email){ return userRepository.findByEmail(email); }
}
