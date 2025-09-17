package Controller;

import Exceptions.PedidoException;
import Exceptions.StatusPedidoException;
import Model.Cliente;
import Model.Enum.StatusPedido;
import Model.Produto;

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

    public boolean validarPagamento() throws StatusPedidoException{
        if(status.equals(StatusPedido.AGUARDANDO_PAGAMENTO)){
            return true;
        }
        throw new StatusPedidoException("Pagamento só pode ser realizado para pedidos com status " + StatusPedido.AGUARDANDO_PAGAMENTO);
    }

    public boolean validarEntrega() throws StatusPedidoException{
        if(status.equals(StatusPedido.PAGO)){
            return true;
        }
        throw new StatusPedidoException("Permitida entrega somente para pedido com status " + StatusPedido.PAGO);
    }

    public boolean validarFinalizacao() throws PedidoException {
        if(listaItem.size() > 0 && getTotal() > 0){
            return true;
        }else{
            throw new PedidoException("Para finalizar, pedido deve ter pelo menos 1 item adicionado.");
        }
    }

    public void finalizar(){
        try{
            if(validarFinalizacao()){
                status = StatusPedido.AGUARDANDO_PAGAMENTO;
                imprimirPedido();
            }else{
                System.out.println("Para finalizar pedido deve ter pelo menos 1 item adicionado.");
            }
        } catch (PedidoException e){
            System.out.println(e.getMessage());
        }
    }

    public void pagar(){
        try{
            if(validarPagamento()){
                status = StatusPedido.PAGO;
                System.out.println("Obrigado pelo pagamento! Seu pedido foi encaminhado para seu endereço.");
                entregar();
            }
        } catch (StatusPedidoException e){
            System.out.println(e.getMessage());
        }
    }

    public void entregar(){
        try {
            if(validarEntrega()){
                System.out.println("Controller.Pedido entregue.");
                status = StatusPedido.CONCLUIDO;
                imprimirPedido();
            }
        } catch (StatusPedidoException e) {
            System.out.println(e.getMessage());;
        }
    }

    public void imprimirPedido(){
        System.out.println("Controller.Pedido criado em " + data);
        System.out.println("Model.Cliente: " + cliente.getNome() + " - CPF: " + cliente.getCpf());
        System.out.println("Status: "+ status);
        System.out.println("=========Lista de Itens=========");
        listarItens();
        System.out.println("--------------------------------");
        System.out.println("Total: "+ getTotal());
    }

    @Override
    public String toString() {
        return "Controller.Pedido{" +
                "cliente=" + cliente +
                ", status=" + status +
                ", data=" + data +
                ", hora=" + hora +
                ", listaItem=" + listaItem +
                '}';
    }
}
