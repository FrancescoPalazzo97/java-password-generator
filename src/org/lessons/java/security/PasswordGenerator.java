package org.lessons.java.security;

import java.util.Scanner;

public class PasswordGenerator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String password = "";

        System.out.print("Inserisci il tuo nome: ");
        password += in.nextLine().toLowerCase() + "-";

        System.out.print("Inserisci il tuo cognome: ");
        password += in.nextLine().toLowerCase() + "-";

        System.out.print("inserisci il tuo colore preferito: ");
        password += in.nextLine().toLowerCase() + "-";

        int sum = 0;

        System.out.print("Inserisci giorno di nascita: ");
        sum += in.nextByte();

        System.out.print("Inserisci mese di nascita: ");
        sum += in.nextByte();

        System.out.print("Inserisci anno di nascita: ");
        sum += in.nextInt();

        password += sum;

        System.out.println("La tua data password è: " + password);
    }
}
