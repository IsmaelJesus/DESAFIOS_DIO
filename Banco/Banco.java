
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Banco {
    List<Conta> contas;

    public Banco(String nome){
        contas = new ArrayList<>();
    }

    public void criarConta(String nome, String cpf, String telefone, int tipoConta, int agencia, int numConta, BigDecimal valor){
        Cliente cliente = new Cliente(nome, cpf, telefone);

        if(tipoConta == 0){
            Conta conta = new ContaPoupanca(agencia, numConta, valor, cliente);
            contas.add(conta);
        }else if(tipoConta == 1){
            Conta conta = new ContaCorrente(agencia, numConta, valor, cliente);
            contas.add(conta);
        }
    }

    public void depositar(int agencia, int numConta, BigDecimal valor){
        Conta conta = buscaConta(agencia, numConta);

        conta.depositar(valor);
    }

    public void sacar(int agencia, int numConta, BigDecimal valor){
        Conta conta = buscaConta(agencia, numConta);

        conta.sacar(valor);
    }

    public void transferir(BigDecimal valor, int agenciaSaque, int numContaSaque, int agenciaDeposito, int numContaDeposito){
        Conta contaSaque = buscaConta(agenciaSaque, numContaSaque);
        Conta contaDeposito = buscaConta(agenciaDeposito, numContaDeposito);

        contaSaque.transferir(valor, contaDeposito);
    }

    public void ListarContas(){
        contas.stream().forEach(n -> n.imprimirExtrato());
    }

    private Conta buscaConta(int agencia, int numConta){
        return contas.stream()
        .filter(n -> n.getAgencia() == agencia && n.getConta() == numConta)
        .findFirst()
        .orElseThrow(() -> new RuntimeException("Conta não encontrada"));
    }
}
