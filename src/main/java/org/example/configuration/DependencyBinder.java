package org.example.configuration;

import org.example.db.MongodbManager;
import org.example.repositorie.CategorieRepositorie;
import org.example.repositorie.ProduitRepositorie;
import org.example.repositorie.UserRepositorie;
import org.example.service.AuthentificationService;
import org.example.service.CategorieService;
import org.example.service.ProduitService;
import org.example.service.UserService;
import org.glassfish.hk2.utilities.binding.AbstractBinder;

import javax.inject.Singleton;

public class DependencyBinder extends AbstractBinder {
    @Override
    protected void configure() {
        bind(MongodbManager.class).to(MongodbManager.class).in(Singleton.class);
        bind(UserRepositorie.class).to(UserRepositorie.class).in(Singleton.class);
        bind(UserService.class).to(UserService.class).in(Singleton.class);
        bind(AuthentificationService.class).to(AuthentificationService.class).in(Singleton.class);
        bind(ProduitRepositorie.class).to(ProduitRepositorie.class).in(Singleton.class);
        bind(ProduitService.class).to(ProduitService.class).in(Singleton.class);
        bind(CategorieRepositorie.class).to(CategorieRepositorie.class).in(Singleton.class);
        bind(CategorieService.class).to(CategorieService.class).in(Singleton.class);
    }
}
