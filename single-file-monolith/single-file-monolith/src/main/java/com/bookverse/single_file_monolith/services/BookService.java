package com.bookverse.single_file_monolith.services;

import com.bookverse.single_file_monolith.entities.Book;
import java.util.List;
import java.util.Optional;

// İş Mantığı Katmanının dış dünyaya sunduğu arayüz.
public interface BookService {
    Optional<Book> findBookById(int id);
    List<Book> findAllBooks();
}