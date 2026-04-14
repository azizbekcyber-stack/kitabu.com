package dasturlash.uz.controller;

import dasturlash.uz.util.ScannerUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class AdminController {

    @Autowired
    private BookController bookController;

    @Autowired
    private CategoryController categoryController;

    @Autowired
    private StudentProfileController studentProfileController;

    @Autowired
    private ProfileController profileController;

    public void start() {
        boolean loop = true;
        while (loop) {
            showMenu();
            int action = ScannerUtil.getAction();
            switch (action) {
                case 1 -> bookController.start();
                case 2 -> categoryController.start();
                case 3 -> studentProfileController.start();
                case 4 -> profileController.start();
                case 0 -> loop = false;
                default -> System.out.println("Wrong action");
            }
        }
    }

    private void showMenu() {
        System.out.println("*** Menu ***");
        System.out.println("1. Book");
        System.out.println("2. Category");
        System.out.println("3. Student");
        System.out.println("4. Profile");
        System.out.println("0. Exit");
    }
}