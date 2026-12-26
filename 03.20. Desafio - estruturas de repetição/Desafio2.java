import java.util.Scanner;

public class Desafio2 {

  public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);
    
    System.out.print("Digite um numero inteiro positivo: ");
    int numero = entrada.nextInt();
    
    boolean primo = true;
    
    if (numero <= 1) {
      primo = false;
    } else {
       for (int i = 2; i < numero; i++) {
         if (numero % 1 == 0) {
           primo = false;
           break;
         }
       }
    }
    
    if (primo) {
      System.out.println(numero + " é um numero primo.");
    } else {
      System.out.println(numero + " não é um número primo.");
    }
    
    entrada.close();
    
  }
}
