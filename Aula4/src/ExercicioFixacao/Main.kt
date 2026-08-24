package ExercicioFixacao

fun main(){
    val cliente1 = Cliente("gabi","499")
    val digital1 = ProdutoDigital("jogo1","astlibra",40.0)
    val fisico1 = ProdutoFisico("tabuleiro","games",45.0,50.0)
    val fisico2 = ProdutoFisico("camisa","preta",70.0,15.0)

    val pedido = Pedidos(cliente1)
    pedido.setDesconto(10)
    pedido.adicionarProduto(digital1)
    pedido.adicionarProduto(fisico1)
    pedido.adicionarProduto(fisico2)
    pedido.finalizar()
}