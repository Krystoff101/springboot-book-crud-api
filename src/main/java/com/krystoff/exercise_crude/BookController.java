package com.krystoff.exercise_crude;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookServices) {
        this.bookService = bookServices;
    }

    @GetMapping
    public ResponseEntity< List<Book>> getBook(){
        List<Book> books = bookService.getAllBooks();
        return ResponseEntity.ok(books);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id){
         Book book = bookService.getBooksById(id);
         return ResponseEntity.ok(book);
    }

    @DeleteMapping("/{id}")
    public  ResponseEntity<Void>deleteBook(@PathVariable Long id){
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(
            @PathVariable Long id,
            @RequestBody  Book updateBook){
       Book savedBook = bookService.updateBook(id,updateBook);
       return ResponseEntity.ok(savedBook);
    }
    @PostMapping
    public ResponseEntity<Book> addBook(@Valid @RequestBody  Book book){
        Book savedBook = bookService.addBook(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBook);
    }
}
