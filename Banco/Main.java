
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco("SantoAndre");

        banco.ListarContas();

        banco.criarConta("Juca", "044780", "61999999999", 0, 123, 1230, BigDecimal.valueOf(1000));
        banco.criarConta("Juco", "044781", "61988888888", 0, 123, 1231, BigDecimal.valueOf(1000));

        banco.depositar(123, 1230, BigDecimal.valueOf(20.10));

        banco.transferir(BigDecimal.valueOf(100), 123, 1230, 123, 1231);

        banco.ListarContas();
    }
}
