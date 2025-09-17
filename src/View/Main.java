package View;

import Controller.ClienteController;
import Controller.Pedido;
import Controller.ProdutoController;
import Model.Cliente;
import Model.Produto;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Lista de clientes da base
        Cliente cliente1 = new Cliente("Model.Cliente 1","111");
        Cliente cliente2 = new Cliente("Model.Cliente 2","222");
        Cliente cliente3 = new Cliente("Model.Cliente 3","333");

        //Lista de Produtos da base
        Produto produto1 = new Produto("Model.Produto 1",10.00);
        Produto produto2 = new Produto("Model.Produto 2",20.00);
        Produto produto3 = new Produto("Model.Produto 3",30.00);


        ClienteController clientes = new ClienteController();
        clientes.cadastrar(cliente1);
        clientes.cadastrar(cliente2);
        clientes.cadastrar(cliente3);

        ProdutoController produtos = new ProdutoController();
        produtos.cadastrar(produto1);
        produtos.cadastrar(produto2);
        produtos.cadastrar(produto3);

        //Model.Cliente incia pedido
        Pedido pedido1 = new Pedido(cliente1);
        pedido1.adicionarItem(produto3, 3);
        pedido1.adicionarItem(produto1,5);

        //atualizar quantidade de itens
        pedido1.atualizarQuantidadeItem(produto1.getNome(), 2);

        //remover item
        pedido1.removerItem(produto3.getNome());

        pedido1.adicionarItem(produto2, 3);
        pedido1.imprimirPedido();

        pedido1.finalizar();

        System.out.println("                ========Model.Cliente tenta adicionar mais 1 item========");
        pedido1.adicionarItem(produto1,2);

        System.out.println("                ========Model.Cliente realiza pagamento========");
        pedido1.pagar();


    }
}