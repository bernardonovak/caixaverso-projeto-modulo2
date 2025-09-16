import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private Cliente cliente;
    private StatusPedido status = StatusPedido.ABERTO;
    private LocalDate data = LocalDate.now();
    private LocalTime hora = LocalTime.now();
    private List<ItemPedido> listaItem = new ArrayList<>();

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
    }

    public void adicionarItem(Produto produto, Integer quantidade){
        listaItem.add(new ItemPedido(produto, produto.getValor(), quantidade));
    }

    public void listaItens(){
        listaItem.forEach(System.out::println);
    }

    public void removerItem(String nomeProduto){
        listaItem.removeIf(item -> item.getProduto().getNome().equalsIgnoreCase(nomeProduto));
    }

    public void atualizarQuantidadeItem(String nomeProduto, int novaQuantidade){
        listaItem.stream()
                .filter(item -> item.getProduto().getNome().equals(nomeProduto))
                .findFirst()
                .ifPresent(item -> item.setQuantidade(novaQuantidade));
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "cliente=" + cliente +
                ", status=" + status +
                ", data=" + data +
                ", hora=" + hora +
                ", listaItem=" + listaItem +
                '}';
    }
}
