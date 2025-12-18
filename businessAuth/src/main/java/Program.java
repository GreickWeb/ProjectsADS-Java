public class Program {

    public static void main(String[] args) {

        SistemaVendas sistema = new SistemaVendas();

        sistema.cadastrarProduto(1, "Teclado Gamer", 150.0);
        sistema.cadastrarProduto(2, "Mouse RGB", 80.0);
        sistema.cadastrarProduto(3, "Monitor 24'", 900.0);

        sistema.cadastrarUsuario("admin", "12345");
        sistema.autenticarUsuario("admin", "12345");

        Produto p1 = sistema.buscarProdutoPorCodigo(1);
        Produto p2 = sistema.buscarProdutoPorCodigo(2);

        if (p1 != null) sistema.realizarVenda(p1, 3);
        if (p2 != null) sistema.realizarVenda(p2, 5);

        sistema.exibirRelatorioVendas();

    }
}
