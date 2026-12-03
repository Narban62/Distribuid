package com.programacion.distribuida.authors.services;

import io.quarkus.runtime.ShutdownEvent;
import io.quarkus.runtime.StartupEvent;
import io.vertx.core.Vertx;
import io.vertx.ext.consul.CheckOptions;
import io.vertx.ext.consul.ConsulClient;
import io.vertx.ext.consul.ConsulClientOptions;
import io.vertx.ext.consul.ServiceOptions;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.net.Inet4Address;

@ApplicationScoped
public class BooksLifecycle {

    @Inject
    @ConfigProperty(name = "consul.host", defaultValue = "127.0.0.1")
    String consulHost;

    @Inject
    @ConfigProperty(name = "consul.port", defaultValue = "8500")
    Integer consulPort;

    @Inject
    @ConfigProperty(name = "quarkus.http.port", defaultValue = "8071")
    Integer appPort;

    @Inject
    @ConfigProperty(name = "app.name", defaultValue = "app-books")
    String appName;

    private String serviceId;

    public void init(@Observes StartupEvent event, Vertx vertx) {
        System.out.println("BooksLifecycle.init() called");

        try {
            ConsulClientOptions options = new ConsulClientOptions()
                    .setHost(consulHost)
                    .setPort(consulPort);

            ConsulClient client = ConsulClient.create(vertx, options);

            String ipAddress = Inet4Address.getLocalHost().getHostAddress();

            this.serviceId = "%s-%s:%d".formatted(appName, ipAddress, appPort);

            var checkUrl = "http://%s:%d/ping".formatted(ipAddress,appPort);

            var checkOptions = new CheckOptions()
                    .setHttp(checkUrl)
                    .setInterval("10s")
                    .setDeregisterAfter("10s");

            ServiceOptions serviceOptions = new ServiceOptions()
                    .setName(appName)
                    .setId(this.serviceId)
                    .setAddress(ipAddress)
                    .setPort(appPort)
                    .setCheckOptions(checkOptions);

            client.registerService(serviceOptions)
                    .onSuccess(it -> System.out.println("Registered with consul: " + this.serviceId))
                    .onFailure(it -> System.out.println("Failed to register: " + it.getMessage()));

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void destroy(@Observes ShutdownEvent event, Vertx vertx) {
        System.out.println("BooksLifecycle.destroy() called");

        try {
            ConsulClientOptions options = new ConsulClientOptions()
                    .setHost(consulHost)
                    .setPort(consulPort);

            ConsulClient client = ConsulClient.create(vertx, options);

            client.deregisterService(this.serviceId)
                    .onSuccess(it -> System.out.println("Deregistered from consul: " + this.serviceId))
                    .onFailure(it -> System.out.println("Failed to deregister: " + it.getMessage()));

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}