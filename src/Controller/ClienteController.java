package Controller;

import Model.Cliente;

import java.util.ArrayList;
import java.util.List;

public class ClienteController {

    private List<Cliente> listaClientes = new ArrayList<>();

    public void cadastrar(Cliente cliente){
        listaClientes.add(cliente);
    }

    public void listar(){
        listaClientes.forEach(System.out::println);
    }

    public void atualizar(String cpf, String novoNome){
        listaClientes.stream()
                .filter(cliente -> cliente.getCpf().equals(cpf))
                .findFirst()
                .ifPresent(cliente -> cliente.setNome(novoNome));
    }

}
