package br.com.fiap.apostila8.view;

import java.util.Scanner;

public class TesteString {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite seu email: ");

        String email = scanner.nextLine();
        int pontuacao = email.indexOf(".");
        int posicao = email.indexOf("@");
        if (posicao != -1 && pontuacao != -1) {
            System.out.println("Email valido");
        } else {
            System.out.println("email invalido");
        }
        System.out.println("email: " + email.substring(0,posicao));
        System.out.println("dominio: " + email.substring(posicao + 1));

    }
}
