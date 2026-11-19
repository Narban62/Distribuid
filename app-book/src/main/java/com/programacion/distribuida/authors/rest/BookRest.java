package com.programacion.distribuida.authors.rest;

import com.programacion.distribuida.authors.db.Book;
import com.programacion.distribuida.authors.dtos.BookDto;
import com.programacion.distribuida.authors.repo.BookRepository;
import com.programacion.distribuida.authors.services.interfaces.BookService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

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
}
