package com.example.bookstore.controller;

import com.example.bookstore.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    private List<Book> getSampleBooks() {
        List<Book> books = new ArrayList<>();
        books.add(new Book(1, "Spring MVC Cơ Bản", "Nguyễn Văn A", 250000));
        books.add(new Book(2, "Lập Trình Java Web", "Trần Thị B", 320000));
        books.add(new Book(3, "Thymeleaf Thực Hành", "Lê Văn C", 280000));
        books.add(new Book(4, "Spring Framework Nâng Cao", "Phạm Văn D", 450000));
        return books;
    }

    @GetMapping
    public String listBooks(Model model) {
        List<Book> books = getSampleBooks();
        model.addAttribute("books", books);
        model.addAttribute("pageTitle", "Danh Sách Sách");
        return "books/list";
    }

    @GetMapping("/{id}")
    public String bookDetail(@PathVariable("id") int id, Model model) {
        List<Book> books = getSampleBooks();
        Book foundBook = null;

        for (Book book : books) {
            if (book.getId() == id) {
                foundBook = book;
                break;
            }
        }

        model.addAttribute("book", foundBook);
        model.addAttribute("pageTitle", "Chi Tiết Sách");
        return "books/detail";
    }
}