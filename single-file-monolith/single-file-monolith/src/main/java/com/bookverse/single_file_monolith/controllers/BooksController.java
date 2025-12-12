package com.bookverse.single_file_monolith.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.bookverse.single_file_monolith.entities.Book;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/books")
public class BooksController {

    // **VERİ ERİŞİM SORUMLULUĞU**: Veri kaynağı doğrudan Controller içinde tutuluyor.
    private static final List<Book> books = new ArrayList<>();
    static {
        books.add(new Book(1, "Yazılım Tasarımı ve Mimarisi", "Özal YILDIRIM"));
        books.add(new Book(2, "Tasarım Desenleri", "Erich Gamma"));
        books.add(new Book(3, "Temiz Kod", "Robert C. Martin"));
    }

    // **SUNUM SORUMLULUĞU**: HTTP GET isteğini karşılar.
    @GetMapping
    public List<Book> getAllBooks() {
        return books; // Doğrudan listeyi döner
    }

    // **SUNUM, İŞ VE VERİ ERİŞİMİ SORUMLULUKLARI BİR ARADA**
    @GetMapping("/{id}")
    public ResponseEntity<Object> getBookById(@PathVariable int id) {

        // **İŞ MANTIĞI SORUMLULUĞU**: Basit doğrulama kuralı.
        if (id <= 0) {
            return ResponseEntity.badRequest().body("ID pozitif bir değer olmalıdır.");
        }

        // **VERİ ERİŞİM SORUMLULUĞU**: Veriyi doğrudan Controller içinde sorgular.
        Optional<Book> book = books.stream()
                                  .filter(b -> b.getId() == id)
                                  .findFirst();

        if (book.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(book.get());
    }
}