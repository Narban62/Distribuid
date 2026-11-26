package com.programacion.distribuida.authors.rest;

import io.vertx.core.Vertx;
import io.vertx.ext.consul.ConsulClient;
import io.vertx.ext.consul.ConsulClientOptions;
import io.vertx.ext.consul.Service;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import org.eclipse.microprofile.config.Config;
import org.eclipse.microprofile.config.ConfigProvider;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import java.util.Optional;

@Path("/config")
public class TestConfigRest {
    @ConfigProperty(name = "quarkus.http.port", defaultValue = "8080")
    Integer port;

    @ConfigProperty(name = "app.name")
    String diAppname;

    @Inject
    Vertx vertx;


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



    @GET
    @Path("/test2")
    public String test2(){
        ConsulClientOptions options = new ConsulClientOptions()
            .setHost("127.0.0.1")
            .setPort(8500);
        ConsulClient client = ConsulClient.create(vertx,options);
        var response = client.catalogServiceNodes("app-authors");

        response.onComplete(it -> {
            if (it.succeeded()) {
                System.out.println("modify index: " + it.result().getList());
                for (Service service : it.result().getList()) {
                    System.out.println("Service node: " + service.getNode());
                    System.out.println("Service address: " + service.getAddress());
                    System.out.println("Service port: " + service.getPort());
                }
            } else {
                it.cause().printStackTrace();
            }
        });
        return "buenas";
    }
}
