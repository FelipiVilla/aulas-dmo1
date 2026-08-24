package ExercicioFixacao

class ProdutoFisico constructor(Nome: String, Descricao: String, Preco: Double,peso:Double): Produto(Nome,Descricao,Preco,ehDigital = false) {

    private var peso: Double = 0.0

    init {
        setPeso(peso)
    }
    private fun setPeso(peso:Double){
        this.peso = peso
    }

    fun getPeso():Double{
        return peso;
    }

}