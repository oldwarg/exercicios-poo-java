package listasp2.listapolimorfismo.b5b6;

import java.util.Scanner;
import java.util.Locale;

public class MainB6 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        int n = sc.nextInt();
        CorrentistaDespesa[] correntistas = new CorrentistaDespesa[n];
        OperacoesBanco banco = new OperacoesBanco();

        for (int i = 0; i < correntistas.length; i++) {
            String cpf = sc.next();
            float saldo = sc.nextFloat();
            int qtdDespesasPrevistas = sc.nextInt();
            DespesaMes[] despesaMes = new DespesaMes[qtdDespesasPrevistas];

            for (int j = 0; j < despesaMes.length; j++) {
                String op = sc.next();
                if(op.equals("M")){
                    int mes = sc.nextInt();
                    float valor = sc.nextFloat();
                    DespesaMes d = new DespesaMes(mes, valor);
                    despesaMes[j] = d;
                }else if(op.equals("D")){
                    int dia = sc.nextInt();
                    int mes = sc.nextInt();
                    float valor = sc.nextFloat();
                    DespesaDia d = new DespesaDia(mes, valor, dia);
                    despesaMes[j] = d;
                }
            }

            DespesaIndividuo despesaIndividuo = new DespesaIndividuo(cpf, despesaMes);
            CorrentistaDespesa correntista = new CorrentistaDespesa(cpf, saldo, despesaIndividuo);
            correntistas[i] = correntista;
        }
        CorrentistaDespesa[] selecionados = banco.mesMarco(correntistas);

        for (int i = 0; i < selecionados.length; i++) {
            System.out.println("CPF: " + selecionados[i].getCPFCliente());
            System.out.printf(Locale.US, "Saldo: %.2f%n", selecionados[i].getSaldo());
            System.out.println();
        }
    }
}
