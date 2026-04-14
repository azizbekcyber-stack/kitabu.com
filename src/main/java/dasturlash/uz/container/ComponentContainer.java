package dasturlash.uz.container;

import dasturlash.uz.dto.Profile;
import org.springframework.stereotype.Component;


import java.util.Scanner;

@Component
public class ComponentContainer {
    public static Scanner scannerText = new Scanner(System.in);
    public static Scanner scannerNumber = new Scanner(System.in);


    public static Profile currentProfile;
}
