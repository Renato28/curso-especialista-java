
import java.util.Scanner;

public class Desafio4 {

  public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);
    
    System.out.print("Digite um número inteiro: ");
    int numero = entrada.nextInt();
    
    int invertido = 0;
    
    while (numero != 0) {
      int digito = numero % 10;
      
      invertido = invertido * 10 + digito;
      
      numero = numero / 10;
    }
    
    System.out.println("Número invertido: " + invertido);
    
    entrada.close();
  }
}
