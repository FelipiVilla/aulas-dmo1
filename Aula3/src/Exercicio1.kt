fun pares(lista: List<Int>): List<Int>{
    val listaPares = mutableListOf<Int>();
    for (i in lista){
        if(i % 2 == 0){
            listaPares.add(i);
        }
    }
    return listaPares;
}


fun main(){
    println("Digite 5 numeros");
    val num1: Int = readln().toInt();
    val num2: Int = readln().toInt();
    val num3: Int = readln().toInt();
    val num4: Int = readln().toInt();
    val num5: Int = readln().toInt();

    val lista: List<Int> = listOf(num1,num2,num3,num4,num5);
    val listaPares: List<Int> = pares(lista);
    if(listaPares.isEmpty()){
        println("Nao temos pares na lista");
    }else{
        println("Os pares sao :")
        for (i in listaPares){
            println(i);
        }
    }



}