package com.assignment.backend.security;
import com.assignment.backend.model.User; import com.assignment.backend.repo.UserRepository; import org.springframework.beans.factory.annotation.Autowired; import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.UserDetails; import org.springframework.security.core.userdetails.UsernameNotFoundException; import org.springframework.security.core.userdetails.UserDetailsService;
@Service public class CustomUserDetailsService implements UserDetailsService {
  @Autowired private UserRepository userRepository;
  @Override public UserDetails loadUserByUsername(String usernameOrEmail) throws UsernameNotFoundException {
    User user = userRepository.findByEmail(usernameOrEmail).orElseThrow(()->new UsernameNotFoundException("User not found: "+usernameOrEmail));
    return new CustomUserDetails(user);
  }
}
