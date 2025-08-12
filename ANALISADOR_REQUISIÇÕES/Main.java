
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String linha = scanner.nextLine();

        String[] metodo = linha.split(" ");

        System.out.println(metodo[0]);
        
        scanner.close();
    }
}