package br.com.fiap.apostila8.view;

import java.util.Scanner;

public class Vogal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite uma palavra: ");

        String palavra = scanner.nextLine();

        palavra = palavra.replace("a", "*");
        palavra = palavra.replace("e", "*");
        palavra = palavra.replace("i", "*");
        palavra = palavra.replace("o", "*");
        palavra = palavra.replace("u", "*");

        System.out.println(palavra);
    }
}
