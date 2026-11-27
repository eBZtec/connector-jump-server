package br.tec.ebz.polygon.connector.jumpserver.api.services;

import br.tec.ebz.polygon.connector.jumpserver.api.entities.JumpServerUser;
import br.tec.ebz.polygon.connector.jumpserver.api.entities.PaginatedResponse;
import br.tec.ebz.polygon.connector.jumpserver.api.entities.ResetPasswordRequest;
import br.tec.ebz.polygon.connector.jumpserver.api.entities.UserSearchParams;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Path("/api/v1/users/users/")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public interface UsersService {
    @GET
    PaginatedResponse<JumpServerUser> search(@BeanParam UserSearchParams params);

    @DELETE
    @Path("/{id}/")
    void delete(@PathParam("id") String id);

    @POST
    @Path("")
    JumpServerUser create(JumpServerUser user);

    @PUT
    @Path("/{id}/password/")
    void resetPassword(@PathParam("id") String id, ResetPasswordRequest request);

    @GET
    @Path("/{id}/")
    JumpServerUser getById(@PathParam("id") String id);

    @PUT
    @Path("/{id}/")
    JumpServerUser update(@PathParam("id") String id, JumpServerUser user);
}
