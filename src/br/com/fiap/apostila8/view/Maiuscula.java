package br.com.fiap.apostila8.view;

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class Maiuscula {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("digite uma palavra: ");

        String palavra = scanner.nextLine();

        System.out.println(palavra.toUpperCase());
    }

}
