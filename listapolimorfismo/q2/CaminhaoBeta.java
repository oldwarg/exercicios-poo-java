package listasp2.listapolimorfismo.q2;

public class CaminhaoBeta extends Caminhao {

    int cont = 0;
    int pesoTotal = 0;

    public CaminhaoBeta(int n) {
        super(n);
    }

    @Override
    public void inserePluviometro(Pluviometro p) {
        boolean flag = false;

        for (int i = 0; i < cont; i++) {
            if (pluviometros[i].getTipo().equals(p.getTipo()) || cont >= pluviometros.length) {
                flag = true;
                break;
            }
        }

        if (!flag && cont < pluviometros.length) {
            pluviometros[cont] = p;
            cont++;
            pesoTotal += p.getPeso();
        } else {
            System.out.println("Nao foi possivel inserir pluviometro");
        }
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