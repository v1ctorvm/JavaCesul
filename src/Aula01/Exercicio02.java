package Aula01;

import java.util.Scanner;

public class Exercicio02 {
    static void main() {

        Scanner sc  =new Scanner(System.in);
        System.out.println("Digite um numero: ");
        int numero = sc.nextInt();

        if (numero % 2 == 0){
            System.out.println("Par");
        } else if (numero < 0){
            System.out.println("Menor que 0 nao permitido");
        }}

}
