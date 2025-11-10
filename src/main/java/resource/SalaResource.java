package resource;

import dto.SalaRequestDTO;
import model.Sala;
import service.SalaService;

import jakarta.inject.Inject;
import jakarta.validation.Valid; // Necessário para a validação do DTO
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/salas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SalaResource {

    @Inject
    SalaService salaService;

    // POST /salas (Método para Criar Salas)
    @POST
    public Response criarSala(@Valid SalaRequestDTO salaDTO) {
        Sala novaSala = salaService.criarSala(salaDTO);
        // Retorna 201 Created
        return Response.status(Response.Status.CREATED).entity(novaSala).build();
    }

    // GET /salas/{id} (Para verificar se a sala existe)
    @GET
    @Path("/{id}")
    public Sala buscarSalaPorId(@PathParam("id") Long id) {
        return salaService.buscarSalaPorId(id);
    }

    @GET
    public Response listarSalas() {
        List<Sala> salas = salaService.listarTodasSalas();

        // Retorna 200 OK com a lista de salas
        return Response.ok(salas).build();
    }

    // ... Implementar GET para listagem, PUT e DELETE para CRUD completo
}