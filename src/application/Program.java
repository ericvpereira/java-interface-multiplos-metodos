package application;

import model.entities.Impressora;
import model.entities.Multifuncional;

import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Impressora multifuncional = new Multifuncional();

        System.out.print("Digite algo para ser impresso: ");
        String fraseImpressa = sc.nextLine();

        System.out.println(multifuncional.imprimir() + "\n" + fraseImpressa);

        System.out.print("Digite algo para ser digitalizado: ");
        String fraseDigitalizada = sc.nextLine();

        System.out.println(multifuncional.digitalizar() + "\n" + fraseDigitalizada);

        sc.close();
    }

}
