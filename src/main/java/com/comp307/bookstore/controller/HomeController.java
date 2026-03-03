package com.comp307.bookstore.controller;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.comp307.bookstore.entity.Book;
import com.comp307.bookstore.service.BookService;

@Controller
public class HomeController {
	
	@Autowired
	private BookService bookService;
	
	@GetMapping("/")
	public String listBooks(Model model) {
		 List<Book> books = bookService.getAllBooks();
		 model.addAttribute("books", books);
		 model.addAttribute("totalBooks", books.size());
		 return "list";
	}
		 @PostMapping("/books")
		 public String saveBook(@Valid @ModelAttribute("book") Book book,
		                        BindingResult result,
		                        Model model) {

		     if (result.hasErrors()) {
		         return "add";
		     }

		     bookService.createBook(book);   

		     return "redirect:/";            
		 }	 
		 
	
	// 2. This handles the "Add New" button (http://localhost:8080/books/new)
    @GetMapping("/books/new")
    public String showAddForm(Model model) {
         // Create a blank book object so the form has something to bind to
         model.addAttribute("book", new Book()); 
         return "add"; // This MUST match your add.html filename
}
    @GetMapping("/books/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        // 1. You must get the specific book by its ID from the database
        Book book = bookService.getBookById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid book Id:" + id));
        
        // 2. Pass that single book to the model
        model.addAttribute("book", book);
        
        // 3. Return the edit template
        return "edit"; 
    }
    @PostMapping("/books/update/{id}")
    public String updateBook(@PathVariable Long id,
                             @Valid @ModelAttribute("book") Book book,
                             BindingResult result) {

        if (result.hasErrors()) {
            return "edit";
        }

        bookService.updateBook(id, book);
        return "redirect:/";
    }
    @GetMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return "redirect:/";
    }
    }

