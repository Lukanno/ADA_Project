package service; // Seu pacote atual

// IMPORTAÇÕES CORRIGIDAS PARA A SUA ESTRUTURA

import dto.SessaoResponseDTO;
import dto.client.FilmeDTO;
import exception.NotFoundException; // CORREÇÃO: Removendo 'ada.tech'
import dto.PagedResponse;          // CORREÇÃO: Removendo 'ada.tech'
import dto.SessaoRequestDTO;
import client.FilmeClient;
// As classes Enums, Model e Panache permanecem
import enums.TipoAudio;
import enums.TipoVideo;
import io.quarkus.cache.CacheInvalidateAll;
import io.quarkus.cache.CacheResult;
import io.quarkus.panache.common.Page;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.inject.Inject;

import model.Sala;
import model.Sessao;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.time.Duration;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class SessaoService {

    private static final String CACHE_SESSOES = "sessoes-cache";

    @RestClient
    @Inject
    FilmeClient filmeClient;

    // --- MÉTODOS DE LEITURA (GET) ---

    @Transactional // <-- ADICIONE ESTA ANOTAÇÃO AQUI
    @CacheResult(cacheName = CACHE_SESSOES)
    public PagedResponse<Sessao> buscarTodasSessoes(int pageIndex, int pageSize) {
        long totalElementos = Sessao.count();
        Page page = Page.of(pageIndex, pageSize);
        List<Sessao> sessoes = Sessao.findAll()
                .page(page)
                .list();

        return new PagedResponse<>(pageIndex, pageSize, totalElementos, sessoes);
    }

    @CacheResult(cacheName = CACHE_SESSOES)
    public Optional<Sessao> buscarSessaoPorId(Long id) {
        return Sessao.findByIdOptional(id);
    }

    // --- MÉTODOS DE ESCRITA (POST, PUT, DELETE) ---

    private Sessao mapDtoToEntity(Sessao sessao, SessaoRequestDTO dto) {
        // Validação do Filme na API Externa
        try {
            filmeClient.buscarFilme(dto.idFilme);
        } catch (Exception e) {
            throw new NotFoundException("Filme não encontrado na API externa com ID: " + dto.idFilme);
        }

        // CORREÇÃO: ATRIBUIÇÃO DIRETA DOS CAMPOS (Panache Active Record)
        sessao.idFilme = dto.idFilme;
        sessao.horario = dto.horarioInicio;
        sessao.precoInteira = dto.precoInteira;

        sessao.tipoAudio = TipoAudio.valueOf(dto.tipoAudio.toUpperCase());
        sessao.tipoVideo = TipoVideo.valueOf(dto.tipoVideo.toUpperCase());

        // Busca de entidade Sala
        sessao.sala = (Sala) Sala.findByIdOptional(dto.idSala)
                .orElseThrow(() -> new NotFoundException("Sala não encontrada com ID: " + dto.idSala));

        return sessao;
    }

    /**
     * Mapeia a Entidade Sessao persistida para o DTO de Resposta,
     * buscando o nome do filme na API externa.
     */
    public SessaoResponseDTO mapEntityToResponseDTO(Sessao sessao) {
        SessaoResponseDTO dto = new SessaoResponseDTO();

        String nomeFilme = "Filme não encontrado"; // Valor padrão em caso de erro
        Integer runtime = null; // Valor padrão em caso de erro

        // 1. Chamar a API externa para buscar o nome do filme
        try {
            // Assume que filmeClient.buscarFilme retorna um FilmeDTO com o campo 'title'
            FilmeDTO filmeDetalhes = filmeClient.buscarFilme(sessao.idFilme);
            nomeFilme = filmeDetalhes.title;

        } catch (Exception e) {
            // Logar o erro de integração aqui para monitoramento, mas não quebrar o endpoint
            // e.printStackTrace();
        }
        try {
            // Assume que filmeClient.buscarFilme retorna um FilmeDTO com o campo 'runtime'
            FilmeDTO filmeDetalhes = filmeClient.buscarFilme(sessao.idFilme);
            runtime = filmeDetalhes.runtime;

        } catch (Exception e) {
            // Logar o erro de integração aqui para monitoramento, mas não quebrar o endpoint
            // e.printStackTrace();
        }

        // 2. Mapeamento de dados (Entidade -> DTO)
        dto.id = sessao.id;
        dto.idFilme = sessao.idFilme;
        dto.nomeFilme = nomeFilme;
        dto.duracao = runtime;


        dto.horario = sessao.horario;
        dto.sala = sessao.sala;
        dto.tipoVideo = sessao.tipoVideo;
        dto.tipoAudio = sessao.tipoAudio;
        dto.precoInteira = sessao.precoInteira;

        return dto;
    }

    @Transactional
    @CacheInvalidateAll(cacheName = CACHE_SESSOES)
    public Sessao criarSessao(SessaoRequestDTO sessaoDTO) {
        Sessao novaSessao = new Sessao();
        mapDtoToEntity(novaSessao, sessaoDTO);
        novaSessao.persist();
        return novaSessao;
    }

    @Transactional
    @CacheInvalidateAll(cacheName = CACHE_SESSOES)
    public Sessao atualizarSessao(Long id, SessaoRequestDTO sessaoDTO) {

        Sessao sessao = (Sessao) Sessao.findByIdOptional(id)
                .orElseThrow(() -> new NotFoundException("Sessão não encontrada para atualização."));

        mapDtoToEntity(sessao, sessaoDTO);

        return sessao;
    }

    @Transactional
    @CacheInvalidateAll(cacheName = CACHE_SESSOES)
    public boolean deletarSessao(Long id) {
        return Sessao.deleteById(id);
    }
}