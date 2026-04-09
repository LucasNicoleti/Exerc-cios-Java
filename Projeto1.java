package Principal;       
import java.util.Scanner;

public class Projeto1 {

    public static void main(String[] args) {
            
        Scanner scanner = new Scanner(System.in);
        
        String nome;
        String lugar;
        String animal;
        String verbo;
        
        System.out.print("Escolha o Nome do personagem: ");
            nome = scanner.nextLine(); 
        System.out.print("Escolha o nome do Lugar: ");
            lugar = scanner.nextLine();
        System.out.print("Escolha o nome do Animal: ");
            animal = scanner.nextLine();
        System.out.print("Escolha um Verbo: ");
             verbo  = scanner.nextLine();
       
         System.out.println("Era uma vez um(a) menino(a) chamado(a) " + nome + ".") ;
         System.out.println(nome + " resolveu viajar para " + lugar + ".") ;
         System.out.println("Chegando lá, encontrou um " + animal + ".") ;
         System.out.println("Ao ver " + nome + " chegando, o(a) " + animal + " começou a " + verbo + ".") ;
         System.out.println("Todos que estavam por perto ficaram chocados com a cena, mas no fim foi a aventura mais engraçada da vida de " + nome + ".") ;
        
    }
}
