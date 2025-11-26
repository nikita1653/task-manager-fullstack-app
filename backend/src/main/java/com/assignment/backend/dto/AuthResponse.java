package com.assignment.backend.dto;
public class AuthResponse {
  private String token; private String tokenType="Bearer"; private Long expiresIn;
  public AuthResponse(){} public AuthResponse(String token, Long expiresIn){this.token=token;this.expiresIn=expiresIn;}
  public String getToken(){return token;} public void setToken(String t){this.token=t;}
  public String getTokenType(){return tokenType;} public void setTokenType(String s){this.tokenType=s;}
  public Long getExpiresIn(){return expiresIn;} public void setExpiresIn(Long e){this.expiresIn=e;}
}
