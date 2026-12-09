package listasp2.listapolimorfismo.q2;

public class CaminhaoAlfa extends Caminhao {

    int cont = 0;
    int pesoTotal = 0;

    public CaminhaoAlfa(int n){
        super(n);
    }

    @Override
    public void inserePluviometro(Pluviometro p){
        if(p.getPeso() + pesoTotal < 5000 && cont < pluviometros.length){
            pluviometros[cont] = p;
            cont++;
            pesoTotal += p.getPeso();
            return;
        }

        System.out.println("Nao foi possivel inserir pluviometro, talvez pesado demais pra capacidade atual do caminhao?");
    }

    @Override
    public int getPluviometrosAtuais(){
        return cont;
    }

    @Override
    public int getPesoTotal(){
        return pesoTotal;
    }
}
