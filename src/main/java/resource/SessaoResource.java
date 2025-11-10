package resource; // Ajuste o pacote conforme sua estrutura

import dto.SessaoRequestDTO;
import dto.SessaoResponseDTO;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import model.Sessao;
import dto.PagedResponse;
import service.SessaoService;

@Path("/sessoes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SessaoResource {

    @Inject
    SessaoService sessaoService;

    // --- 1. POST: Criação (Com Validação) ---
    @POST
    public Response criarSessao(@Valid SessaoRequestDTO sessaoDTO) {
        // 1. Cria a sessão e a persiste (Retorna a Entidade Sessao)
        Sessao novaSessao = sessaoService.criarSessao(sessaoDTO);

        // 2. Mapeia a Entidade para o DTO de Resposta ENRIQUECIDO
        // Note que você precisará tornar o método mapEntityToResponseDTO público no Service
        SessaoResponseDTO responseDTO = sessaoService.mapEntityToResponseDTO(novaSessao);

        // 3. Retorna o DTO com o nome do filme
        return Response.status(Response.Status.CREATED).entity(responseDTO).build();
    }

    // --- 2. GET: Listagem com Paginação ---
    @GET
    public PagedResponse<Sessao> listarSessoes(
            @QueryParam("page") @DefaultValue("0") int pageIndex,
            @QueryParam("size") @DefaultValue("10") int pageSize) {

        return sessaoService.buscarTodasSessoes(pageIndex, pageSize);
    }

    // --- 3. GET: Busca por ID ---
    @GET
    @Path("/{id}")
    public Sessao buscarSessaoPorId(@PathParam("id") Long id) {
        // O orElseThrow() deve ser tratado no Service ou você usa o get() e trata aqui.
        // O Panache findByIdOptional() está no Service, que deve lançar sua NotFoundException.
        return sessaoService.buscarSessaoPorId(id)
                .orElseThrow(() -> new NotFoundException("Sessão não encontrada com ID: " + id));
    }

    // --- 4. PUT: Atualização ---
    @PUT
    @Path("/{id}")
    public Sessao atualizarSessao(@PathParam("id") Long id, @Valid SessaoRequestDTO sessaoDTO) {
        return sessaoService.atualizarSessao(id, sessaoDTO);
    }

    // --- 5. DELETE: Deleção ---
    @DELETE
    @Path("/{id}")
    public Response deletarSessao(@PathParam("id") Long id) {
        boolean deletado = sessaoService.deletarSessao(id);

        if (deletado) {
            return Response.noContent().build();
        } else {
            // Lança a exceção customizada para retornar 404
            throw new NotFoundException("Sessão não encontrada para deleção.");
        }
    }
}