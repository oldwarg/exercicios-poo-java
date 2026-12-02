package com.projeto.aulas.Listas.Lista_Classes.Q1;

public class Aluno {
    
    private String nome;
    private int matricula;
    private float n1;
    private float n2;
    private float nt;

    public Aluno(String nome, int matricula, float n1, float n2, float nt) {
        this.nome = nome;
        this.matricula = matricula;
        this.n1 = n1;
        this.n2 = n2;
        this.nt = nt;
    }

    public float media(){
        return ((this.n1)*2.5f+(this.n2)*2.5f+(this.nt)*2)/7;
    }

    public float finalNecessaria(){
        float quantoFaltaPraFinal;
        float media = this.media();
        if(media >= 4.0 && media <= 6.9){
            quantoFaltaPraFinal = 10 - media;
            return quantoFaltaPraFinal;
        }
        else{
            return 0;
        }
    }
}