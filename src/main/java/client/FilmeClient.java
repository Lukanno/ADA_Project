package client;

import dto.client.FilmeDTO;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;


// O @RegisterRestClient indica que esta é uma interface para uma API externa.
// O "configKey" aponta para as configurações no application.properties.
@RegisterRestClient(configKey = "api-filmes")
@Path("/filmes")
@Produces(MediaType.APPLICATION_JSON)
public interface FilmeClient {

    // Método para buscar um filme pelo ID.
    @GET
    @Path("/{id}")
    FilmeDTO buscarFilme(@PathParam("id") Long id);
}