package Lista_Polimorfismo.B5.B6;

import Lista_Polimorfismo.B5.DespesaIndividuo;

public class CorrentistaDespesa extends Correntista {

    private DespesaIndividuo despesasPrevistas;

    public CorrentistaDespesa(String cpfCliente, float saldo, DespesaIndividuo despesas) {
        super(cpfCliente, saldo);
        this.despesasPrevistas = despesas;
    }

    public DespesaIndividuo getDespesasPrevistas() {
        return despesasPrevistas;
    }

    public CorrentistaDespesa[] marco(CorrentistaDespesa[] despesasCorrentista){
        int qtd = 0;
        for(int i = 0; i < despesasCorrentista.length; i++){
                if((despesasCorrentista[i].getDespesasPrevistas().totalizaMes(3)).getValor() <= despesasCorrentista[i].getSaldo()){
                    qtd++;
                }
        }
        CorrentistaDespesa[] novo = new CorrentistaDespesa[qtd];

        int y = 0;
        for(int i = 0; i < despesasCorrentista.length; i++){
                if((despesasCorrentista[i].getDespesasPrevistas().totalizaMes(3)).getValor() <= despesasCorrentista[i].getSaldo()){
                    novo[y] = despesasCorrentista[i];
                    y++;
                }
        }

        return novo;
    }
}
