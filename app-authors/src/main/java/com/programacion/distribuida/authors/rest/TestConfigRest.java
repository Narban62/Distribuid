package com.programacion.distribuida.authors.rest;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import org.eclipse.microprofile.config.Config;
import org.eclipse.microprofile.config.ConfigProvider;
import org.eclipse.microprofile.config.inject.ConfigProperties;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.util.Optional;

@Path("/config")
public class TestConfigRest {
    @ConfigProperty(name = "quarkus.http.port", defaultValue = "8080")
    Integer port;

    @ConfigProperty(name = "app.name")
    String diAppname;

    @GET
    public String test(){
        //punto de  accesoal sistema de configuracion
         Config config = ConfigProvider.getConfig();
         //listar las funtesn
        config.getConfigSources().forEach(it->{
                    System.out.printf("[%d] %s%n", it.getOrdinal(), it.getName());
                });
        //recuperar un valor de cnfiguracion
        String appname = config.getValue("app.name",String.class);
        Optional<String>  apptitle = config.getOptionalValue("app.title",String.class);

        System.out.println("app.name="+appname);
        System.out.println("Port="+port);
        System.out.println("Diappname="+diAppname);
        if (apptitle.isPresent()){
            System.out.println("app.title"+apptitle.get());
        }else {
            System.out.println("app.title=--");
        }
        return "";
    }
}
