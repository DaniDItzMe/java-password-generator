package org.lessons.java.security;

import java.util.Scanner;

public class PasswordGenerator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Inserisci il tuo nome");
        String name = sc.nextLine();
        System.out.println("Inserisci il tuo cognome");
        String surname = sc.nextLine();
        System.out.println("Inserisci il tuo colore preferito");
        String color = sc.nextLine();
        System.out.println("Inserisci il tuo giorno di nascita");
        int day = sc.nextInt();
        System.out.println("Inserisci il tuo mese di nascita");
        int month = sc.nextInt();
        System.out.println("Inserisci il tuo anno di nascita");
        int year = sc.nextInt();
        int sumBirthDate = day + month + year;
        String password = name + "-" + surname + "-" + color + "-" + sumBirthDate;

        System.out.println("La tua nuova password è: " + password);

    }

}
