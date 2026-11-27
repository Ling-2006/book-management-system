package com.bookadmin.service;

import com.bookadmin.entity.Book;
import java.util.List;

public interface BookService {
    List<Book> findAll();
    Book getById(Integer id);
    int addBook(Book book);
    int updateBook(Book book);
    int deleteBook(Integer id);
}