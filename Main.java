package org.example;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Adicione o valor de entrada: ");

        double entrada = teclado.nextDouble();

        System.out.println("Adiciona a quantidade de entrada: ");

        int entradaquat = teclado.nextInt();

        System.out.println("adicione o valor da meia entrada: ");
        double halfentrada = teclado.nextDouble();
        System.out.println("adiciona a quantidade de meia entrada: ");
        int halfentradaquat = teclado.nextInt();
        teclado.close();

        double totalarrecadadoInteira = entrada * entradaquat;

        double totalarrecadadoHalf = halfentrada * halfentradaquat;

        double totaldasessao = totalarrecadadoHalf + totalarrecadadoInteira;

        System.out.println("Ingressos inteiros: " + totalarrecadadoInteira);
        System.out.println("Ingressos meia-entradas: " + totalarrecadadoHalf);
        System.out.println("valor total arrecadado: " + totaldasessao);
        System.out.println("valor medio arrecadado: " + totaldasessao / 2);

    }
}
