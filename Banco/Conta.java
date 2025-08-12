
import java.math.BigDecimal;

public abstract class Conta implements IConta{
    private int agencia;
    private int conta;
    private BigDecimal saldo;
    private Cliente cliente;

    public Conta(int agencia, int conta, BigDecimal saldo, Cliente cliente){
        this.agencia = agencia;
        this.conta = conta;
        this.cliente = cliente;
        this.saldo = saldo;
    }

    @Override
    public void depositar(BigDecimal valor){
        setSaldo(getSaldo().add(valor));
    }

    @Override
    public void sacar(BigDecimal valor){
        setSaldo(getSaldo().subtract(valor));
    }

    @Override
    public void transferir(BigDecimal valor, Conta contaDestino){
        sacar(valor);
        contaDestino.depositar(valor);
    }

    @Override
    public void imprimirExtrato(){
        System.out.println("Agencia: "+getAgencia()+" Conta: "+getConta()+" Saldo: "+getSaldo()+" Nome Cliente: "+cliente.getNome()+" CPF: "+cliente.getCpf()+" Telefone: "+cliente.getTelefone());
    }

    public int getAgencia() {
        return agencia;
    }

    public void setAgencia(int agencia) {
        this.agencia = agencia;
    }

    public int getConta() {
        return conta;
    }

    public void setConta(int conta) {
        this.conta = conta;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }


}