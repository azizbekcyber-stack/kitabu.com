package dasturlash.uz.controller;

import dasturlash.uz.container.ComponentContainer;
import dasturlash.uz.container.ScannerService;
import dasturlash.uz.dto.Profile;
import dasturlash.uz.service.*;
import dasturlash.uz.util.ScannerUtil;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

import java.util.Scanner;

@Controller
public class MainController {
    @Autowired
    private SessionFactory sessionFactory;
    //    @Qualifier("initService")
    private InitService initService;
    //    @Autowired
    private BookService bookService;
    //    @Autowired
    private AuthService authService;
    //    @Autowired
    private CategoryService categoryService;
    //    @Autowired
    private ScannerService scannerService;
    //    @Autowired
    private Scanner scannerNumber;
    //    @Autowired
    private LazyService lazyService;

    @Autowired
    public MainController(InitService initService, BookService bookService, AuthService authService,
                          CategoryService categoryService, ScannerService scannerService,
                          Scanner scannerNumber, @Lazy LazyService lazyService) {
        this.initService = initService;
        this.bookService = bookService;
        this.authService = authService;
        this.categoryService = categoryService;
        this.scannerService = scannerService;
        this.scannerNumber = scannerNumber;
        this.lazyService = lazyService;
    }

    // lesson finished
    public void start() {
        initService.initCreateFile();
        initService.initAdmin();
        initService.initTestStudent();

        boolean loop = true;
        while (loop) {
            showMenu();
            int action = ScannerUtil.getAction();
            switch (action) {
                case 1:
                    bookService.all();
                    break;
                case 2:
                    search();
                    break;
                case 3:
                    byCategory();
                    break;
                case 4:
                    login();
                    break;
                case 5:
                    registration();
                    break;
                case 0:
                    loop = false;
                    break;
                default:
                    System.out.println("Mazgi bu hatoku.");
            }

        }

    }

    public void showMenu() {
        System.out.println("*** Main Menu ***");
        System.out.println("1. BookList");
        System.out.println("2. Search");
        System.out.println("3. By category");
        System.out.println("4. Login");
        System.out.println("5. Registration");
        System.out.println("0. Exit");
    }

    public void login() {
        System.out.print("Enter login: ");
        String login = scannerService.scannerText.next();

        System.out.print("scannerText password: ");
        String password = ComponentContainer.scannerText.next();
        //
        authService.login(login, password);
    }

    public void registration() {
        System.out.print("Enter name: ");
        String name = ComponentContainer.scannerText.next();

        System.out.print("Enter surname: ");
        String surname = ComponentContainer.scannerText.next();

        System.out.print("Enter phone: ");
        String phone = ComponentContainer.scannerText.next();

        System.out.print("Enter login: ");
        String login = ComponentContainer.scannerText.next();

        System.out.print("Enter password: ");
        String password = ComponentContainer.scannerText.next();

        Profile profile = new Profile();
        profile.setName(name.trim());
        profile.setSurname(surname.trim());
        profile.setPhone(phone.trim());

        profile.setLogin(login.trim()); // valish
        profile.setPassword(password.trim()); // 222

        authService.registration(profile);
    }

    public void search() {
        System.out.print("Enter query:");
        String query = ComponentContainer.scannerText.next();
        bookService.search(query);
    }

    public void byCategory() {
        categoryService.list();
        System.out.print("Enter category id:");
        Integer categoryId = ComponentContainer.scannerNumber.nextInt();
        bookService.byCategoryId(categoryId);
    }

    public void setInitService(InitService initService) {
        this.initService = initService;
    }

    public void setBookService(BookService bookService) {
        this.bookService = bookService;
    }

    public void setAuthService(AuthService authService) {
        this.authService = authService;
    }

    public void setCategoryService(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    public void setScannerService(ScannerService scannerService) {
        this.scannerService = scannerService;
    }
}
