import java.util.Scanner;

public class Desafio1 {

  public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);
    int soma = 0;
  
    for(int i = 1; i <= 10; i++) {
      System.out.printf("Digite o %d número: ", i);
      int numero = entrada.nextInt();
      
      if (numero % 2 == 0) {
      	soma += numero;
      } else {
        System.out.print("Informe um outro número: ");
        numero = entrada.nextInt();
      }
      
    }
    
    System.out.printf("Soma: %d%n", soma);
  }
}
