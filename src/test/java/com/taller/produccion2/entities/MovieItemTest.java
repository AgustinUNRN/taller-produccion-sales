package com.taller.produccion2.entities;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

public class MovieItemTest {
    @Test
    public void testConstructor() {
        MovieItem movieItem = new MovieItem(
                "1",
                "2",
                "pepe", 2,
                BigDecimal.valueOf(2),
                "https://google.com"

        );
        Assertions.assertEquals("1", movieItem.getId());
        Assertions.assertEquals("2", movieItem.getMovieId());
        Assertions.assertEquals("pepe", movieItem.getTitle());
    }
    @Test
    public void tesPrePersist(){
        MovieItem movieItem = new MovieItem(
                "1",
                "2",
                "pepe", 2,
                BigDecimal.valueOf(2),
                "https://google.com"

        );
        movieItem.prePersist();
        Assertions.assertEquals(BigDecimal.valueOf(4), movieItem.getPrice());
    }
    @Test
    public void validate(){
        MovieItem movieItem = new MovieItem(
                "1",
                "2",
                "pepe", 2,
                BigDecimal.valueOf(2),
                "https://google.com"

        );
        movieItem.validate();
    }
    @Test
    public void tryToValidateWithNullMovieId(){
        MovieItem movieItem = new MovieItem(
                "1",
                null,
                "pepe", 2,
                BigDecimal.valueOf(2),
                "https://google.com"

        );
        Assertions.assertThrows(IllegalArgumentException.class, movieItem::validate);
    }
    @Test
    public void tryToValidateWithBlankMovieId(){
        MovieItem movieItem = new MovieItem(
                "1",
                "",
                "pepe", 2,
                BigDecimal.valueOf(2),
                "https://google.com"

        );
        Assertions.assertThrows(IllegalArgumentException.class, movieItem::validate);
    }
    @Test
    public void tryToValidateWithNullTitle(){
        MovieItem movieItem = new MovieItem(
                "1",
                "2",
                null, 2,
                BigDecimal.valueOf(2),
                "https://google.com"

        );
        Assertions.assertThrows(IllegalArgumentException.class, movieItem::validate);
    }

}
