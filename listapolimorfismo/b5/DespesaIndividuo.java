package listasp2.listapolimorfismo.b5;

public class DespesaIndividuo {
    private String cpf;
    DespesaMes[] despesas;

    public DespesaIndividuo(String cpf, DespesaMes[] despesas){
        this.cpf = cpf;
        this.despesas = despesas;
    }

    public String getCpf(){
        return cpf;
    }

    public DespesaMes totalizaMes(int mes){
        float total = 0;
        for (int i = 0; i < despesas.length; i++) {
            if(despesas[i].getMes() == mes){

                total += despesas[i].getValor();
            }
        }
        return new DespesaMes(mes, total);
    }

}