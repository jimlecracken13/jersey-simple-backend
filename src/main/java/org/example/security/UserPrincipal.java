package org.example.security;

import java.security.Principal;

public class UserPrincipal implements Principal {
    String email;
    //construire l'useur principal à travers son email et son mot de passe
    public UserPrincipal(String email) {
        this.email = email;
    }


    @Override
    public String getName() {
        return email;
    }


}
