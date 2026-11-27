package com.bookadmin.mapper;

import com.bookadmin.entity.Book;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface BookMapper {
    List<Book> findAll();
    Book findById(Integer id);
    int addBook(Book book);
    int updateBook(Book book);
    int deleteById(Integer id);
}