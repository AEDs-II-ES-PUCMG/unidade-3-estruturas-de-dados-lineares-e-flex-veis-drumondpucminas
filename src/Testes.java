import java.time.LocalDate;
import java.util.NoSuchElementException;

public class Testes {

    private static int testesPassaram = 0;
    private static int testesFalharam = 0;

    private static void assertVerdadeiro(String descricao, boolean condicao) {
        if (condicao) {
            System.out.println("[OK] " + descricao);
            testesPassaram++;
        } else {
            System.out.println("[FALHOU] " + descricao);
            testesFalharam++;
        }
    }

    private static void assertIgual(String descricao, Object esperado, Object obtido) {
        if (esperado.equals(obtido)) {
            System.out.println("[OK] " + descricao);
            testesPassaram++;
        } else {
            System.out.println("[FALHOU] " + descricao + " - Esperado: " + esperado + ", Obtido: " + obtido);
            testesFalharam++;
        }
    }

    private static void assertExcecao(String descricao, Class<? extends Exception> excecaoEsperada, Runnable bloco) {
        try {
            bloco.run();
            System.out.println("[FALHOU] " + descricao + " - Nenhuma exceção lançada");
            testesFalharam++;
        } catch (Exception e) {
            if (excecaoEsperada.isInstance(e)) {
                System.out.println("[OK] " + descricao);
                testesPassaram++;
            } else {
                System.out.println("[FALHOU] " + descricao + " - Exceção incorreta: " + e.getClass().getSimpleName());
                testesFalharam++;
            }
        }
    }

    // ==================== TESTES DA PILHA ====================

    static void testePilhaVazia() {
        Pilha<Integer> pilha = new Pilha<>();
        assertVerdadeiro("Pilha recém-criada deve estar vazia", pilha.vazia());
    }

    static void testePilhaEmpilhar() {
        Pilha<Integer> pilha = new Pilha<>();
        pilha.empilhar(10);
        assertVerdadeiro("Pilha não deve estar vazia após empilhar", !pilha.vazia());
        assertIgual("Topo deve ser 10", 10, pilha.consultarTopo());
    }

    static void testePilhaDesempilhar() {
        Pilha<Integer> pilha = new Pilha<>();
        pilha.empilhar(1);
        pilha.empilhar(2);
        pilha.empilhar(3);
        assertIgual("Desempilhar deve retornar 3", 3, pilha.desempilhar());
        assertIgual("Desempilhar deve retornar 2", 2, pilha.desempilhar());
        assertIgual("Desempilhar deve retornar 1", 1, pilha.desempilhar());
        assertVerdadeiro("Pilha deve estar vazia após desempilhar tudo", pilha.vazia());
    }

    static void testePilhaDesempilharVazia() {
        Pilha<Integer> pilha = new Pilha<>();
        assertExcecao("Desempilhar pilha vazia deve lançar NoSuchElementException",
                NoSuchElementException.class, () -> pilha.desempilhar());
    }

    static void testePilhaSubPilha() {
        Pilha<Integer> pilha = new Pilha<>();
        pilha.empilhar(1);
        pilha.empilhar(2);
        pilha.empilhar(3);
        pilha.empilhar(4);
        pilha.empilhar(5);

        Pilha<Integer> sub = pilha.subPilha(3);
        assertIgual("SubPilha topo deve ser 5", 5, sub.desempilhar());
        assertIgual("SubPilha segundo deve ser 4", 4, sub.desempilhar());
        assertIgual("SubPilha terceiro deve ser 3", 3, sub.desempilhar());
        assertVerdadeiro("SubPilha deve estar vazia após 3 desempilhamentos", sub.vazia());
    }

    static void testePilhaSubPilhaExcedente() {
        Pilha<Integer> pilha = new Pilha<>();
        pilha.empilhar(1);
        pilha.empilhar(2);

        assertExcecao("subPilha com mais itens que disponíveis deve lançar exceção",
                IllegalArgumentException.class, () -> pilha.subPilha(5));
    }

    static void testePilhaSubPilhaNaoAlteraOriginal() {
        Pilha<Integer> pilha = new Pilha<>();
        pilha.empilhar(10);
        pilha.empilhar(20);
        pilha.empilhar(30);

        Pilha<Integer> sub = pilha.subPilha(2);
        assertIgual("Pilha original deve manter topo = 30", 30, pilha.consultarTopo());
    }

    static void testePilhaToString() {
        Pilha<Integer> pilha = new Pilha<>();
        pilha.empilhar(1);
        pilha.empilhar(2);
        pilha.empilhar(3);
        assertIgual("toString da pilha", "[3, 2, 1]", pilha.toString());
    }

    // ==================== TESTES DA FILA ====================

    static void testeFilaVazia() {
        Fila<Integer> fila = new Fila<>();
        assertVerdadeiro("Fila recém-criada deve estar vazia", fila.vazia());
    }

    static void testeFilaEnfileirar() {
        Fila<Integer> fila = new Fila<>();
        fila.enfileirar(10);
        assertVerdadeiro("Fila não deve estar vazia após enfileirar", !fila.vazia());
        assertIgual("Frente deve ser 10", 10, fila.consultarFrente());
    }

    static void testeFilaDesenfileirar() {
        Fila<Integer> fila = new Fila<>();
        fila.enfileirar(1);
        fila.enfileirar(2);
        fila.enfileirar(3);
        assertIgual("Desenfileirar deve retornar 1", 1, fila.desenfileirar());
        assertIgual("Desenfileirar deve retornar 2", 2, fila.desenfileirar());
        assertIgual("Desenfileirar deve retornar 3", 3, fila.desenfileirar());
        assertVerdadeiro("Fila deve estar vazia após desenfileirar tudo", fila.vazia());
    }

    static void testeFilaDesenfileirarVazia() {
        Fila<Integer> fila = new Fila<>();
        assertExcecao("Desenfileirar fila vazia deve lançar NoSuchElementException",
                NoSuchElementException.class, () -> fila.desenfileirar());
    }

    static void testeFilaOrdemFIFO() {
        Fila<String> fila = new Fila<>();
        fila.enfileirar("A");
        fila.enfileirar("B");
        fila.enfileirar("C");
        assertIgual("Primeiro a sair deve ser A", "A", fila.desenfileirar());
        assertIgual("Segundo a sair deve ser B", "B", fila.desenfileirar());
        assertIgual("Terceiro a sair deve ser C", "C", fila.desenfileirar());
    }

    static void testeFilaContarOcorrencias() {
        Fila<Character> fila = new Fila<>();
        String nome = "Drummond";
        for (char c : nome.toCharArray()) {
            fila.enfileirar(c);
        }
        assertIgual("Deve contar 2 ocorrências de 'd' (case sensitive - 1 minúsculo)", 1, fila.contarOcorrencias('d'));
        assertIgual("Deve contar 1 ocorrência de 'D'", 1, fila.contarOcorrencias('D'));
        assertIgual("Deve contar 1 ocorrência de 'r'", 1, fila.contarOcorrencias('r'));
        assertIgual("Deve contar 0 ocorrências de 'z'", 0, fila.contarOcorrencias('z'));
        assertIgual("Deve contar 2 ocorrências de 'm'", 2, fila.contarOcorrencias('m'));
    }

    static void testeFilaExtrairLote() {
        Fila<Integer> fila = new Fila<>();
        fila.enfileirar(1);
        fila.enfileirar(2);
        fila.enfileirar(3);
        fila.enfileirar(4);
        fila.enfileirar(5);

        Fila<Integer> lote = fila.extrairLote(3);
        assertIgual("Lote primeiro deve ser 1", 1, lote.desenfileirar());
        assertIgual("Lote segundo deve ser 2", 2, lote.desenfileirar());
        assertIgual("Lote terceiro deve ser 3", 3, lote.desenfileirar());
        assertVerdadeiro("Lote deve estar vazio", lote.vazia());

        assertIgual("Fila original deve ter 4 na frente", 4, fila.desenfileirar());
        assertIgual("Fila original deve ter 5", 5, fila.desenfileirar());
        assertVerdadeiro("Fila original deve estar vazia", fila.vazia());
    }

    static void testeFilaExtrairLoteMaiorQueDisponivel() {
        Fila<Integer> fila = new Fila<>();
        fila.enfileirar(10);
        fila.enfileirar(20);

        Fila<Integer> lote = fila.extrairLote(5);
        assertIgual("Lote deve conter 10", 10, lote.desenfileirar());
        assertIgual("Lote deve conter 20", 20, lote.desenfileirar());
        assertVerdadeiro("Lote deve estar vazio após 2 itens", lote.vazia());
        assertVerdadeiro("Fila original deve estar vazia", fila.vazia());
    }

    static void testeFilaToString() {
        Fila<Integer> fila = new Fila<>();
        fila.enfileirar(1);
        fila.enfileirar(2);
        fila.enfileirar(3);
        assertIgual("toString da fila", "[1, 2, 3]", fila.toString());
    }

    // ==================== TESTES DA CELULA ====================

    static void testeCelulaCriacao() {
        Celula<Integer> celula = new Celula<>(42);
        assertIgual("Item da celula deve ser 42", 42, celula.getItem());
        assertVerdadeiro("Proximo deve ser null", celula.getProximo() == null);
    }

    static void testeCelulaEncadeamento() {
        Celula<Integer> c1 = new Celula<>(1);
        Celula<Integer> c2 = new Celula<>(2, c1);
        assertIgual("Item de c2 deve ser 2", 2, c2.getItem());
        assertIgual("Proximo de c2 deve ser c1", c1, c2.getProximo());
        assertIgual("Item do proximo de c2 deve ser 1", 1, c2.getProximo().getItem());
    }

    // ==================== TESTES DO PRODUTO ====================

    static void testeProdutoNaoPerecivel() {
        ProdutoNaoPerecivel p = new ProdutoNaoPerecivel("Caneta", 5.0, 0.5);
        assertIgual("Valor de venda deve ser 7.50", 7.5, p.valorDeVenda());
    }

    static void testeProdutoNaoPerecivelMargemPadrao() {
        ProdutoNaoPerecivel p = new ProdutoNaoPerecivel("Lapis", 10.0);
        assertIgual("Valor de venda com margem padrão deve ser 12.0", 12.0, p.valorDeVenda());
    }

    static void testeProdutoPerecivel() {
        LocalDate validade = LocalDate.now().plusDays(30);
        ProdutoPerecivel p = new ProdutoPerecivel("Iogurte", 8.0, 0.25, validade);
        assertIgual("Valor de venda deve ser 10.0", 10.0, p.valorDeVenda());
    }

    static void testeProdutoPerecivelComDesconto() {
        LocalDate validade = LocalDate.now().plusDays(3);
        ProdutoPerecivel p = new ProdutoPerecivel("Leite", 8.0, 0.25, validade);
        double esperado = 8.0 * 1.25 * 0.75;
        assertIgual("Valor de venda com desconto validade", esperado, p.valorDeVenda());
    }

    static void testeProdutoInvalido() {
        assertExcecao("Produto com descrição curta deve lançar exceção",
                IllegalArgumentException.class,
                () -> new ProdutoNaoPerecivel("AB", 5.0, 0.5));
    }

    static void testeProdutoCriarDoTexto() {
        Produto p = Produto.criarDoTexto("1;Caneta azul;5.00;0.30");
        assertVerdadeiro("Produto criado do texto não deve ser null", p != null);
        assertVerdadeiro("Produto deve ser ProdutoNaoPerecivel", p instanceof ProdutoNaoPerecivel);
    }

    static void testeProdutoGerarDadosTexto() {
        ProdutoNaoPerecivel p = new ProdutoNaoPerecivel("Borracha", 2.50, 0.40);
        String dados = p.gerarDadosTexto();
        assertVerdadeiro("Dados texto deve começar com '1;Borracha'", dados.startsWith("1;Borracha"));
    }

    // ==================== TESTES DO PEDIDO ====================

    static void testePedidoCriacao() {
        Pedido pedido = new Pedido(LocalDate.now(), 1);
        assertIgual("Pedido deve ter 0 produtos", 0, pedido.getQuantosProdutos());
    }

    static void testePedidoIncluirProduto() {
        Pedido pedido = new Pedido(LocalDate.now(), 2);
        ProdutoNaoPerecivel p = new ProdutoNaoPerecivel("Caderno", 10.0, 0.5);
        boolean resultado = pedido.incluirProduto(p);
        assertVerdadeiro("Incluir produto deve retornar true", resultado);
        assertIgual("Pedido deve ter 1 produto", 1, pedido.getQuantosProdutos());
    }

    static void testePedidoValorFinalSemDesconto() {
        Pedido pedido = new Pedido(LocalDate.now(), 2);
        pedido.incluirProduto(new ProdutoNaoPerecivel("ProdA", 10.0, 0.5));
        pedido.incluirProduto(new ProdutoNaoPerecivel("ProdB", 20.0, 0.5));
        double esperado = 15.0 + 30.0;
        assertIgual("Valor final parcelado deve ser 45.0", esperado, pedido.valorFinal());
    }

    static void testePedidoValorFinalComDesconto() {
        Pedido pedido = new Pedido(LocalDate.now(), 1);
        pedido.incluirProduto(new ProdutoNaoPerecivel("ProdA", 10.0, 0.5));
        pedido.incluirProduto(new ProdutoNaoPerecivel("ProdB", 20.0, 0.5));
        double esperado = (15.0 + 30.0) * 0.85;
        assertIgual("Valor final à vista deve ser 38.25", 38.25, pedido.valorFinal());
    }

    // ==================== TESTES DE INTEGRAÇÃO ====================

    static void testeFilaPedidos() {
        Fila<Pedido> filaPedidos = new Fila<>();
        Pedido p1 = new Pedido(LocalDate.now(), 1);
        Pedido p2 = new Pedido(LocalDate.now(), 2);
        filaPedidos.enfileirar(p1);
        filaPedidos.enfileirar(p2);

        assertVerdadeiro("Fila de pedidos não deve estar vazia", !filaPedidos.vazia());
        Pedido desenfileirado = filaPedidos.desenfileirar();
        assertIgual("Primeiro pedido desenfileirado deve ser p1", p1.getIdPedido(), desenfileirado.getIdPedido());
    }

    static void testePilhaProdutosRecentes() {
        Pilha<Produto> pilha = new Pilha<>();
        ProdutoNaoPerecivel p1 = new ProdutoNaoPerecivel("ProdA", 5.0, 0.3);
        ProdutoNaoPerecivel p2 = new ProdutoNaoPerecivel("ProdB", 8.0, 0.4);
        ProdutoNaoPerecivel p3 = new ProdutoNaoPerecivel("ProdC", 12.0, 0.2);

        pilha.empilhar(p1);
        pilha.empilhar(p2);
        pilha.empilhar(p3);

        Pilha<Produto> sub = pilha.subPilha(2);
        assertIgual("Topo da subPilha deve ser ProdC", p3, sub.desempilhar());
        assertIgual("Segundo da subPilha deve ser ProdB", p2, sub.desempilhar());
    }

    static void testeFilaCaracteresTarefa1() {
        Fila<Character> fila = new Fila<>();
        String nome = "Drummond";
        for (char c : nome.toCharArray()) {
            fila.enfileirar(c);
        }
        assertIgual("Fila toString deve mostrar caracteres", "[D, r, u, m, m, o, n, d]", fila.toString());
        assertIgual("Contagem de 'm' deve ser 2", 2, fila.contarOcorrencias('m'));
        assertIgual("Contagem de 'o' deve ser 1", 1, fila.contarOcorrencias('o'));
    }

    static void testePilhaDigitosMatricula() {
        Pilha<Integer> pilha = new Pilha<>();
        int[] digitos = {8, 3, 5, 1, 7, 9, 2, 0, 4, 6};
        for (int d : digitos) {
            pilha.empilhar(d);
        }
        assertIgual("Topo da pilha de matrícula deve ser 6", 6, pilha.consultarTopo());
        assertVerdadeiro("Pilha não deve estar vazia", !pilha.vazia());
        assertIgual("toString da pilha matrícula", "[6, 4, 0, 2, 9, 7, 1, 5, 3, 8]", pilha.toString());
    }

    // ==================== MAIN ====================

    public static void main(String[] args) {
        System.out.println("============================================");
        System.out.println("     TESTES UNITÁRIOS - AEDs II");
        System.out.println("============================================\n");

        System.out.println("--- Testes da Celula ---");
        testeCelulaCriacao();
        testeCelulaEncadeamento();

        System.out.println("\n--- Testes da Pilha ---");
        testePilhaVazia();
        testePilhaEmpilhar();
        testePilhaDesempilhar();
        testePilhaDesempilharVazia();
        testePilhaSubPilha();
        testePilhaSubPilhaExcedente();
        testePilhaSubPilhaNaoAlteraOriginal();
        testePilhaToString();

        System.out.println("\n--- Testes da Fila ---");
        testeFilaVazia();
        testeFilaEnfileirar();
        testeFilaDesenfileirar();
        testeFilaDesenfileirarVazia();
        testeFilaOrdemFIFO();
        testeFilaContarOcorrencias();
        testeFilaExtrairLote();
        testeFilaExtrairLoteMaiorQueDisponivel();
        testeFilaToString();

        System.out.println("\n--- Testes do Produto ---");
        testeProdutoNaoPerecivel();
        testeProdutoNaoPerecivelMargemPadrao();
        testeProdutoPerecivel();
        testeProdutoPerecivelComDesconto();
        testeProdutoInvalido();
        testeProdutoCriarDoTexto();
        testeProdutoGerarDadosTexto();

        System.out.println("\n--- Testes do Pedido ---");
        testePedidoCriacao();
        testePedidoIncluirProduto();
        testePedidoValorFinalSemDesconto();
        testePedidoValorFinalComDesconto();

        System.out.println("\n--- Testes de Integração ---");
        testeFilaPedidos();
        testePilhaProdutosRecentes();
        testeFilaCaracteresTarefa1();
        testePilhaDigitosMatricula();

        System.out.println("\n============================================");
        System.out.println("  RESULTADO: " + testesPassaram + " passaram, " + testesFalharam + " falharam.");
        System.out.println("============================================");
    }
}
