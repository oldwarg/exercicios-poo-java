package listasp2.listapolimorfismo.q2;

public class Pluviometro {
    protected String tipo;

    public Pluviometro(String tipo){
        this.tipo = tipo;
    }

    public String getTipo(){
        return tipo;
    }

    public int getPeso(){
        if(tipo.equals("Chuva")){
            return 1000;
        }else if(tipo.equals("Granizo")){
            return 2000;
        }else if(tipo.equals("Vento")){
            return 500;
        }

        return -1;
    }

    public int getCapacidade(){
        if(tipo.equals("Chuva")){
            return 5000;
        }else if(tipo.equals("Granizo")){
            return 8000;
        }else if(tipo.equals("Vento")){
            return 3000;
        }

        return -1;
    }
}
