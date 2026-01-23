package com.demo.do_an.controller;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.demo.do_an.entities.Book;
import com.demo.do_an.entities.Borrow;
import com.demo.do_an.entities.User;
import com.demo.do_an.services.BookService;
import com.demo.do_an.services.BorrowService;

import java.time.LocalDate;

@Controller
@RequestMapping("/borrow")
public class BorrowController {

    private final BorrowService borrowService;
    private final BookService bookService;

    public BorrowController(BorrowService borrowService, BookService bookService) {
        this.borrowService = borrowService;
        this.bookService = bookService;
    }

    @PostMapping("/add/{bookId}")
    public String borrowBook(@PathVariable Long bookId,
                             HttpSession session,
                             RedirectAttributes redirectAttributes) {

        User user = (User) session.getAttribute("user");
        Book book = bookService.findById(bookId); // ✅ SỬA Ở ĐÂY

        if (user == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Vui lòng đăng nhập");
            return "redirect:/login";
        }

        if (book == null || book.getQuantity() <= 0) {
            redirectAttributes.addFlashAttribute("errorMessage", "Sách đã hết");
            return "redirect:/books";
        }

        Borrow borrow = new Borrow();
        borrow.setUser(user);
        borrow.setBook(book);
        borrow.setQuantity(1);
        borrow.setBorrowDate(LocalDate.now());

        borrowService.borrow(borrow);

        book.setQuantity(book.getQuantity() - 1);
        bookService.save(book);

        redirectAttributes.addFlashAttribute("successMessage", "Mượn sách thành công");
        return "redirect:/reader/borrows";
    }
}