package com.projeto.aulas.Listas.Lista_Classes.Q2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite dia, mês e ano: ");
        Data data = new Data(sc.nextInt(), sc.nextInt(), sc.nextInt());
        Data copia = data.clone();

        System.out.printf("Data: %02d de %s de %d\n", data.getDia(), data.getMesExtenso(), data.getAno());
        System.out.println("Bissexto: " + data.isBissexto());
        System.out.println("Comparação com cópia: " + data.compara(copia));

        sc.close();
    }
}
