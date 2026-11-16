package com.programacion.distribuida.authors.dtos;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.Value;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
@ToString
@Value
public class BookDto implements Serializable {
    private String isbn;
    private String title;
    private  String price;

    private Integer inventorySold;
    private Integer inventrorySuplied;


    private List<AuthorDto> authors;

}
