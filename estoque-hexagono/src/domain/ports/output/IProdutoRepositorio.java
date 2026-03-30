package domain.ports.output;

import domain.model.Produto;
import java.util.List;

/*
 * ============================================================
 * PORTA DE SAÍDA (Driven Port / Output Port)
 * ============================================================
 *
 * RESPONSABILIDADE:
 *   Define o CONTRATO que o domínio exige para persistir produtos.
 *   Diz "preciso dessas operações", sem dizer como serão feitas.
 *
 * REGRA HEXAGONAL — INVERSÃO DE DEPENDÊNCIA:
 *   ANTES: Application → ProdutoRepositorio (classe concreta da infra)
 *   AGORA: Application → IProdutoRepositorio (interface do domínio)
 *                        ↑ implementa
 *                        ProdutoRepositorioMemoria (adapter externo)
 *
 * PADRÃO DO PROFESSOR:
 *   Idêntico ao ITrabalhoRepositorio do projeto avaliações.
 * ============================================================
 */
public interface IProdutoRepositorio {

    /**
     * Persiste um produto no armazenamento.
     * Implementação decide se usa HashMap, SQL, arquivo, etc.
     */
    void salvar(Produto produto);

    /**
     * Busca um produto pelo ID.
     * @return Produto encontrado, ou null se não existir
     */
    Produto buscarPorId(String id);

    /**
     * Remove um produto pelo ID.
     */
    void excluirPorId(String id);

    /**
     * Lista todos os produtos cadastrados.
     * @return Lista (nunca null, pode ser vazia)
     */
    List<Produto> listarTodos();
}