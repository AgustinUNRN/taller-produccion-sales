package com.taller.produccion2.utils;

import com.nimbusds.jose.shaded.gson.internal.LinkedTreeMap;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;

@Component
public class UserLogged {

    public String getUsername() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication instanceof JwtAuthenticationToken auth) {
            return auth.getToken().getClaims().get("preferred_username").toString();
        } else {
            return null;
        }
    }
    public String getName(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication instanceof JwtAuthenticationToken auth) {
            return auth.getToken().getClaims().get("name").toString();
        } else {
            return null;
        }
    }
    public String getLastname(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication instanceof JwtAuthenticationToken auth) {
            return auth.getToken().getClaims().get("family_name").toString();
        } else {
            return null;
        }
    }
    public String getEmail(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication instanceof JwtAuthenticationToken auth) {
            return auth.getToken().getClaims().get("email").toString();
        } else {
            return null;
        }
    }
    public String getUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication instanceof JwtAuthenticationToken auth) {
            return auth.getToken().getClaims().get("sub").toString();
        }
        else {
            return null;
        }
    }

}
