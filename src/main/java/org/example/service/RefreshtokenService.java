package org.example.service;

import org.example.dto.Response.RefreshResponse;
import org.example.model.RefreshTokenModel;
import org.example.security.UserPrincipal;
import org.example.utilities.JwtUtil;

import javax.ws.rs.ext.Provider;


public class RefreshtokenService {
    public JwtUtil jwtUtil;
    public RefreshtokenService(){
        this.jwtUtil = new JwtUtil();
    }
    public RefreshResponse getRefresh(UserPrincipal userPrincipal){
        //logique pour implementer
        //generer l'access token ici
        String accessToken = jwtUtil.generateToken(userPrincipal);
        //generer le refresh
        RefreshTokenModel refreshTokenModel = new RefreshTokenModel();
        //les combinés
        return null;
    }
}
