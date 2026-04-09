package Principal;

import java.util.Scanner;

public class Projeto4 {

    public static void main(String[] args) {
      
        Scanner scanner = new Scanner(System.in);
        
        double peso;
        double novoPeso;
        int escolha;
        
        
      System.out.println("Programa de Conversor de Peso: ");
      System.out.println("Digite 1 - Libras para Kilos");
      System.out.println("Digite 2 - Kilos para Libras");
      System.out.println("Digite sua opção: ");
      escolha = scanner.nextInt();
      
      System.out.println("Você escolheu: " + escolha);
        
      if(escolha == 1){
          System.out.println("Digite o peso em Libras: ");
          peso = scanner.nextDouble();
          novoPeso = peso * 0.453592;
          System.out.printf("O novo peso em Kilos é: %.2f" , novoPeso);
          
      }else if(escolha == 2){
          System.out.println("Digite o peso em Kilos: ");
          peso = scanner.nextDouble();
          novoPeso = peso * 2.20462;
          System.out.printf("O novo peso em Libras é: %.2f" , novoPeso);     
      }else{
          System.out.println("Essa opção não é válida");
    }
    scanner.close();
            
}

}
