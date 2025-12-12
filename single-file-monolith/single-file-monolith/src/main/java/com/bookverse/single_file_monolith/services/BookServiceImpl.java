package com.bookverse.single_file_monolith.services;

import com.bookverse.single_file_monolith.entities.Book;
import com.bookverse.single_file_monolith.repositories.BookRepository; // Repository arayüzünü import eder
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // Spring'e bu sınıfı bir Service (Hizmet) olarak kaydetmesini söyler.
public class BookServiceImpl implements BookService {

    // Bu, Repository'nin arayüzüne olan bağımlılıktır (DIP).
    private final BookRepository bookRepository;

    @Autowired
    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public Optional<Book> findBookById(int id) {
        // İŞ KURALI: Kontrol, Controller'dan buraya taşındı. (SRP)
        if (id <= 0) {
            throw new IllegalArgumentException("Kitap ID'si pozitif bir değer olmalıdır.");
        }
        // Veri erişimi için Repository'yi çağırır.
        return bookRepository.findById(id);
    }

    @Override
    public List<Book> findAllBooks() {
        return bookRepository.findAll();
    }
}