package Lista_Polimorfismo.Q2;

public class CaminhaoBeta extends Caminhao {

    private Pluviometro[] pluviometros;
    private int qtdAtual = 0;

    public CaminhaoBeta(int quantidade) {
        super(quantidade);
        this.pluviometros = new Pluviometro[quantidade];
    }

    @Override 
    public void inserePluviometro(Pluviometro p){

        boolean flag = true;

        for(int i = 0; i < qtdAtual; i++){
            if(pluviometros[i].getTipo().equals(p.getTipo())){
                flag = false;
                break;
            }
        }

        if(flag && qtdAtual < pluviometros.length){
            qtdAtual++;
            this.pluviometros[qtdAtual] = p;
        }
    }
}
