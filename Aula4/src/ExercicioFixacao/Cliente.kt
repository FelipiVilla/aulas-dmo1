package ExercicioFixacao

class Cliente {

    private var Nome:String = ""
    private var cpf:String = ""

    constructor(Nome: String, cpf: String) {
        setCpf(cpf)
        setNome(Nome)
    }
    private fun setNome(Nome:String){
        this.Nome = Nome
    }

    private fun setCpf(cpf: String){
        this.cpf = cpf
    }
    fun getNome():String{
        return Nome
    }
    fun getCpf():String{
        return cpf
    }
}