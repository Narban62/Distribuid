package com.programacion.distribuida.authors.services.interfaces;

import com.programacion.distribuida.authors.db.Book;
import com.programacion.distribuida.authors.dtos.BookDto;

import java.util.List;
import java.util.Optional;

public interface BookService {
    List<BookDto> findAll();
    Optional<BookDto> findByOptional(String isbn);
}
