package ExercicioFixacao

class Pedidos {

    private var cliente:Cliente? = null
    private var produtos = ArrayList<Produto>()
    private var valorFinal:Double = 0.0
    private var desconto:Int = 0
    private var frete:Double = -1.0
    private var subtotal:Double = 0.0
    private var valorDesconto:Double = 0.0

    constructor(cliente: Cliente){
        this.cliente = cliente
    }

    fun adicionarProduto(produto: Produto){
        produtos.add(produto);
    }
    fun setDesconto(desconto:Int){
        if(desconto <= 100 && desconto >= 0){
            this.desconto = desconto
        }

    }

    fun calcularFrete(){
        frete = 0.0
        for (produto in produtos){
            if(produto is ProdutoFisico){
                frete += produto.getPeso() * 5.0
            }
        }
    }

    fun listarItens(){
        for (produto in produtos){
            if(produto.isDigital() == false){
                println("Produto fisico")
            }else{
                println("Produto digital")
            }
            println("Nome do produto : ${produto.getNome()}")
            println("descricao do produto : ${produto.getDescricao()}")
            println("preco do produto : ${produto.getPreco()}")
            println("-----------------------------------")
        }
    }
    fun subtotal(){
        for (produto in produtos){
            subtotal += produto.getPreco()
        }
    }

    fun calcularDesconto(){
        valorDesconto = (subtotal * desconto) / 100;
    }
    fun calcularValorFinal(){
        valorFinal = subtotal + frete - valorDesconto
    }

    fun finalizar(){


        // info do cliente
        println("-----------------------------------")
        println("Informacoes do cliente:")
        println("Cpf = ${cliente?.getCpf()}")
        println("Nome = ${cliente?.getNome()}")
        println("-----------------------------------")

        //itens adquiridos e valores

        listarItens()

        // subtotal
        subtotal()
        println("-----------------------------------")
        println("valor subtotal de todos os produtos : ${subtotal}")
        println("-----------------------------------")

        // desconto
        calcularDesconto()
        if (valorDesconto != 0.0){
            println("-----------------------------------")
            println("valor do desconto : ${valorDesconto}")
            println("-----------------------------------")
        }


        // frete

        calcularFrete()
        if(frete != -1.0){
            println("-----------------------------------")
            println("valor do frete : ${frete}")
            println("-----------------------------------")
        }


        // valor final
        calcularValorFinal()
        println("-----------------------------------")
        println("valor do final : ${valorFinal}")
        println("-----------------------------------")


    }
}