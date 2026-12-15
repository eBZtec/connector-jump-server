package br.tec.ebz.polygon.connector.jumpserver.api.services;

import br.tec.ebz.polygon.connector.jumpserver.api.entities.NameSearchParams;
import br.tec.ebz.polygon.connector.jumpserver.api.entities.JumpServerUserGroup;
import br.tec.ebz.polygon.connector.jumpserver.api.entities.PaginatedResponse;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Path("/api/v1/users/groups/")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public interface GroupsService {

    @GET
    @Path("")
    PaginatedResponse<JumpServerUserGroup> search(@BeanParam NameSearchParams params);

    @GET
    @Path("/{id}/")
    JumpServerUserGroup get(@PathParam("id") String id);

    @DELETE
    @Path("/{id}/")
    void delete(@PathParam("id") String id);

    @POST
    @Path("")
    JumpServerUserGroup create(JumpServerUserGroup userGroup);

    @PUT
    @Path("/{id}/")
    JumpServerUserGroup update(JumpServerUserGroup userGroup);

}
