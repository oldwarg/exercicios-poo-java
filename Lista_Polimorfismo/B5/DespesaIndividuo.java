package Lista_Polimorfismo.B5;

public class DespesaIndividuo {

    private String cpf;
    private DespesaMes[] despesas;

    public DespesaIndividuo(String cpf, DespesaMes[] despesas){
        this.cpf = cpf;
        this.despesas = despesas;
    }

    public String getCpf(){
        return cpf;
    }

    public DespesaMes totalizaMes(int mes){
        float soma = 0;
        for(int i = 0; i < despesas.length; i++){
            if(despesas[i].getMes() == mes){
                soma += despesas[i].getValor();
            }
        }
        DespesaMes novo = new DespesaMes(mes, soma);
        return novo;
    }
}
