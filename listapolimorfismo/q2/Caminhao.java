package listasp2.listapolimorfismo.q2;

public abstract class Caminhao {

    protected Pluviometro[] pluviometros;

    public Caminhao(int n){
        this.pluviometros = new Pluviometro[n];
    }

    public abstract void inserePluviometro(Pluviometro pluviometro);

    public abstract int getPluviometrosAtuais();

    public abstract int getPesoTotal();
}
