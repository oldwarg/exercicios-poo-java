package com.projeto.aulas.Listas.Lista_Classes.Q4;

public class Gabarito {
    public char respostaQuestao(int numeroQuestao){
        return respostas[numeroQuestao-1];
    }

    private char[] respostas = {
        'A', 'B', 'C', 'D', 'E', 'A', 'B', 'C', 'D', 'E', 'A', 'B', 'C', 'D', 'E'
    };
}