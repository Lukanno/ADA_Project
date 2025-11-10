package resource;

import dto.ClienteRequestDTO;
import model.Cliente;
import service.ClienteService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import exception.NotFoundException;
import java.util.List;

@Path("/clientes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ClienteResource {

    @Inject
    ClienteService clienteService;

    // --- 1. POST: Criar Cliente ---
    @POST
    public Response criarCliente(@Valid ClienteRequestDTO clienteDTO) {
        // O Service lida com o mapeamento e persistência
        Cliente novoCliente = clienteService.criar(clienteDTO);

        // Retorna 201 Created
        return Response.status(Response.Status.CREATED).entity(novoCliente).build();
    }

    // --- 2. GET: Buscar por CPF ---
    @GET
    @Path("/{cpf}")
    public Cliente buscarPorCpf(@PathParam("cpf") String cpf) {
        return clienteService.buscarClientePorCpf(cpf)
                .orElseThrow(() -> new NotFoundException("Cliente não encontrado com CPF: " + cpf));
    }

    // --- 3. GET: Listar Todos ---
    @GET
    public List<Cliente> listarTodos() {
        return clienteService.listarTodos();
    }


    @DELETE
    @Path("/{id}")
    public Response excluirCliente(@PathParam("id") Long id) {

        boolean excluido = clienteService.excluirCliente(id);

        if (excluido) {
            // Se a exclusão for bem-sucedida, retorna Status 204 No Content
            return Response.noContent().build();
        }

        // Se a exclusão não retornar true (o cliente não foi encontrado), lançamos a exceção 404
        throw new NotFoundException("Cliente não encontrado com ID: " + id);
    }

    @DELETE
    @Path("/cpf/{cpf}") // Rota com um prefixo diferente da rota por ID
    public Response excluirClientePorCpf(@PathParam("cpf") String cpf) {

        boolean excluido = clienteService.excluirClientePorCpf(cpf);

        if (excluido) {
            // Se a exclusão for bem-sucedida, retorna Status 204 No Content
            return Response.noContent().build();
        }

        // Se não for encontrado/excluído, lança a exceção 404
        throw new NotFoundException("Cliente não encontrado com CPF: " + cpf);
    }
}