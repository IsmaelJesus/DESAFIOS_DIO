
import java.math.BigDecimal;

public class ContaCorrente extends Conta{

    public ContaCorrente(int agencia, int conta, BigDecimal saldo, Cliente cliente){
        super(agencia, conta, saldo, cliente);
    }
}
