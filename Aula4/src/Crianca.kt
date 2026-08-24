class Crianca: Pessoa(), SerVivo {
    var dentesDeLeite: String = "";
    var reuPrimario: Boolean = true;
    override
    var temCoracao = "true"

    override
    var habitat = "Civilizacao"

    override
    var categoria = "Homo-Sapiens"

    override fun andar() {
// super.andar()
        println("Engatinhar");
    }

    override  fun som(){
        println("Birra,Chora,Sorri,Brincaa...")
    }

    override fun respirar() {
        TODO("Not yet implemented")
    }

    override fun mover() {
        TODO("Not yet implemented")
    }
}