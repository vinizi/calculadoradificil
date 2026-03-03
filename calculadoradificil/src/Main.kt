import java.util.Stack

fun main() {

    print("Digite a expressão (mínimo 9 caracteres): ")
    val entrada = readLine()?.replace(" ", "")

    if (entrada == null || entrada.length < 9) {
        println("Erro: a expressão deve ter no mínimo 9 caracteres.")
        return
    }

    try {
        val resultado = calcularExpressao(entrada)
        println("Resultado: $resultado")
    } catch (e: Exception) {
        println("Erro na expressão! Verifique os operadores e parênteses.")
    }
}

fun calcularExpressao(expr: String): Double {
    val valores = Stack<Double>()
    val operadores = Stack<Char>()

    var i = 0
    while (i < expr.length) {

        if (expr[i].isDigit()) {
            var numero = ""
            while (i < expr.length && (expr[i].isDigit() || expr[i] == '.')) {
                numero += expr[i]
                i++
            }
            valores.push(numero.toDouble())
            continue
        }

        if (expr[i] == '(') {
            operadores.push(expr[i])
        }

        else if (expr[i] == ')') {
            while (operadores.peek() != '(') {
                valores.push(aplicarOperador(operadores.pop(), valores.pop(), valores.pop()))
            }
            operadores.pop()
        }

        else if (expr[i] in charArrayOf('+', '-', '*', '/')) {

            while (operadores.isNotEmpty() && prioridade(operadores.peek()) >= prioridade(expr[i])) {
                valores.push(aplicarOperador(operadores.pop(), valores.pop(), valores.pop()))
            }
            operadores.push(expr[i])
        }

        i++
    }

    while (operadores.isNotEmpty()) {
        valores.push(aplicarOperador(operadores.pop(), valores.pop(), valores.pop()))
    }

    return valores.pop()
}

fun prioridade(op: Char): Int {
    return if (op == '+' || op == '-') 1 else if (op == '*' || op == '/') 2 else 0
}

fun aplicarOperador(op: Char, b: Double, a: Double): Double {
    return when (op) {
        '+' -> a + b
        '-' -> a - b
        '*' -> a * b
        '/' -> a / b
        else -> 0.0
    }
}