package Principal;
import java.util.Scanner;

public class Projeto3 {

    public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      
        Double principalP;
        Double taxaR;
        int tempoCompostoN;
        int tempoT;
        Double porcentagem;
        Double valorFinalA;
        
                System.out.print("Digite o saldo principal inicial: ");
                principalP = scanner.nextDouble();
            
                System.out.print("Digite a taxa de juros a ser aplicada (em %): ");
                taxaR = scanner.nextDouble();
                
                System.out.print("Digite o número de vezes em que o juros foi aplicado por período: ");
                tempoCompostoN = scanner.nextInt();

                System.out.print("Digite o número de anos: ");
                tempoT = scanner.nextInt();
                
                 porcentagem = taxaR/100;
                
                valorFinalA = principalP * (1+porcentagem/tempoCompostoN);
    
                System.out.println("A valor final após " + tempoT + " anos é de R$" + valorFinalA );
    
    
    
    
    }
    

    
}
