package dto;

import java.util.List;

/**
 * DTO para formatar a resposta paginada de listagens.
 * T é o tipo da Entidade retornada (ex: Sessao).
 */
public class PagedResponse<T> {

    // --- ATRIBUTOS QUE SERÃO SERIALIZADOS PARA JSON ---
    public int totalPaginas;
    public long totalElementos;
    public int quantidadeItensPorPagina;
    public int paginaAtual;
    public List<T> elementos;


    // Construtor usado pelo SessaoService para montar a resposta
    public PagedResponse(int pageIndex, int pageSize, long totalElements, List<T> elements) {

        // 1. Armazena os dados básicos
        this.paginaAtual = pageIndex;
        this.quantidadeItensPorPagina = pageSize;
        this.totalElementos = totalElements;
        this.elementos = elements;

        // 2. Calcula o total de páginas (Cálculo da Questão 5)
        // Usa Math.ceil para garantir que páginas parciais contem como uma página inteira.
        this.totalPaginas = (int) Math.ceil((double) totalElements / pageSize);
    }

    // Construtor padrão (pode ser necessário para o Jackson em alguns cenários)
    public PagedResponse() {}
}