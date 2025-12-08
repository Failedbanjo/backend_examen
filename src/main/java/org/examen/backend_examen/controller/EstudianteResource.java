package org.examen.backend_examen.controller;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.examen.backend_examen.dao.EstudianteDAO;
import org.examen.backend_examen.modelo.Estudiante;
import org.examen.backend_examen.util.ValidadorCedula;
import java.util.List;
/**
 * autor: Jair Patiño
 * fecha: 07/12/2025
 * descripción: Controlador REST que expone los servicios web.
 * Maneja verbos GET, POST, PUT.
 */
@Path("/estudiantes")
public class EstudianteResource {
    private EstudianteDAO dao = new EstudianteDAO();
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Estudiante> listar() {
        return dao.listar();
    }
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response crear(Estudiante est) {
        if (!ValidadorCedula.esValida(est.getCedula())) {
            return
                    Response.status(Response.Status.BAD_REQUEST).entity("Cédula inválida").build();
        }
        if (dao.guardar(est)) {
            return Response.ok("Guardado").build();
        }
        return
                Response.status(Response.Status.INTERNAL_SERVER_ERROR).build();
    }
    @PUT
    @Path("/{id}") // [cite: 42]
    @Consumes(MediaType.APPLICATION_JSON)
    public Response actualizar(@PathParam("id") int id,
                               Estudiante est) {
        est.setId(id);
        if (dao.actualizar(est)) return
                Response.ok("Actualizado").build();
        return
                Response.status(Response.Status.NOT_FOUND).build();
    }
    @PUT
    @Path("/{id}/{accion}") // - activar/desactivar
    public Response cambiarEstado(@PathParam("id") int id,
                                  @PathParam("accion") String accion) {
        boolean nuevoEstado =
                accion.equalsIgnoreCase("activar");
        if(dao.cambiarEstado(id, nuevoEstado)) return
                Response.ok("Estado cambiado").build();
        return
                Response.status(Response.Status.NOT_FOUND).build();
    }
}
