public class App {
    public static void main(String[] args){
        
        EstoqueProdutos estoqueProdutos = new EstoqueProdutos();

        estoqueProdutos.adicionarProduto(1l, "Produto 1", 5.0, 10);
        estoqueProdutos.adicionarProduto(2l, "Produto 2", 10.0, 5);
        estoqueProdutos.adicionarProduto(3l, "Produto 3", 15.0, 2);

        estoqueProdutos.exibirProdutos();

        System.out.println("Valor total do estoque - R$" + estoqueProdutos.calcularValorTotalEstoque());
        System.out.println("O produto mais caro é: " + estoqueProdutos.obterProdutoMaisCaro());
    }
}
