package com.assignment.backend.security;
import io.jsonwebtoken.Jwts; import io.jsonwebtoken.security.Keys; import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.Claims; import org.springframework.beans.factory.annotation.Value; import org.springframework.stereotype.Component;
import java.util.Date; import java.util.stream.Collectors;
@Component
public class JwtUtil {
    @Value("${app.jwt.secret}") private String jwtSecret;
    @Value("${app.jwt.expiration-ms}") private long jwtExpirationMs;
    public String generateToken(org.springframework.security.core.userdetails.UserDetails userDetails) {
        var roles = userDetails.getAuthorities().stream().map(a->a.getAuthority()).collect(Collectors.toList());
        return Jwts.builder().setSubject(userDetails.getUsername()).claim("roles", roles).setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis()+jwtExpirationMs))
            .signWith(Keys.hmacShaKeyFor(jwtSecret.getBytes()), SignatureAlgorithm.HS256).compact();
    }
    public String getUsernameFromToken(String token) {
        Claims claims = Jwts.parserBuilder().setSigningKey(Keys.hmacShaKeyFor(jwtSecret.getBytes())).build().parseClaimsJws(token).getBody();
        return claims.getSubject();
    }
    public boolean validateToken(String token, org.springframework.security.core.userdetails.UserDetails userDetails) {
        try { String username = getUsernameFromToken(token); return username.equals(userDetails.getUsername()) && !isTokenExpired(token); } catch(Exception e) { return false; }
    }
    public boolean isTokenExpired(String token) { Date expiration = Jwts.parserBuilder().setSigningKey(Keys.hmacShaKeyFor(jwtSecret.getBytes())).build().parseClaimsJws(token).getBody().getExpiration(); return expiration.before(new Date()); }
}
