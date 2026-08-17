fun calcula1(num1: Int, num2: Int): Int{
    return (num1 + num2) * 2;
}

fun calcula2(num1: Int, num2: Int) = (num1 + num2) * 2;

fun mensagem(){

    println("Aula sobre funcoes em kotlin");

}

fun getIntLn(): Int{
    println("Digite um numero");
    return readln().toInt();
}

fun getDoubleLn(): Double{
    println("Digite um numero");
    return readln().toDouble();
}

fun media(vararg notas: Double): Double{
    var contador: Double = 0.0;
    var somatoria: Double = 0.0

    for (nota in notas){
        contador++;
        somatoria += nota
    }

    return somatoria / contador;

}

fun mediaArray(notas: DoubleArray): Double{
    var contador: Double = 0.0;
    var somatoria: Double = 0.0

    for (nota in notas){
        contador++;
        somatoria += nota
    }

    return somatoria / contador;

}

fun main() {
    mensagem();
    val num1: Int = getIntLn();
    val num2: Int = getIntLn();

    println("Resultado: " + calcula2(num1,num2));

    println("------------")
    println("Digite o tamanho para o array")
    val notasSize: Int = getIntLn();
    var notas: DoubleArray = DoubleArray(notasSize);
    println("Inicializando array de notas, voce precisara digitar " + notasSize + " notas");
    for (i in 0..<notasSize){
        notas[i] = getDoubleLn();
    }


    println("Media : " + mediaArray(notas));
}
