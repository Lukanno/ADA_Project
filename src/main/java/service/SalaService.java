package service;

import dto.SalaRequestDTO;
import exception.NotFoundException; // Sua exceção customizada
import model.Sala;
import enums.TipoVideo; // Assumindo que TipoVideo está em enums

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
// Anotações de Cache (Opcionais para Sala, mas boa prática)
import io.quarkus.cache.CacheInvalidateAll;
import io.quarkus.cache.CacheResult;

import java.util.List;

@ApplicationScoped
public class SalaService {

    private static final String CACHE_SALAS = "salas-cache";

    // Método auxiliar para mapear DTO para Entidade
    private Sala mapDtoToEntity(Sala sala, SalaRequestDTO dto) {
        sala.id = dto.id;
        sala.capacidadeMaxima = dto.capacidadeMaxima;
        sala.numeroFileiras = dto.numeroFileiras;
        sala.numeroColunas = dto.numeroColunas;

        // Mapeamento de Enum (usando o mesmo padrão do SessaoService)
        sala.tipoTela = TipoVideo.valueOf(dto.tipoTela.toUpperCase());
        return sala;
    }

    // Método para criar (POST)
    @Transactional
    @CacheInvalidateAll(cacheName = CACHE_SALAS)
    public Sala criarSala(SalaRequestDTO salaDTO) {
        Sala novaSala = new Sala();
        mapDtoToEntity(novaSala, salaDTO);
        novaSala.persist(); // Panache persiste a entidade
        return novaSala;
    }

    // Método para buscar (GET) - Para usar na validação do SessaoService
    @CacheResult(cacheName = CACHE_SALAS)
    public Sala buscarSalaPorId(Long id) {
        // Se a Sala não for encontrada, lança a exceção 404
        return (Sala) Sala.findByIdOptional(id)
                .orElseThrow(() -> new NotFoundException("Sala não encontrada com ID: " + id));
    }

    @CacheResult(cacheName = CACHE_SALAS)
    public List<Sala> listarTodasSalas() {
        // Panache (ORM) busca todos os registros da entidade Sala
        return Sala.listAll();
    }
    // ... Implementar atualizarSala e deletarSala para CRUD completo
}