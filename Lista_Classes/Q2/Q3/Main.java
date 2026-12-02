package Lista_Classes.Q2.Q3;

import Lista_Classes.Q2.Data;

public class Main {
    public static void main(String[] args) {
        Voo v = new Voo(101, new Data(10, 5, 2026));

        System.out.println("Voo: " + v.getVoo() + " | Vagas: " + v.vagas());
        System.out.println("Ocupa 1: " + v.ocupa(1) + " | Proximo livre: " + v.proximoLivre());
        System.out.println("Verifica 1: " + v.verifica(1) + " | Vagas: " + v.vagas());

        Voo vClone = v.clone();
        System.out.println("Clone verifica 1: " + vClone.verifica(1));
    }
    
}
