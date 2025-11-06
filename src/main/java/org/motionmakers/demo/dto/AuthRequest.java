package org.motionmakers.demo.dto;

public record AuthRequest(String email, String password) {
}


/* Si fuese una clase quedaria asi:
* public class AuthRequest{
*   private String email;
*   private String password;
*
* public AuthRequest(String email, String password){
*   this.email = email;
*   this.password = password;
*  }
*
* public String getEmail(){
*   return this.email;
* }
*
*
*
* } */