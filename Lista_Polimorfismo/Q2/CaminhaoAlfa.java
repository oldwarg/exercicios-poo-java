package Lista_Polimorfismo.Q2;

public class CaminhaoAlfa extends Caminhao {

    private Pluviometro[] pluviometros;
    private int qtdAtual = 0;
    private int pesoTotal = 0;

    public CaminhaoAlfa(int quantidade) {
        super(quantidade);
        this.pluviometros = new Pluviometro[quantidade];
    }

    @Override 
    public void inserePluviometro(Pluviometro p){
        if(qtdAtual < pluviometros.length && (pesoTotal + p.getPeso()) <= 5000){
            this.pluviometros[qtdAtual] = p;
            qtdAtual++;
            pesoTotal += p.getPeso();
        }
    }
}
