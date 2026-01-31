package com.devsenior.cgil.bookservice.controller;

import com.devsenior.cgil.bookservice.model.Book;
import com.devsenior.cgil.bookservice.service.BookService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // Indica que esta clase es un controlador
@RequestMapping("/api/books") // Ruta base para todos los endpoints de este controlador
public class BookController { // Servicio RESTful

    @Autowired
    private BookService bookService;

    @GetMapping // Get /api/books
    public List<Book> getAllBooks() {
        return bookService.findAll();
    }

    @GetMapping("/{isbn}") // Get /api/books/{isbn} - Cuando esta entre {} es porque es dinamico, lo toma
                           // de la ruta
    public Book getByIsbn(@PathVariable String isbn) {
        return bookService.findById(isbn);
    }

    // Todos los metodos POST necesitan de un Body
    @PostMapping // POST /api/books -> Body: Book
    public Book newBook(@RequestBody Book book) {
        return bookService.create(book);
    }

    @PutMapping("/{isbn}") // PUT /api/books/{isbn} -> Body: Book
    private Book updateBook(@PathVariable String isbn, @RequestBody Book book) { // Usamos @PathVariable para obtener el
                                                                                 // isbn de la ruta y "@RequestBody"
                                                                                 // para obtener el libro del cuerpo de
                                                                                 // la solicitud
        return bookService.update(isbn, book);
    }

    @DeleteMapping("/{isbn}")
    public void deleteBook(@PathVariable String isbn) {
        bookService.delete(isbn);
    }

    // Cuando se crea un controlador con todas estas caracteristicas se llama
    // controlador rest full.
}
