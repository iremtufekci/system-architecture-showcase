package com.bookverse.single_file_monolith.repositories;

import com.bookverse.single_file_monolith.entities.Book; 
import java.util.List;
import java.util.Optional;

// Veri Erişim Katmanının (DAL) Arayüzü/Sözleşmesi
public interface BookRepository {
    Optional<Book> findById(int id);
    List<Book> findAll();
}