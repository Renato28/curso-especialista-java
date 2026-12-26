import java.util.Scanner;

public class Desafio3 {

  public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);
    
    int soma = 0;
    int numero;
    
    do {
        System.out.print("Digite um número inteiro: ");
        numero = entrada.nextInt();
        
        soma += numero;
      
    } while (soma < 100);
    
    System.out.println("Soma total: " + soma);
    
    entrada.close();
  }
}
