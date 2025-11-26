package com.assignment.backend.service;
import com.assignment.backend.model.User; import com.assignment.backend.repo.UserRepository; import com.assignment.backend.security.CustomUserDetails; import org.springframework.beans.factory.annotation.Autowired; import org.springframework.security.core.context.SecurityContextHolder; import org.springframework.stereotype.Component;
import java.util.Optional;
@Component public class UserDetailsHelper {
  @Autowired private UserRepository userRepository;
  public Optional<User> getCurrentUser(){
    var auth = SecurityContextHolder.getContext().getAuthentication();
    if(auth==null || !auth.isAuthenticated()) return Optional.empty();
    var principal = auth.getPrincipal();
    if(principal instanceof CustomUserDetails){ Long id = ((CustomUserDetails)principal).getId(); return userRepository.findById(id); }
    return Optional.empty();
  }
}
