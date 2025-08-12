import java.math.BigDecimal;
import java.util.Scanner;

// Classe principal que contém o método main
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
  
        System.out.print("Insira o id do pedido: ");
        int id = scanner.nextInt();
        scanner.nextLine(); 
        
        System.out.print("Insira o nome do cliente: ");
        String cliente = scanner.nextLine();
        
        System.out.print("Insira o valor do pedido: ");
        BigDecimal valorTotal = scanner.nextBigDecimal();

        Pedidos pedido = new Pedidos(id, cliente, valorTotal);

        System.out.println(pedido);

        scanner.close();
    }
}