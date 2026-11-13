package com.programacion.distribuida.authors.rest;

import com.programacion.distribuida.authors.db.Book;
import com.programacion.distribuida.authors.repo.BookRepository;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lombok.Getter;

import java.awt.*;
import java.util.List;
import java.util.Optional;

@Path("/books")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class BookRest {
    final BookRepository bookRepository;

    @Inject
    public BookRest( BookRepository bookRepository){
        this.bookRepository = bookRepository;
    }
    @GET
    public List<Book> findAll(){
        return bookRepository.listall();
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Integer id) {
        return bookRepository.findByOptional(id)
                .map(Response::ok)
                .orElse(Response.status(Response.Status.NOT_FOUND))
                .build();
    }
    @GET
    @Path("/find/{isbn}")
    public List<Author> findByBook(@PathParam("isdn") String isbn){
        return authorRepository.findByBook(isbn);
    }

}
