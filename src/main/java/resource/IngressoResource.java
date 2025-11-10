package resource;

import dto.IngressoRequestDTO;
import model.Ingresso;
import service.IngressoService; // Precisamos criar este serviço
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import exception.NotFoundException;

@Path("/ingressos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class IngressoResource {

    @Inject
    IngressoService ingressoService;

    // --- 1. POST: Criação (Venda de Ingresso) ---
    @POST
    public Response venderIngresso(@Valid IngressoRequestDTO dto) {
        // O serviço fará a busca, validação de assento e persistência.
        Ingresso novoIngresso = ingressoService.vender(dto);
        return Response.status(Response.Status.CREATED).entity(novoIngresso).build();
    }

    // --- 2. GET: Listar Todos (Opcional: Adicionar Paginação) ---
    @GET
    public List<Ingresso> listarTodos() {
        return ingressoService.listarTodos();
    }

    // --- 3. GET: Buscar por ID ---
    @GET
    @Path("/{id}")
    public Ingresso buscarPorId(@PathParam("id") Long id) {
        return ingressoService.buscarPorId(id)
                .orElseThrow(() -> new NotFoundException("Ingresso não encontrado com ID: " + id));
    }

    // --- 4. PUT: Marcar como Utilizado (Exemplo de atualização) ---
    @PUT
    @Path("/{id}/utilizar")
    public Ingresso marcarComoUtilizado(@PathParam("id") Long id) {
        return ingressoService.marcarUtilizado(id);
    }

    // --- 5. DELETE: Cancelamento (Deve ser implementado no Service) ---
    @DELETE
    @Path("/{id}")
    public Response cancelarIngresso(@PathParam("id") Long id) {
        boolean cancelado = ingressoService.cancelar(id);
        if (cancelado) {
            return Response.noContent().build();
        }
        throw new NotFoundException("Ingresso não encontrado para cancelamento.");
    }
}