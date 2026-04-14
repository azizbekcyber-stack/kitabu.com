package dasturlash.uz.controller;

import dasturlash.uz.container.ComponentContainer;
import dasturlash.uz.dto.Book;
import dasturlash.uz.dto.Category;
import dasturlash.uz.service.BookService;
import dasturlash.uz.service.StudentBookService;
import dasturlash.uz.util.ScannerUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.time.LocalDate;

@Controller
public class BookController {

    @Autowired
    private StudentBookService studentBookService;

    @Autowired
    private BookService bookService;

    public void start() {
        boolean loop = true;
        while (loop) {
            showMenu();
            int action = ScannerUtil.getAction();
            switch (action) {
                case 1 -> list();
                case 2 -> search();
                case 3 -> add();
                case 4 -> delete();
                case 5 -> studentBookService.booksOnHand();
                case 6 -> bookHistory();
                case 7 -> studentBookService.bestBooks();
                case 0 -> loop = false;
                default -> System.out.println("Mazgi bu hatoku.");
            }
        }
    }

    public void showMenu() {
        System.out.println("*** Book ***");
        System.out.println("1. Book list");
        System.out.println("2. Search");
        System.out.println("3. Add book");
        System.out.println("4. Remove book");
        System.out.println("5. Book on hand");
        System.out.println("6. Book history");
        System.out.println("7. Best books:");
        System.out.println("0. Exits");
    }

    public void add() {
        System.out.print("Enter title: ");
        String title = ComponentContainer.scannerText.next();

        System.out.print("Enter author: ");
        String author = ComponentContainer.scannerText.next();

        System.out.print("Enter category id: ");
        Integer categoryId = ComponentContainer.scannerNumber.nextInt();

        System.out.print("Enter available day: ");
        Integer availableDay = ComponentContainer.scannerNumber.nextInt();

        System.out.print("Enter publishDate (yyyy-MM-dd): ");
        String publishDate = ComponentContainer.scannerText.next();

        Category category = new Category();
        category.setId(categoryId);

        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setCategory(category);
        book.setPublishDate(LocalDate.parse(publishDate));
        book.setAvailableDay(availableDay);

        bookService.add(book);
    }

    public void list() {
        System.out.println("--- Book list ---");
        bookService.all();
    }

    public void search() {
        System.out.print("Enter query:");
        String query = ComponentContainer.scannerText.next();
        bookService.search(query);
    }

    public void delete() {
        System.out.print("Enter id:");
        Integer bookId = ComponentContainer.scannerNumber.nextInt();
        bookService.delete(bookId);
    }

    private void bookHistory() {
        System.out.print("Enter book Id:");
        Integer bookId = ComponentContainer.scannerNumber.nextInt();
        studentBookService.bookHistory(bookId);
    }
}