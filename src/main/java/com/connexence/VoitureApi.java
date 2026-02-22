package com.connexence;

import com.fasterxml.jackson.annotation.JsonView;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.PathParam;

@Path("/api/voitures")
public class VoitureApi {
    @GET
    @Path("/{id}")
    @JsonView(Vues.Simple.class)
    @Produces(MediaType.APPLICATION_JSON)
    public Voiture getVoiture(@PathParam("id") Long id) {
        return Voiture.findById(id);
    }

    @PUT
    @Path("/{id}")
    @JsonView(Vues.Simple.class)
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Transactional
    public Voiture updateVoiture(@PathParam("id") Long id, Voiture voiture) {
        Voiture entity = Voiture.findById(id);
        if(entity == null){
            throw new NotFoundException();
        }

        entity.annee = voiture.annee;
        entity.marque = voiture.marque;
        entity.modele = voiture.modele;
        entity.prix = voiture.prix;
        return entity;
    }

    @DELETE
    @Path("/{id}")
    @JsonView(Vues.Simple.class)
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Transactional
    public void deleteVoiture(@PathParam("id") Long id) {
        boolean deleted = Voiture.deleteById(id);
        if(!deleted){
            throw new NotFoundException();
        }
    }
}
