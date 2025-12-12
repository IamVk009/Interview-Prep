package org.example.StreamApi.flatmapMethod.questions;

import org.example.StreamApi.flatmapMethod.Book;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Question4 {
    public static void main(String[] args) {
        // You have a List<Book>, where each Book has the following fields:
        // title, author (String), List<String> genres (Genres like "Fiction", "Thriller", "Science", etc.)
        // Extract all genres from the list of books.
        // Count how many books belong to each genre.
        // Store the result in a Map<String, Long>, where:
        // Key = Genre name
        // Value = Number of books in that genre
        // Print the result.

        List<Book> books = List.of(
                new Book("The Silent Patient", "Alex Michaelides", List.of("Thriller", "Mystery")),
                new Book("Dune", "Frank Herbert", List.of("Science Fiction", "Adventure")),
                new Book("1984", "George Orwell", List.of("Dystopian", "Science Fiction")),
                new Book("The Hobbit", "J.R.R. Tolkien", List.of("Fantasy", "Adventure")),
                new Book("The Girl with the Dragon Tattoo", "Stieg Larsson", List.of("Thriller", "Mystery")),
                new Book("Brave New World", "Aldous Huxley", List.of("Dystopian", "Science Fiction")),
                new Book("Neuromancer", "William Gibson", List.of("Science Fiction", "Cyberpunk"))
        );

        Map<String, Long> collect = books.stream()
                .flatMap(book -> book.getGenres().stream())
                .collect(Collectors.groupingBy(genre -> genre, Collectors.counting()));

        System.out.println(collect);

        // Extract all genres from the books.
        // Count how many unique authors have written books in each genre.
        // Store the result in a Map<String, Long>, where:
        // Key = Genre name
        // Value = Number of unique authors who have written in that genre
        // Print the result.

        Map<String, Long> collect1 = books.stream()
                .flatMap(book -> book.getGenres().stream())
                .collect(Collectors.groupingBy(author -> author, Collectors.counting()));

        System.out.println(collect1);



    }
}
