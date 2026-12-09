package listasp2.listapolimorfismo.b5b6;

public class OperacoesBanco {
    public CorrentistaDespesa[] mesMarco(CorrentistaDespesa[] correntistas){
        CorrentistaDespesa[] novo;
        int cont = 0;
        for (int i = 0; i < correntistas.length; i++) {
            if(correntistas[i].despesasPrevistas.totalizaMes(3).getValor() <= correntistas[i].getSaldo()){
                cont++;
            }
        }

        novo = new CorrentistaDespesa[cont];

        cont = 0;

        for (int i = 0; i < correntistas.length; i++) {
            if(correntistas[i].despesasPrevistas.totalizaMes(3).getValor() <= correntistas[i].getSaldo()){
                novo[cont] = correntistas[i];
                cont++;
            }
        }

        return novo;
    }
}
