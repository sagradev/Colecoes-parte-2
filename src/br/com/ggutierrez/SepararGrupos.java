package br.com.ggutierrez;
import java.util.ArrayList;
import java.util.Scanner
        ;
public class SepararGrupos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> homens = new ArrayList<>();
        ArrayList<String> mulheres = new ArrayList<>();

        while (true) {
            System.out.println("Digite um nome (ou 'sair' para finalizar) ");
            String nome = sc.nextLine();

            if (nome.equals("sair")) {
                break;
            }
            System.out.println("Digite o gênero (M/F) ");
            String genero = sc.nextLine();

            if (genero.equals("M")) {
                homens.add(nome);
            } else if (genero.equals("F")) {
                mulheres.add(nome);
            } else {
                System.out.println("Gênero inválido. use apenas M ou F.");
            }
        }

        System.out.println("***** Homens *****");
        for (String h : homens) {
            System.out.println(h);
        }
        System.out.println("***** Mulheres *****");
        for (String m : mulheres) {
            System.out.println(m);
        }

        sc.close();
    }
}
