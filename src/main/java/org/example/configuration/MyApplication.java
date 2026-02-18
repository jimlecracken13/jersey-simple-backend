package org.example.configuration;

import org.glassfish.jersey.server.ResourceConfig;

import javax.ws.rs.ApplicationPath;

@ApplicationPath("/webapi")
public class MyApplication extends ResourceConfig {
	public MyApplication() {
        //enregistrer le package
        packages("org.example");
        register(new DependencyBinder());

    }
}
