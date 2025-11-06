package org.motionmakers.demo.dto;

public record AuthResponse(String token) {
}
/* Si fuese una clase quedaria asi:
 * public class AuthResponse{
 *   private String token;
 *
 *
 * public AuthResponse(String token){
 *   this.token = token;
 *  }
 *
 * public String getToken(){
 *   return this.token;
 * }
 *
 *
 *
 * } */