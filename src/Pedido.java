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

    public double getTotal(){
        return listaItem.stream()
                .mapToDouble(ItemPedido::getTotal)
                .sum();
    }

    public void adicionarItem(Produto produto, Integer quantidade){
        try {
            if(this.validarAlteracaoPedido()) {
                listaItem.add(new ItemPedido(produto, produto.getValor(), quantidade));
            }
        } catch (StatusPedidoException e){
            System.out.println(e.getMessage());
        }
    }

    public void listarItens(){
        listaItem.forEach(
                item -> item.imprimirItem()
        );
    }

    public void removerItem(String nomeProduto){
        try {
            if (this.validarAlteracaoPedido()) {
                listaItem.removeIf(item -> item.getProduto().getNome().equalsIgnoreCase(nomeProduto));
            }
        } catch (StatusPedidoException e){
            System.out.println(e.getMessage());
        }
    }

    public void atualizarQuantidadeItem(String nomeProduto, int novaQuantidade){
        try {
            if(this.validarAlteracaoPedido()){
                listaItem.stream()
                        .filter(item -> item.getProduto().getNome().equals(nomeProduto))
                        .findFirst()
                        .ifPresent(item -> item.setQuantidade(novaQuantidade));
            }
        } catch (StatusPedidoException e){
            System.out.println(e.getMessage());
        }
    }

    public boolean validarAlteracaoPedido() throws StatusPedidoException{
        if(!this.status.equals(StatusPedido.ABERTO)){
            throw new StatusPedidoException("Alteração no pedido só pode ser feita com status Aberto.");
        }
        return true;
    }

    public void finalizarPedido(){
        if(listaItem.size() > 0 && getTotal() > 0){
            this.status = StatusPedido.AGUARDANDO_PAGAMENTO;
            imprimirPedido();
        }else{
            System.out.println("Para finalizar pedido deve ter pelo menos 1 item adicionado.");
        }
    }

    public void imprimirPedido(){
        System.out.println("Pedido "+ status + " do clente "+ cliente.getNome() + " com CPF: "+ cliente.getCpf());
        System.out.println("=========Lista de Itens=========");
        listarItens();
        System.out.println("--------------------------------");
        System.out.println("Total: "+ getTotal());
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
