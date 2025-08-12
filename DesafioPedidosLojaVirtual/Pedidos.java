
import java.math.BigDecimal;

class Pedidos {
    private int id;
    private String cliente;
    private BigDecimal valorTotal;

    public Pedidos(int id, String cliente, BigDecimal valorTotal){
      this.id = id;
      this.cliente = cliente;
      this.valorTotal = valorTotal;
    }

    // TODO: Implemente o método para exibir as informações do pedido formatadas corretamente:
    @Override
    public String toString(){
      return "Pedido #"+this.id+" - Cliente: "+this.cliente+" Total: R$"+this.valorTotal;
    }
}