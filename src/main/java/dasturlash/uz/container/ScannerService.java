package dasturlash.uz.container;

import org.springframework.stereotype.Service;

import java.util.Scanner;

@Service
public class ScannerService {
    public static Scanner scannerText = new Scanner(System.in);
    public static Scanner scannerNumber = new Scanner(System.in);
}