package com.krystoff.exercise_crude;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }
    public Book getBooksById(Long id){
       return bookRepository.findById(id).orElseThrow(() ->new BookNotFoundException(id + " Book Not Found"));
    }

    public void deleteBook(Long id){
        bookRepository.deleteById(id);
    }

    public Book updateBook(Long id, Book updatedBook){
        Book book = bookRepository.findById(id).orElseThrow();

        book.setTitle(updatedBook.getTitle());
        book.setAuthor(updatedBook.getAuthor());
        return bookRepository.save(book);
    }
    public Book addBook(Book book){
        return bookRepository.save(book);
    }
}
