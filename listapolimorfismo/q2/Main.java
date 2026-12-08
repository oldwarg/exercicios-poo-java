package listasp2.listapolimorfismo.q2;

import java.util.Scanner;

public class Main {
    static void main() {

        Scanner sc = new Scanner(System.in);

        String tipoCaminhaoA = sc.next();
        int nA = sc.nextInt();
        String tipoCaminhaoB = sc.next();
        int nB = sc.nextInt();

        Caminhao A = null;

        if(tipoCaminhaoA.equals("Alfa")){
            A = new CaminhaoAlfa(nA);
        }else if(tipoCaminhaoA.equals("Beta")){
            A = new CaminhaoBeta(nA);
        }

        Caminhao B = null;

        if(tipoCaminhaoB.equals("Alfa")){
            B = new CaminhaoAlfa(nB);
        }else if(tipoCaminhaoB.equals("Beta")){
            B = new CaminhaoBeta(nB);
        }

        while(sc.hasNext()){
            String op = sc.next();

            if(op.equals("A")){
                String tipo = sc.next();
                Pluviometro p = new Pluviometro(tipo);
                A.inserePluviometro(p);
            }else if(op.equals("B")){
                String tipo = sc.next();
                Pluviometro p = new Pluviometro(tipo);
                B.inserePluviometro(p);
            }else if(op.equals("C")){
                int qA = A.getPluviometrosAtuais();
                int qB = B.getPluviometrosAtuais();
                System.out.println("A: " + qA);
                System.out.println("B: " + qB);
            }else if(op.equals("T")){
                int pA = A.getPesoTotal();
                int pB = B.getPesoTotal();
                System.out.println("Peso A: " + pA);
                System.out.println("Peso B: " + pB);
            }
        }
    }
}
