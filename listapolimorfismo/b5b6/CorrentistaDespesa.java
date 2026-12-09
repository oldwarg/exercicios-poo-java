package listasp2.listapolimorfismo.b5b6;

public class CorrentistaDespesa extends Correntista {
    protected DespesaIndividuo despesasPrevistas;
    public CorrentistaDespesa(String cpfCliente, float saldo, DespesaIndividuo despesas) {
        super(cpfCliente, saldo);
        this.despesasPrevistas = despesas;
    }
    public DespesaIndividuo getDespesasPrevistas() {
        return despesasPrevistas;
    }
}
