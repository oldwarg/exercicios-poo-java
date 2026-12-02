package Lista_Classes.Q4;

public class Main {
    public static void main(String[] args) {
        Gabarito gab = new Gabarito();
        Prova p1 = new Prova(gab);
        Prova p2 = new Prova(gab);

        char[] resp1 = {'A', 'B', 'C', 'D', 'E', 'A', 'B', 'C', 'D', 'E', 'A', 'B', 'C', 'D', 'E'};
        char[] resp2 = {'A', 'B', 'C', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'A', 'B', 'C', 'D', 'E'};

        for (char r : resp1) p1.respostaAluno(r);
        for (char r : resp2) p2.respostaAluno(r);

        System.out.println("P1 - Acertos: " + p1.acertos() + " | Nota: " + p1.nota());
        System.out.println("P2 - Acertos: " + p2.acertos() + " | Nota: " + p2.nota());
        System.out.println("Maior nota: " + p1.maior(p2));
    }
}
