package com.programacion.distribuida.authors.rest;

import com.programacion.distribuida.authors.db.Book;
import com.programacion.distribuida.authors.dtos.BookDto;
import com.programacion.distribuida.authors.repo.BookRepository;
import com.programacion.distribuida.authors.services.interfaces.BookService;
import io.smallrye.stork.Stork;
import io.smallrye.stork.api.Service;
import io.smallrye.stork.api.ServiceInstance;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.security.Provider;
import java.util.List;
import java.util.Map;

@Path("/books")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class BookRest {
    final BookService bookService;

    @Inject
    public BookRest( BookService bookService){
        this.bookService = bookService;
    }
    @GET
    public List<BookDto> findAll(){
        return bookService.findAll();
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") String isbn) {
        return bookService.findByOptional(isbn)
                .map(Response::ok)
                .orElse(Response.status(Response.Status.NOT_FOUND))
                .build();
    }

    @GET
    @Path("/test")
    public String test() {

        Stork stork = Stork.getInstance();
        Map<String, Service> services = stork.getServices();

        services.forEach((name, service) -> {
            System.out.println("Servicio: " + name);

            service.getInstances()
                    .subscribe()
                    .with(instances -> {
                        instances.forEach(instance -> {
                            System.out.println("Instancia: " + instance);
                        });
                    }, failure -> {
                        failure.printStackTrace();
                    });
        });

        Service service = stork.getService("books-api");

        List<ServiceInstance> instances = service.getInstances()
                .await()
                .indefinitely();

        ServiceInstance serviceInstance = service.getLoadBalancer()
                .selectServiceInstance(instances);
        var ser = "Selected instance = %s:%d".formatted(serviceInstance.getHost(),serviceInstance.getPort());
        System.out.println(ser);



        return "test";
    }

}
