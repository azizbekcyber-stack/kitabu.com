package dasturlash.uz;

import dasturlash.uz.config.SpringConfig;
import dasturlash.uz.controller.MainController;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class Main {
    public static void main(String[] args) {
        // login: adminjon
        // pswd:  12345
//        ApplicationContext context = new ClassPathXmlApplicationContext("spring-config.xml");
        ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
        MainController mainController = (MainController) context.getBean("mainController");
        mainController.start();


    }

}