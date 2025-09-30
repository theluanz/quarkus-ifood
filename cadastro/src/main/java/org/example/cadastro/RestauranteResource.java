package org.example.cadastro;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import org.eclipse.microprofile.openapi.annotations.tags.Tags;

import java.util.List;
import java.util.Optional;

@Path("/restaurantes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name="restaurante")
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


    // PRATOS RESOURCE


    @GET
    @Path("{idRestaurante}/pratos")
    @Tag(name="prato")
    public List<Prato> getPratos(@PathParam("idRestaurante") Long idRestaurante){
        Optional<Restaurante>  restauranteOp = Restaurante.findByIdOptional(idRestaurante);

        if(restauranteOp.isEmpty()){
            throw new NotFoundException("Restaurante não encontrado");
        }


        return  Prato.list("restaurante", restauranteOp.get());

    }

    @POST
    @Path("{idRestaurante}/pratos")
    @Transactional
    @Tag(name="prato")
    public Response addPrato(@PathParam("idRestaurante") Long idRestaurante, Prato dto){
        Optional<Restaurante>  restauranteOp = Restaurante.findByIdOptional(idRestaurante);

        if(restauranteOp.isEmpty()){
            throw new NotFoundException("Restaurante não encontrado");

        }

        Prato prato = new Prato();
        prato.nome = dto.nome;
        prato.descricao = dto.descricao;
        prato.preco = dto.preco;
        prato.restaurante = restauranteOp.get();
        prato.persist();

        return Response.status(Response.Status.CREATED).build();
    }

    @PUT
    @Path("{idRestaurante}/pratos/{id}")
    @Transactional
    @Tag(name="prato")
    public Response updatePrato(@PathParam("idRestaurante") Long idRestaurante, @PathParam("id") Long id, Prato dto){
        Optional<Restaurante>  restauranteOp = Restaurante.findByIdOptional(idRestaurante);

        if(restauranteOp.isEmpty()){
            throw new NotFoundException("Restaurante não encontrado");

        }


        Optional<Prato> pratoOp = Prato.findByIdOptional(id);

        if(pratoOp.isEmpty()){
            throw new NotFoundException("Prato não encontrado");        }

        Prato prato = pratoOp.get();

        prato.preco = dto.preco;

        prato.persist();
        return  Response.status(Response.Status.OK).build();
    }


    @DELETE
    @Path("{idRestaurante}/pratos/{id}")
    @Transactional
    @Tag(name="prato")
    public void deletePrato(@PathParam("idRestaurante") Long idRestaurante,@PathParam("id") Long id){
        Optional<Restaurante>  restauranteOp = Restaurante.findByIdOptional(idRestaurante);

        if(restauranteOp.isEmpty()){
            throw new NotFoundException("Restaurante não encontrado");
        }

        Optional<Prato> pratoOp = Prato.findByIdOptional(id);

        if(pratoOp.isEmpty()){
            throw new NotFoundException("Prato não encontrado");
        }

        pratoOp.ifPresentOrElse(
                Prato::delete, () -> { throw new NotFoundException(); }
        );
    }

}
