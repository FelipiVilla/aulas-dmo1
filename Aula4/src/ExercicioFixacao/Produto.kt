package ExercicioFixacao

abstract class Produto constructor(Nome: String, Descricao: String, Preco: Double,ehDigital:Boolean) {

    private var Nome : String = ""
    private var Descricao : String = ""
    private var preco : Double = -1.0
    private var ehDigital: Boolean = false;

    init {
        setNome(Nome)
        setDescricao(Descricao)
        setPreco(Preco)
        setEhDigital(ehDigital)
    }

    private fun setNome(Nome: String){

        this.Nome = Nome;

    }

    private fun setDescricao(Descricao: String){

        this.Descricao = Descricao;

    }

    private fun setPreco(Preco: Double){

        this.preco = Preco;

    }

    private fun setEhDigital(ehDigital: Boolean){
        this.ehDigital = ehDigital
    }


    fun getPreco():Double{
        return preco;
    }
    fun getNome():String{
        return Nome
    }
    fun getDescricao():String{
        return Descricao
    }
    fun isDigital():Boolean{
        return ehDigital
    }


}