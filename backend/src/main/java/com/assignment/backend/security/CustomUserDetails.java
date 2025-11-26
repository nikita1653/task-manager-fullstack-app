package com.assignment.backend.security;
import com.assignment.backend.model.User; import org.springframework.security.core.userdetails.UserDetails; import org.springframework.security.core.GrantedAuthority;
import java.util.Collection; import java.util.stream.Collectors;
public class CustomUserDetails implements UserDetails {
  private User user; public CustomUserDetails(User user){this.user=user;}
  @Override public Collection<? extends GrantedAuthority> getAuthorities(){ return user.getRoles().stream().map(r->(GrantedAuthority)()->r.getName()).collect(Collectors.toList()); }
  @Override public String getPassword(){return user.getPassword();} @Override public String getUsername(){return user.getEmail();}
  @Override public boolean isAccountNonExpired(){return true;} @Override public boolean isAccountNonLocked(){return true;}
  @Override public boolean isCredentialsNonExpired(){return true;} @Override public boolean isEnabled(){return true;}
  public Long getId(){return user.getId();}
}
