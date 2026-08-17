fun main(){

    println("Digite uma frase");
    val frase = readln().toString();

    var listaPalavras = listOf<String>();
    listaPalavras = frase.split(" ");
    println("Numero de palavras:");
    println(listaPalavras.size);
}