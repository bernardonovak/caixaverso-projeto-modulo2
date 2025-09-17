package Controller;

import Model.Produto;

import java.util.ArrayList;
import java.util.List;

public class ProdutoController {

    private List<Produto> listaProdutos = new ArrayList<>();

    public void cadastrar(Produto produto){
        listaProdutos.add(produto);
    }

    public void listar(){
        listaProdutos.forEach(System.out::println);
    }

    public void atualizar(String nome, double novoValor){
        listaProdutos.stream()
                .filter(produto -> produto.getNome().equals(nome))
                .findFirst()
                .ifPresent(produto -> produto.setValor(novoValor));
    }

}
