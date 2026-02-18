package org.example.utilities;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.example.security.UserPrincipal;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.function.Function;

public class JwtUtil {
    //clé
	  private static final String JWT_SECRET =
	            "gq5uSMPlEz4GrpTvysFHrMCggOkZOlVOa54bb5PVl9a=";

	    private SecretKey getSignKey() {
	        byte[] keyBytes = Decoders.BASE64.decode(JWT_SECRET);
	        return Keys.hmacShaKeyFor(keyBytes);
	    }


    //génerer le token
    public String generateToken(UserPrincipal userPrincipal) {
    	
    	try {
    		System.out.println("Génration du token");
    		 String jwt =  Jwts
    	                .builder()
    	                .subject(userPrincipal.getName()) // le sujet
    	                .issuedAt(new Date())
    	                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // la date d'expiration 1h
    	                .signWith(getSignKey(), Jwts.SIG.HS256) // la signature
    	                .compact();
    	        System.out.println("token" + jwt);// on compacte
    	        return jwt;
    		
    	}catch (Exception e) {
            e.printStackTrace(); // 
            throw e;
        }
       
    }

    //pour recupérer un claim
    public Claims getClaims(String token){
        return Jwts.parser()
                .verifyWith(getSignKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    //pour recupérer un claim en particulier
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = getClaims(token);
        return claimsResolver.apply(claims);
    }

    //pour recuperer email
    public String getSubjectEmail(String token){
    	try {
    		return extractClaim(token, Claims::getSubject);
    	}catch(ExpiredJwtException e){
    		return e.getClaims().getSubject();
    		
    	}
        
    }

    //pour recuperer la date d'expiration
    public Date getExpiration(String token){
        return extractClaim(token, Claims::getExpiration);
    }

    //pour verifier si token non expiré
    public boolean isExpired(String token){
        return getExpiration(token).before(new Date());
    }

    //pour verifié si token valide
    public boolean isValid(String token){
        try{
            Claims claims = getClaims(token);
            return claims.getSubject() != null;
        } catch(Exception e){
            return false;
        }
    }
}
