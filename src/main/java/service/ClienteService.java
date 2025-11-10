package service;

import dto.ClienteRequestDTO;
import exception.NotFoundException;
import io.quarkus.cache.CacheInvalidate;
import model.Cliente;
import io.quarkus.cache.CacheResult;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import model.Ingresso;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ClienteService {

    private static final String CACHE_CLIENTES = "clientes-cache";

    /**
     * Busca um Cliente pelo seu CPF.
     * Esta é a chave de busca para vincular a venda de ingresso.
     */
    @CacheResult(cacheName = CACHE_CLIENTES)
    public Optional<Cliente> buscarClientePorCpf(String cpf) {
        // Panache Query: Encontra o cliente onde o campo 'cpf' é igual ao parâmetro fornecido.
        String cpfLimpo = cpf.replaceAll("[^0-9]", "");
        return Cliente.find("cpf", cpfLimpo).firstResultOptional();
    }

    /**
     * Busca um Cliente pelo ID primário (PK).
     */
    public Optional<Cliente> buscarClientePorId(Long id) {
        // Panache findByIdOptional usa a chave primária (o campo 'id' gerado ou o CPF, dependendo do mapeamento)
        return Cliente.findByIdOptional(id);
    }

    // --- Métodos de CRUD para Cliente ---

    /**
     * Exemplo de método para criar um cliente (pode ser expandido).
     * @param cliente A entidade Cliente a ser persistida.
     * @return O cliente persistido.
     */
    @Transactional
    public Cliente criarCliente(Cliente cliente) {
        cliente.persist();
        return cliente;
    }

    public List<Cliente> listarTodos() {
        return Cliente.listAll();
    }

    @Transactional
    @CacheInvalidate(cacheName = CACHE_CLIENTES) // ESTE É O NOVO CÓDIGO!
    public Cliente criar(ClienteRequestDTO dto) {
        // ... (lógica de verificação de CPF duplicado) ...

        Cliente cliente = new Cliente();
        cliente.setNome(dto.nome);

        cliente.cpf = dto.cpf.replaceAll("[^0-9]", "");
        cliente.setDataNascimento(dto.dataNascimento);

        cliente.persist();
        return cliente;
    }

    @Transactional
    @CacheInvalidate(cacheName = CACHE_CLIENTES)
    public boolean excluirCliente(Long id) {
        Cliente cliente = Cliente.findById(id);
        if (cliente == null) {
            return false; // Cliente não encontrado
        }
        long ingressosDeletados = Ingresso.delete("cliente", cliente);
        cliente.delete();

        return true;
    }

    @Transactional
    @CacheInvalidate(cacheName = CACHE_CLIENTES)
    public boolean excluirClientePorCpf(String cpf) {
        // 1. Limpa o CPF para garantir a busca correta no banco (que deve estar limpo)
        String cpfLimpo = cpf.replaceAll("[^0-9]", "");

        // 2. Busca o cliente pelo CPF
        Optional<Cliente> clienteOptional = Cliente.find("cpf", cpfLimpo).firstResultOptional();

        if (clienteOptional.isEmpty()) {
            return false; // Cliente não encontrado
        }

        Cliente cliente = clienteOptional.get();

        // 3. EXCLUIR TODOS OS INGRESSOS DESTE CLIENTE
        // (A variável 'Ingresso' deve ser sua entidade Panache para Ingresso)
        Ingresso.delete("cliente", cliente);

        // 4. Excluir o cliente (o Panache delete() na instância retorna void)
        cliente.delete();

        return true;
    }
}