package com.projeto.aulas.Listas.Lista_Classes.Q2.Q3;

import com.projeto.aulas.Listas.Lista_Classes.Q2.Data;

public class Voo {
    
    private int numero;
    private Data data;
    
    public Voo(int numero, Data data) {
        this.numero = numero;
        this.data = data;
    }

    private int[] passageiros = new int[100];

    public int getVoo() {
        return numero;
    }

    public Data getData() {
        return data;
    }

    public boolean ocupa(int numero){
        if(passageiros[numero-1] != 1){
            passageiros[numero-1] = 1;
            return true;
        }
        return false;
    }

    public int proximoLivre(){
        for(int i = 0; i < passageiros.length; i++){
            if(passageiros[i] != 1){
                return i+1;
            }
        }

        return -1;
    }
    
    public boolean verifica(int numero){
        return passageiros[numero-1] == 1;
    }

    public int vagas(){
        int livre = 0;
        for(int i = 0; i < 100; i++){
            if(passageiros[i] != 1){
                livre++;
            }
        }

        return livre;
    }

    public Voo clone(){
        Voo clone = new Voo(this.numero, this.data.clone());

        clone.passageiros = this.passageiros.clone();

        return clone;
    }
}
