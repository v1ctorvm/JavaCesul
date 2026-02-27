package Aula01;

public class main {
    static void main() {

        System.out.println("---- Ola Mundo Metodos ----");
         demonstrarTryCatch();

    }

    public static void demonstrarTryCatch(){
        int inteiro = 100;
        double decimal = 99.99;

        double conversaoImplicita = inteiro;

        String numeroComoTexto = "123";
        try {
            int numeroInt = Integer.parseInt(numeroComoTexto);
            System.out.println("Numero convertido com sucesso");
        } catch (NumberFormatException e){
            System.out.println("Erro na conversão" + e.getMessage());
        }

    }
}
