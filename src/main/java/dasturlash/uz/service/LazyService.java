package dasturlash.uz.service;

import dasturlash.uz.controller.MainController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

@Lazy
@Service
public class LazyService {
    private MainController mainController;

    @Autowired
    public LazyService(MainController mainController) {
        this.mainController = mainController;
    }
}
