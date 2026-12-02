
public class VooH extends Voo {

    private int numeroVagas;
    private int vagasFumantes;

    public VooH(int numero, Data data, int numeroVagas, int vagasFumantes) {
        super(numero, data);
        this.numeroVagas = numeroVagas;
        this.vagasFumantes = vagasFumantes;

        this.passageiros = new int[numeroVagas];
    }

    public int maxVagas(){
        return numeroVagas;
    }

    public int cadeirasFumantes(){
        return vagasFumantes;
    }

    public char tipo(int numeroCadeira){
        int vagasNaoFumantes = this.numeroVagas - this.vagasFumantes;

        if(numeroCadeira > vagasNaoFumantes){
            return 'F';
        }else{
            return 'N';
        }
    }
}