package Lista_Polimorfismo.Q2;

public class Pluviometro {
    protected String tipo;

    public Pluviometro(String tipo) {
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public int getPeso() {
        return 0;
    }

    public int getCapacidade() {
        return 0;
    }
}