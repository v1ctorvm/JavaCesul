package Aula01;

import java.util.Scanner;

public class Exercicio01 {

    static Scanner sc = new Scanner(System.in);
    static void main() {

        System.out.println("Conversor de Fahrenheit to Celsius");
        celciusParaFahrenheit();

    }

    static void celciusParaFahrenheit(){
        double c,f;

        System.out.print("Digite a temperatura em Celcius: ");
        c = Double.parseDouble(sc.nextLine());

        f = ((c * 9/5) + 32);
        System.out.println(f);
    }

}
