package com.pluralsight;

import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(String[] args) {

  Scanner keyboard = new Scanner(System.in);
        CellPhone userPhone1 = new CellPhone();

        System.out.print("What is serial number?");
        int serialNumber= keyboard.nextInt();
        keyboard.nextLine(); //looks for \n character
        userPhone1.setSerialNumber(serialNumber);

        System.out.print("What is the model of phone");
        String model = keyboard.nextLine();
        userPhone1.setModel(model);

        System.out.print("What is carrier");
        String carrier= keyboard.nextLine();
        userPhone1.setModel(model);

    }
}
