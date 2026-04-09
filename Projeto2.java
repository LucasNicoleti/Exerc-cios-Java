package Principal;
import java.util.Scanner;

public class Projeto2 {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

      String item;
      Double preco;
      int quantidade;
      Double total;
      
      System.out.print("Qual item você deseja comprar? ");
      item = scanner.nextLine();
      
      System.out.print("Qual o preço do item? ");
       preco = scanner.nextDouble();
      
      System.out.print("Qual a Quantidade que você deseja comprar? ");
      quantidade = scanner.nextInt();
      
      total = preco * quantidade;
      
      System.out.println("Você comprou " + quantidade + " " + item + "/s.");
      System.out.println("O valor a ser pago é de: R$" + total);
      
}

    }
    

