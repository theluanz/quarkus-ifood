package org.example.cadastro;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;
import java.util.Optional;

@Path("/restaurantes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RestauranteResource {

    @GET
    public List<Restaurante> getRestaurantes(){
        return  Restaurante.listAll();

    }

    @POST
    @Transactional
    public Response addRestaurante(Restaurante dto){
        dto.persist();

        return Response.status(Response.Status.CREATED).build();
    }

    @PUT
    @Path("{id}")
    @Transactional
    public Response updateRestaurante(@PathParam("id") Long id, Restaurante dto){
        Optional<Restaurante> restauranteOp = Restaurante.findByIdOptional(id);

        if(restauranteOp.isEmpty()){
            throw new NotFoundException();
        }

        Restaurante restaurante = restauranteOp.get();

        restaurante.nome = dto.nome;
        restaurante.persist();
        return  Response.status(Response.Status.OK).build();
    }


    @DELETE
    @Path("{id}")
    @Transactional
    public void deleteRestaurante(@PathParam("id") Long id){
        Optional<Restaurante> restauranteOp = Restaurante.findByIdOptional(id);

       restauranteOp.ifPresentOrElse(
                Restaurante::delete, () -> { throw new NotFoundException(); }
       );
    }

}
