import java.util.Scanner; 

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); 
        String ip = scanner.nextLine();
        
        // TODO: Verifique se o IP é válido e imprima o resultado
        if(!validarIP(ip)){
            System.out.println("ip invalido");
        }else{
            System.out.println("ip valido");
        }
        // TODO: Chame o método validarIP passando o IP como parâmetro e imprimir "ip valido" ou "ip invalido"
        // DICA: Use um if-else para verificar o retorno do método validarIP

        scanner.close(); 
    }

    // Método para validar um endereço IP
    public static boolean validarIP(String ip) {
        // TODO: Divida a string IP pelo caractere "." e armazenar as partes em um array
       // DICA: Use o método split(".")
        String[] bloco = ip.split("\\.");

        // TODO: Verificque se o array contém exatamente 4 partes
        // DICA: Se não tiver 4 partes, o IP é inválido (retorne false)
        
        if(bloco.length < 4){
            return false;
        }else{
            for (String strIp : bloco) {
                if(!ehNumeroValido(strIp)){
                    return false;
                }
            }
        }

        // TODO: Percorra cada parte do array e verificar se é um número válido
       // DICA: Use um loop for para percorrer todas as partes do IP
     // DICA: Para verificar se a parte é válida, chame o método ehNumeroValido(parte)
       
        return true;
    }

    // Método auxiliar para verificar se uma string representa um número válido entre 0 e 255
    private static boolean ehNumeroValido(String str) {
        try {
            int num = Integer.parseInt(str); 
            return num >= 0 && num <= 255; 
        } catch (NumberFormatException e) {
            return false; 
        }
    }
}