package listasp2.listapolimorfismo.b5b6;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        String cpf = sc.next();
        int n = sc.nextInt();

        DespesaMes[] despesas = new DespesaMes[n];

        for (int i = 0; i < n; i++) {
            String tipo = sc.next();

            if(tipo.equals("M")){
                int m = sc.nextInt();
                float v = sc.nextFloat();

                despesas[i] = new DespesaMes(m, v);
            }

            if(tipo.equals("D")){
                int d = sc.nextInt();
                int m = sc.nextInt();
                float v = sc.nextFloat();

                despesas[i] = new DespesaDia(m, v, d);
            }
        }

        DespesaIndividuo individuo = new DespesaIndividuo(cpf, despesas);

        int mes = sc.nextInt();

        DespesaMes total = individuo.totalizaMes(mes);

        System.out.println("CPF: " + cpf);
        System.out.println("Mes: " + mes);
        System.out.printf("Total: %.2f\n", total.getValor());
    }
}