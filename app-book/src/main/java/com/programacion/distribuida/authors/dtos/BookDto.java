package com.programacion.distribuida.authors.dtos;

import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@ToString
@Builder
public class BookDto implements Serializable {
    private String isbn;
    private String title;
    private BigDecimal price;

    private Integer inventorySold;
    private Integer inventorySupplied;

    private List<AuthorDto> authors;

}
