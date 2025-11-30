package org.example.configuration;

import java.util.Scanner;

public class MyScanner {
    private static MyScanner instance;
    private Scanner scanner;

    private MyScanner() {
        this.scanner = new Scanner(System.in);
    }

    public static MyScanner getInstance() {
        if (instance == null) {
            instance = new MyScanner();
        }

        return instance;
    }

    public String getString(String prompt) {
        System.out.println(prompt);
        return scanner.nextLine();
    }

    public int getInt(String prompt) {
        int numero = -1;
        boolean esValido = false;

        do{
            System.out.println(prompt);
            try{
                numero = scanner.nextInt();
                scanner.nextLine();
                esValido = true;
            }catch(java.util.InputMismatchException e){
                System.err.println("Error: Ingrese un número valido");
                scanner.nextLine();
            }
        }while(!esValido);

        return numero;
    }
}
