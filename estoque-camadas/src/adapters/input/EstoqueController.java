package adapters.input;  // ← era "package presentation;"


import adapters.output.ProdutoRepositorioMemoria;

import application.GerenciadorEstoque;

import domain.model.Produto;

import domain.ports.input.IGerenciadorEstoque;

import domain.ports.output.IProdutoRepositorio;

/*
 * ============================================================
 * ADAPTADOR DE ENTRADA (Driving Adapter / Primary Adapter)
 * ============================================================
 *
 * RESPONSABILIDADE CENTRAL — COMPOSITION ROOT:
 *   Este é o único ponto do sistema que instancia e conecta tudo.
 *
 *   1. Cria o Driven Adapter (repositório em memória)
 *   2. Injeta no Application (GerenciadorEstoque)
 *   3. Chama casos de uso via interface (IGerenciadorEstoque)
 *
 * O QUE MUDOU EM RELAÇÃO AO presentation/EstoqueController:
 *   ANTES: instanciava diretamente ProdutoRepositorio e GerenciadorEstoque
 *   AGORA: monta o hexágono via injeção de dependência
 *
 * PADRÃO DO PROFESSOR:
 *   Idêntico ao AvaliacaoController do projeto avaliações.
 * ============================================================
 */
public class EstoqueController {

    public static void main(String[] args) {
        System.out.println("=== ESTOQUE-HEXAGONO ===\n");

        // ─────────────────────────────────────────────────────────
        // PASSO 1: Instanciar o Driven Adapter (Adaptador de Saída)
        //   Para mudar de memória para SQL: trocar só esta linha!
        //   Ex: IProdutoRepositorio repo = new ProdutoRepositorioSQL(conn);
        // ─────────────────────────────────────────────────────────

IProdutoRepositorio produtoRepositorio = new ProdutoRepositorioMemoria();


        // ─────────────────────────────────────────────────────────
        // PASSO 2: Injetar o Adapter no Caso de Uso (Application)
        //   GerenciadorEstoque recebe a INTERFACE, não sabe a implementação
        // ─────────────────────────────────────────────────────────

IGerenciadorEstoque gerenciador = new GerenciadorEstoque(produtoRepositorio);


        // ─────────────────────────────────────────────────────────
        // PASSO 3: Chamar casos de uso pela INTERFACE
        //   (lógica de negócio idêntica ao estoque-camadas)
        // ─────────────────────────────────────────────────────────
        gerenciador.cadastrarProduto("p1", "Teclado Mecânico", 250.00);
        gerenciador.cadastrarProduto("p2", "Mouse Gamer", 180.00);
        gerenciador.cadastrarProduto("p3", "Monitor 24\"", 920.00);

        Produto produto = gerenciador.consultarProduto("p2");
        System.out.println("Consultado: " + produto.getNome() + " - R$ " + produto.getPreco());

        double media = gerenciador.calcularPrecoMedio();
        System.out.println("Preço médio: R$ " + media);

        gerenciador.excluirProduto("p1");
        System.out.println("Produto p1 excluído.");
    }
}