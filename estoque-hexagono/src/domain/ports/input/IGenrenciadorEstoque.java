// Arquivo: src/domain/ports/input/IGerenciadorEstoque.java
package domain.ports.input;

import domain.model.Produto;

/*
 * ============================================================
 * PORTA DE ENTRADA (Driving Port / Input Port)
 * ============================================================
 *
 * RESPONSABILIDADE:
 *   Define o CONTRATO dos casos de uso disponíveis.
 *   O Controller (Adapter de entrada) usa esta interface.
 *
 * REGRA HEXAGONAL:
 *   - Definida DENTRO do hexágono (pacote domain.ports.input)
 *   - Adaptadores de entrada dependem DESTA interface
 *   - GerenciadorEstoque (Application) IMPLEMENTA esta interface
 *
 * PADRÃO DO PROFESSOR:
 *   Idêntico à IGerenciadorAvaliacoes do projeto avaliações.
 * ============================================================
 */
public interface IGerenciadorEstoque {

    /**
     * Cadastra um novo produto no estoque.
     * @param id    Identificador único
     * @param nome  Nome do produto
     * @param preco Preço (deve ser ≥ 0)
     */
    void cadastrarProduto(String id, String nome, double preco);

    /**
     * Consulta um produto pelo ID.
     * @param id Identificador do produto
     * @return Produto encontrado
     * @throws IllegalArgumentException se não existir
     */
    Produto consultarProduto(String id);

    /**
     * Remove um produto do estoque.
     * @param id Identificador do produto
     * @throws IllegalArgumentException se não existir
     */
    void excluirProduto(String id);

    /**
     * Calcula o preço médio de todos os produtos.
     * @return Média dos preços, ou 0.0 se estoque vazio
     */
    double calcularPrecoMedio();
}