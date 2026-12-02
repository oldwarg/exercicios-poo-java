public class Main {
    public static void main(String[] args) {
        VooH voo = new VooH(123, new Data(10, 5, 2026), 50, 10);

        System.out.println("Max: " + voo.maxVagas() + " | Fumantes: " + voo.cadeirasFumantes());
        System.out.println("Tipo 40: " + voo.tipo(40) + " | Tipo 41: " + voo.tipo(41));

        voo.ocupa(1);
        voo.ocupa(45);

        System.out.println("Livre: " + voo.proximoLivre() + " | Restantes: " + voo.vagas());
    }
}
