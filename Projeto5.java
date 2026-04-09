package Principal;

import java.util.Scanner;

public class Projeto5 {

    public static void main(String[] args) {
           
    Scanner scanner = new Scanner(System.in);
    
    double temperatura;
    double novaTemperatura;
    String unit;
    
        System.out.println("Digite a temperatura: ");
        temperatura = scanner.nextDouble();
        
        System.out.println("Deseja converter para Celsius ou Fahrenheit (C ou F): ");
        unit = scanner.next().toUpperCase();
        
        novaTemperatura = (unit.equals("C")) ? (temperatura - 32) * 5.0/9.0 : (temperatura * 9.0/5.0) + 32;
        
        System.out.printf("%.1fº%s", novaTemperatura, unit);
        
        scanner.close();
    }
    
}
