
import java.math.BigDecimal;

public interface IConta {
    public void depositar(BigDecimal valor);
    public void sacar(BigDecimal valor);
    public void transferir(BigDecimal valor, Conta clienteDestino);
    public void imprimirExtrato();
}
