package Lista_Heranca.Q2;

public class EquipamentoCorrigido extends Equipamento{

    private int mesCorrente;
    private int[] mesCompra;
    
    public EquipamentoCorrigido(int numeroEquipamentos){
        super(numeroEquipamentos);
        this.mesCompra = new int[numeroEquipamentos];
        this.mesCorrente = 1;
    }

    public int getMesCompra(int numero){
        return mesCompra[numero];
    }

    public void setMesCompra(int numero, int mes){
        this.mesCompra[numero] = mes;
    }

    public void corrige(int percentual){
        int novoValor = 0;
        for(int i = 0; i < getNumeroEquipamentos(); i++){
            if(mesCompra[i] == mesCorrente){
                novoValor = getValor(i) + (getValor(i) * percentual/100);
                setValor(i, novoValor);
            }
        }

        if(mesCorrente == 12){
            mesCorrente = 1;
        }else{
            mesCorrente++;
        }
    }

    public void substitui(EquipamentoCorrigido outroEquipamento){
        if(this.getNumeroEquipamentos() == outroEquipamento.getNumeroEquipamentos()){
            for(int i = 0; i < getNumeroEquipamentos(); i++){
                this.setValor(i, outroEquipamento.getValor(i));
                this.mesCompra[i] = outroEquipamento.mesCompra[i];
            }
        }
    }
}
