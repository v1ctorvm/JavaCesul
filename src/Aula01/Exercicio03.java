package Aula01;

import java.util.Scanner;

public class Exercicio03 {
    static void main() {

        // Ler 3 numeros e mostrar media;

        Scanner sc = new Scanner(System.in);

        int numeros;
        int soma = 0;
        for (int i = 0; i < 3; i++){
            System.out.print("Digite o "+ (i+1) + "º numero: ");
            numeros = sc.nextInt();
            soma += numeros;
        }

        double media = (double) soma / 3;
        System.out.println("Media = " + media);

    }
}
