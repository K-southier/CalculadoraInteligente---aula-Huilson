fun main(){
    println("digite sua operacao")
    var op = readln().replace("", "")

    if(op.contains("+")){
        val soma = op.split("+")
        println (soma[0].trim().toInt() + soma[1].trim().toInt())
    }else if (op.contains("-")){
        val soma = op.split("")
        println (soma[0].trim().toInt() - soma[1].trim().toInt())
    }else if (op.contains("/")){
        val soma = op.split("")
        println (soma[0].trim().toInt() / soma[1].trim().toInt())
    }else if (op.contains("*")){
        val soma = op.split("")
        println (soma[0].trim().toInt() * soma[1].trim().toInt())
    }
}