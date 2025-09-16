//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Cliente c1 = new Cliente("Cliente 1","111");
        Cliente c2 = new Cliente("Cliente 2","222");
        Cliente c3 = new Cliente("Cliente 3","333");

        ClienteController clientes = new ClienteController();
        clientes.cadastrar(c1);
        clientes.cadastrar(c2);
        clientes.cadastrar(c3);

        System.out.println("=====Início da lista Clientes=====");
        clientes.listar();
        System.out.println("=====Fim da lista de Clientes=====");

        clientes.atualizar("222","Novo cliente 2");

        System.out.println("=====Início da lista Clientes=====");
        clientes.listar();
        System.out.println("=====Fim da lista de Clientes=====");

    }
}