
public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto(1, "Notebook", 3500.00);
        Produto p2 = new Produto(2, "Mouse", 150.00);

        Pedido pedido = new Pedido();
        pedido.adicionarProduto(p1);
        pedido.adicionarProduto(p2);

        System.out.println("Produtos no pedido:");
        pedido.listarProdutos();
    }
}
