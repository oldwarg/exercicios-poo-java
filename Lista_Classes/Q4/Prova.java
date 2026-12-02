package com.projeto.aulas.Listas.Lista_Classes.Q4;

public class Prova {
    
    Gabarito gabarito;
    char[] respostas = new char[15];
    int cont = 0;
    int acertos = 0;
    double nota = 0;

    public Prova(Gabarito gabarito) {
        this.gabarito = gabarito;
    }

    public void respostaAluno(char resposta){
        if(cont < 15){
            respostas[cont] = Character.toUpperCase(resposta);
            cont++;
        }
    }

    public int acertos(){

        this.acertos = 0;
        this.nota = 0;

        for(int i = 1; i <= 15; i++){
            if(respostas[i-1] == gabarito.respostaQuestao(i)){
                acertos++;
                if(i <= 10){
                    nota += 0.5;
                }else if(i > 10){
                    nota += 1.0;
                }
            }
        }
        return acertos;
    }

    public double nota(){
        acertos();
        return nota;
    }

    public double maior(Prova prova){

        this.acertos();
        prova.acertos();

        if(this.acertos > prova.acertos){
            return this.nota;
        }else if(this.acertos < prova.acertos){
            return prova.nota;
        }else{
            if(this.nota > prova.nota){
                return this.nota;
            }else if(this.nota < prova.nota){
                return prova.nota;
            }else{
                return this.nota;
            }
        }
    }
}
