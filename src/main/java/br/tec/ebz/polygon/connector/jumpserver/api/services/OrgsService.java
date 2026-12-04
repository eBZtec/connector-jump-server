package br.tec.ebz.polygon.connector.jumpserver.api.services;

import br.tec.ebz.polygon.connector.jumpserver.api.entities.JumpServerOrg;
import br.tec.ebz.polygon.connector.jumpserver.api.entities.PaginatedResponse;
import br.tec.ebz.polygon.connector.jumpserver.api.entities.SearchParams;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Path("/api/v1/orgs/orgs/")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public interface OrgsService {

    @GET
    @Path("")
    PaginatedResponse<JumpServerOrg> search(@BeanParam SearchParams params);

    @GET
    @Path("/{id}/")
    JumpServerOrg getById(@PathParam("id") String id);

    @DELETE
    @Path("/{id}/")
    void delete(@PathParam("id") String id);
}
