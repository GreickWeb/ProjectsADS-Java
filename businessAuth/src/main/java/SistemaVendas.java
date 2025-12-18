public class SistemaVendas {

    private final int MAX_produtos = 20;
    private final int MAX_vendas = 15;
    private final int MAX_users = 10;

    private Produto[] produtos;
    private Venda[] vendas;
    private User[] usuarios;

    private int totalProdutos = 0;
    private int totalUsuarios = 0;
    private int totalVendas = 0;
    private boolean Autenticado = false;
    public SistemaVendas() {
        produtos = new Produto[MAX_produtos];
        vendas = new Venda[MAX_vendas];
        usuarios = new User[MAX_users];
    }

    public void cadastrarProduto(int code, String nome, double preco) {
        if (totalProdutos >= MAX_produtos) {
            System.out.println("Erro: capacidade máxima de produtos atingida!");
            return;
        }

        Produto novo = new Produto(code, nome, preco);
        produtos[totalProdutos] = novo;
        totalProdutos++;

        System.out.println("Produto cadastrado com sucesso!");
    }

    public void realizarVenda(Produto produto, int quantidade) {
        //caso a autenticação seja false, não pode realizar compra
        if (Autenticado == false) {
            System.out.println("Precisa ser autenticado para fazer compras.");
            return;
        }
        if (totalVendas >= MAX_vendas) {
            System.out.println("Erro: capacidade máxima de vendas atingida!");
            return;
        }

        Venda newVenda = new Venda(produto, quantidade);
        vendas[totalVendas] = newVenda;
        totalVendas++;

        System.out.println("Venda registrada com sucesso!");
    }

    public void exibirRelatorioVendas() {
        if (totalVendas == 0) {
            System.out.println("Nenhuma venda registrada ainda.");
            return;
        }

        System.out.println("\n===== RELATÓRIO DE VENDAS =====\n");

        double valorTotalGeral = 0;

        for (int index = 0; index < totalVendas; index++) {
            Venda venda = vendas[index];
            Produto produto = venda.getProduto();
            int quantidade = venda.getQuantidade();
            double valorTotalVenda = venda.getValorTotal();

            valorTotalGeral += valorTotalVenda;

            System.out.println("Produto: " + produto.getName());
            System.out.println("Quantidade: " + quantidade);
            System.out.println("Valor total da venda: R$ " + valorTotalVenda);
            System.out.println("-------------------------------");
        }

        System.out.println("TOTAL GERAL DE VENDAS: R$ " + valorTotalGeral);
    }

    public void cadastrarUsuario(String username, String password) {
        if (totalUsuarios >= MAX_users) {
            System.out.println("Capacidade máxima atingida!");
            return;
        }

        User novo = new User(username, password);
        usuarios[totalUsuarios] = novo;
        totalUsuarios++;

        System.out.println("Usuário cadastrado com sucesso!");
    }

    public boolean autenticarUsuario(String username, String password) {
        for (int i = 0; i < totalUsuarios; i++) {
            User atual = usuarios[i];

            if (atual.getUsername().equals(username)) {
                if (atual.getPassword().equals(password)) {
                    System.out.println("Autenticação realizada com sucesso!");
                    Autenticado = true;
                    return true;
                }
                System.out.println("Senha incorreta!");
                Autenticado = false;
                return false;
            }
        }

        System.out.println("Usuário não encontrado!");
        return false;
    }

    public Produto buscarProdutoPorCodigo(int codigo) {

        for (int i = 0; i < totalProdutos; i++) {
            Produto produto = produtos[i];

            if (produto.getCode() == codigo) {
                return produto;
            }
        }

        System.out.println("Produto inexistente!");
        return null;
    }
}
