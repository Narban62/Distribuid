package com.programacion.distribuida.authors.config;

import com.programacion.distribuida.authors.clients.AuthorRestClient;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.rest.client.RestClientBuilder;




@ApplicationScoped
public class RestClient {

    @Inject
    @ConfigProperty(name = "ap.authors.url")
    String authorsUrl;
    @Produces
    @ApplicationScoped
    public AuthorRestClient authorRestClient() {
     return RestClientBuilder.newBuilder()
                .baseUri("http://localhost:8070")
                .build(AuthorRestClient.class);
    }

}
