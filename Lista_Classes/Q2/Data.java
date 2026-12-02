package com.projeto.aulas.Listas.Lista_Classes.Q2;

public class Data {
    
    private int dia, mes, ano;

    public Data(int dia, int mes, int ano) {

        if(dia<1||mes<1||mes>12||ano<1){
            this.dia = 1;
            this.mes = 1;
            this.ano = 1;
            return;
        }

        this.ano = ano;

        int[] diasPorMes = { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };

        if(this.isBissexto()){
            diasPorMes[1] = 29;
        }

        if(dia > diasPorMes[mes-1]){
            this.dia = 1;
            this.mes = 1;
            this.ano = 1;
        }else{
            this.dia = dia;
            this.mes = mes;
        }
    }

    private String[] meses = { 
        "Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho", "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"
    };

    public int getDia() {
        return dia;
    }

    public int getMes() {
        return mes;
    }

    public String getMesExtenso(){
        return meses[this.mes-1];
    }

    public int getAno() {
        return ano;
    }

    public boolean isBissexto(){
        return(this.ano%4==0 && this.ano%100!=0 || (this.ano%400 == 0));
    }

    public int compara(Data data){
        if(this.ano > data.ano){
            return 1;
        }else if(this.ano < data.ano){
            return -1;
        }

        if (this.mes > data.mes) {
            return 1;
        } else if (this.mes < data.mes) {
            return -1;
        }

        if(this.dia > data.dia){
            return 1;
        }else if(this.dia < data.dia){
            return -1;
        }

        return 0;
    }

    public Data clone(){
        return new Data(this.dia, this.mes, this.ano);
    }

}
