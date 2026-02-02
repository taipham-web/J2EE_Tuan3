package book.bookshop.controller;

import book.bookshop.entity.Book;
import book.bookshop.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class HomeController {
    
    private final BookService bookService;
    
    // Hiển thị danh sách sách
    @GetMapping({"/", "/books"})
    public String index(Model model) {
        List<Book> books = bookService.getAllBooks();
        model.addAttribute("books", books);
        return "index";
    }
    
    // Hiển thị form thêm sách mới
    @GetMapping("/books/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        return "add";
    }
    
    // Xử lý thêm sách mới
    @PostMapping("/books/add")
    public String addBook(@ModelAttribute Book book, RedirectAttributes redirectAttributes) {
        bookService.saveBook(book);
        redirectAttributes.addFlashAttribute("message", "Thêm sách thành công!");
        return "redirect:/books";
    }
    
    // Hiển thị form sửa sách
    @GetMapping("/books/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Book book = bookService.getBookById(id);
        if (book == null) {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy sách!");
            return "redirect:/books";
        }
        model.addAttribute("book", book);
        return "edit";
    }
    
    // Xử lý cập nhật sách
    @PostMapping("/books/edit/{id}")
    public String updateBook(@PathVariable Long id, @ModelAttribute Book book, RedirectAttributes redirectAttributes) {
        book.setId(id);
        bookService.saveBook(book);
        redirectAttributes.addFlashAttribute("message", "Cập nhật sách thành công!");
        return "redirect:/books";
    }
    
    // Xóa sách
    @GetMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Book book = bookService.getBookById(id);
        if (book == null) {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy sách!");
            return "redirect:/books";
        }
        bookService.deleteBook(id);
        redirectAttributes.addFlashAttribute("message", "Xóa sách thành công!");
        return "redirect:/books";
    }
}
