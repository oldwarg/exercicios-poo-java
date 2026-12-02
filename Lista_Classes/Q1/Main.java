package com.projeto.aulas.Listas.Lista_Classes.Q1;

public class Main {
    public static void main(String[] args) {
        Aluno a1 = new Aluno("joao", 123, 7, 5, 0);

        float media = a1.media();
        System.out.println(media);
        float r = a1.finalNecessaria();
        System.out.println(r);
    }
}