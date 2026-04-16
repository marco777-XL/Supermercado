fun main() {

    val produtos = mutableMapOf<String, Double>()
    var opcao: Int

    do {
        println("\n=====// SUPERMERCADO //=====")
        println("1 - Adicionar produto")
        println("2 - Remover produto")
        println("3 - Alterar preço")
        println("4 - Mostrar produtos")
        println("0 - Sair")

        print("Escolha: ")
        opcao = readln().toInt()

        when (opcao) {

            1 -> {
                print("Nome do produto: ")
                val nome = readln()

                print("Preço: ")
                val preco = readln().toDouble()

                produtos[nome] = preco

                println("Produto adicionado!")
            }

            2 -> {
                print("Nome do produto para remover: ")
                val nome = readln()

                if (produtos.remove(nome) != null) {
                    println("Produto removido!")
                } else {
                    println("Produto não encontrado.")
                }
            }

            3 -> {
                print("Nome do produto: ")
                val nome = readln()

                if (produtos.containsKey(nome)) {

                    print("Novo preço: ")
                    val novoPreco = readln().toDouble()

                    produtos[nome] = novoPreco

                    println("Preço alterado!")
                } else {
                    println("Produto não encontrado.")
                }
            }

            4 -> {
                println("\n--- Lista de Produtos ---")

                if (produtos.isEmpty()) {
                    println("Nenhum produto cadastrado.")
                } else {
                    for ((nome, preco) in produtos) {
                        println("$nome - R$ $preco")
                    }
                }
            }
        }

    } while (opcao != 0)

    println("Programa encerrado.")
}