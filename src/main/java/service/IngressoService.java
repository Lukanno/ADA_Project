package service;

import dto.IngressoRequestDTO;
import exception.NotFoundException;
import model.Ingresso;
import model.Sessao;
import model.Cliente;
import vo.Assento;

import io.quarkus.cache.CacheInvalidateAll;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class IngressoService {

    private static final String CACHE_INGRESSOS = "ingressos-cache";

    @Inject
    SessaoService sessaoService; // Para buscar a Sessão

    @Inject
    ClienteService clienteService; // Para buscar o Cliente

    @Transactional
    @CacheInvalidateAll(cacheName = CACHE_INGRESSOS)
    public Ingresso vender(IngressoRequestDTO dto) {

        // 1. Validar e Buscar a Sessão
        Sessao sessao = sessaoService.buscarSessaoPorId(dto.idSessao)
                .orElseThrow(() -> new NotFoundException("Sessão não encontrada com ID: " + dto.idSessao));

        // 2. Buscar/Criar o Cliente (Assumindo que o ClienteService lida com isso)
        // Por exemplo: Cliente cliente = clienteService.buscarOuCriarPorCpf(dto.cpfCliente);
        // Usaremos o findByIdOptional pois o Cliente é uma Entidade.
        Cliente cliente = clienteService.buscarClientePorCpf(dto.cpfCliente)
                .orElseThrow(() -> new NotFoundException("Cliente não encontrado com CPF: " + dto.cpfCliente));


        // 3. Validação de Assento (CRÍTICA)
        // VERIFICA SE O ASSENTO JÁ FOI VENDIDO PARA ESTA SESSÃO
        if (assentoJaVendido(sessao, dto.assento)) {
            // Se o assento já estiver em uso para esta sessão
            throw new IllegalArgumentException("Assento " + dto.assento + " já está ocupado para esta sessão.");
        }

        // 4. Criação do Ingresso
        Ingresso novoIngresso = new Ingresso();
        novoIngresso.cliente = cliente;
        novoIngresso.sessao = sessao;
        novoIngresso.assento = dto.assento;
        novoIngresso.tipoIngresso = dto.tipoIngresso;
        novoIngresso.setFoiUtilizado(false);

        novoIngresso.persist();
        return novoIngresso;
    }


    // --- MÉTODOS AUXILIARES E CRUD ---

    /**
     * Verifica se o Assento já está vinculado a um Ingresso para a sessão fornecida.
     */
    private boolean assentoJaVendido(Sessao sessao, Assento assento) {
        // Panache Query: Busca qualquer Ingresso onde a sessão e o assento correspondam.
        long count = Ingresso.find("sessao = ?1 and assento.fileira = ?2 and assento.coluna = ?3",
                        sessao, assento.fileira, assento.coluna)
                .count();
        return count > 0;
    }

    /**
     * Lista todos os ingressos.
     */
    public List<Ingresso> listarTodos() {
        return Ingresso.listAll();
    }

    /**
     * Busca um ingresso por ID.
     */
    public Optional<Ingresso> buscarPorId(Long id) {
        return Ingresso.findByIdOptional(id);
    }

    /**
     * Marca um ingresso como utilizado (PUT/Atualização).
     */
    @Transactional
    @CacheInvalidateAll(cacheName = CACHE_INGRESSOS)
    public Ingresso marcarUtilizado(Long id) {
        Ingresso ingresso = buscarPorId(id)
                .orElseThrow(() -> new NotFoundException("Ingresso não encontrado."));

        if (ingresso.isFoiUtilizado()) {
            throw new IllegalArgumentException("Ingresso já foi utilizado.");
        }

        ingresso.setFoiUtilizado(true);
        // O Panache salva automaticamente
        return ingresso;
    }

    /**
     * Cancela/Deleta um ingresso (DELETE).
     */
    @Transactional
    @CacheInvalidateAll(cacheName = CACHE_INGRESSOS)
    public boolean cancelar(Long id) {
        return Ingresso.deleteById(id);
    }
}