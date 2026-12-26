import java.util.Scanner;

public class Desafio5 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int somaPares = 0;
        int somaImpares = 0;
        int numero;
        String resposta = "S";

        while (resposta.equalsIgnoreCase("S")) {

            System.out.print("Digite um número inteiro: ");
            numero = entrada.nextInt();

            if (numero % 2 == 0) {
                somaPares += numero;
            } else {
                somaImpares += numero;
            }

            System.out.print("Deseja informar outro número? (S/N): ");
            resposta = entrada.next();
        }

        System.out.println("\nSoma dos números pares: " + somaPares);
        System.out.println("Soma dos números ímpares: " + somaImpares);

        entrada.close();
    }
}

