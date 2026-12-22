public class CalculadoraTicketMedio {

  public static void main(String[] args) {
    int valorPrimeiraVenda = 20;
    int valorSegundaVenda = 30;
    int valorTerceiraVenda = 100;
    
    int valorTicketMedio = (valorPrimeiraVenda + valorSegundaVenda + valorTerceiraVenda) / 3;
    
    System.out.println("Valor ticket médio: " + valorTicketMedio);
  }
}
