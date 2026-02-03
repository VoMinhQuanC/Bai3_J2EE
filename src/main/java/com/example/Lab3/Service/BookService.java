package com.example.Lab3.Service;

import com.example.Lab3.Model.Book;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private List<Book> books = new ArrayList<>();
    private Long nextId = 1L; // ID tự tăng bắt đầu từ 1

    // Lấy danh sách sách
    public List<Book> getAllBooks() {
        return books;
    }

    // Thêm sách mới
    public void addBook(Book book) {
        book.setId(nextId++);
        books.add(book);
    }

    // Lấy sách theo ID (dùng Optional để tránh lỗi null)
    public Optional<Book> getBookById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst();
    }

    // Cập nhật sách
    public void updateBook(Book updatedBook) {
        books.stream()
                .filter(book -> book.getId().equals(updatedBook.getId()))
                .findFirst()
                .ifPresent(book -> {
                    book.setTitle(updatedBook.getTitle());
                    book.setAuthor(updatedBook.getAuthor());
                });
    }

    // Xóa sách
    public void deleteBook(Long id) {
        books.removeIf(book -> book.getId().equals(id));
    }
}