package Lista_Heranca.Q2;

public class Equipamento {
    
    private int[] valor;

    public Equipamento(int numeroEquipamentos){
        this.valor = new int[numeroEquipamentos];
    }

    public int getNumeroEquipamentos(){
        return valor.length;
    }

    public int getValor(int numero){
        return valor[numero];
    }

    public void setValor(int numero, int valor){
        this.valor[numero] = valor;
    }
}
