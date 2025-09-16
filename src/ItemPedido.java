public class ItemPedido {

    private Produto produto;
    private double valorProduto;
    private int quantidade;

    public ItemPedido(Produto produto, double valorProduto, int quantidade) {
        this.produto = produto;
        this.valorProduto = valorProduto;
        this.quantidade = quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public void setValorProduto(double valorProduto) {
        this.valorProduto = valorProduto;
    }

    public Produto getProduto() {
        return produto;
    }

    @Override
    public String toString() {
        return "ItemPedido{" +
                "produto=" + produto +
                ", valorProduto=" + valorProduto +
                ", quantidade=" + quantidade +
                ", valor Total=" + ( valorProduto * quantidade) +
                '}';
    }
}
