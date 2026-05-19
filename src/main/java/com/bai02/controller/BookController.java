package com.bai02.controller;

import com.bai02.model.Book;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {
    private List<Book> books = new ArrayList<>();

    public BookController() {
        books.add(new Book(1L, "Book 1", "Nguyễn Xuân Ánh", 2020, 10));
        books.add(new Book(2L, "Book 2", "Author 2", 2021, 15));
        books.add(new Book(3L, "Book 3", "Nguyễn Xuân Ánh", 2022, 20));
    }

    @GetMapping
    public List<Book> getAllBooks(@RequestParam(required = false) String author) {
        if (author == null){
            return books;
        }

        List<Book> results = new ArrayList<>();

        books.stream().filter(book -> book.getAuthor().equals(author)).forEach(results::add);

        return results;
    }

    @GetMapping({"/{id}"})
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        Book book = books.stream().filter(b -> b.getId().equals(id)).findFirst().orElse(null);

        if (book != null){
            return ResponseEntity.ok(book);
        }

        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody Book book) {
        books.add(book);
        return ResponseEntity.status(201).body(book);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book updateBook) {
        Book existingBook = books.stream().filter(b -> b.getId().equals(id)).findFirst().orElse(null);

        if (existingBook != null){
            existingBook.setTitle(updateBook.getTitle());
            existingBook.setAuthor(updateBook.getAuthor());
            existingBook.setYear(updateBook.getYear());
            existingBook.setQuantity(updateBook.getQuantity());
            return ResponseEntity.ok(existingBook);
        }

        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Book> updateQuantity(@PathVariable Long id, @RequestBody Book book){
        Book existingBook = books.stream().filter(b -> b.getId().equals(id)).findFirst().orElse(null);

        if(existingBook != null){
            existingBook.setQuantity(book.getQuantity());
            return ResponseEntity.ok(existingBook);
        }

        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Book> deleteBookById(@PathVariable Long id){
        Book removeBook = books.stream().filter(b -> b.getId().equals(id)).findFirst().orElse(null);

        if (removeBook != null){
            books.remove(removeBook);
            return ResponseEntity.ok().build();
        }

        return ResponseEntity.notFound().build();
    }
}
