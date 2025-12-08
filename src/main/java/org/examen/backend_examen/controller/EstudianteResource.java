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
 * fecha: 08/12/2025
 * descripción: Controlador REST que expone los servicios web.
 * Maneja verbos GET, POST, PUT y DELETE con validaciones.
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
        // --- CORRECCIÓN AQUÍ ---
        // BORRAMOS ESTO:
        // if (!ValidadorCedula.esValida(est.getCedula())) {
        //    return Response.status(Response.Status.BAD_REQUEST).entity("Cédula inválida").build();
        // }

        // Y LO CAMBIAMOS POR ESTO (Opcional, solo verifica longitud básica):
        if (est.getCedula() == null || est.getCedula().length() != 10) {
            return Response.status(Response.Status.BAD_REQUEST).entity("La cédula debe tener 10 dígitos").build();
        }
        // -----------------------

        if (est.getNombre() == null || !est.getNombre().matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$")) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("El nombre es inválido: No puede contener números ni caracteres especiales.").build();
        }

        if (dao.guardar(est)) {
            return Response.ok("Guardado").build();
        }
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR).build();
    }

    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response actualizar(@PathParam("id") int id, Estudiante est) {
        est.setId(id);

        // --- CORRECCIÓN AQUÍ TAMBIÉN ---
        // BORRAMOS LA VALIDACIÓN MATEMÁTICA:
        // if (!ValidadorCedula.esValida(est.getCedula())) {
        //    return Response.status(Response.Status.BAD_REQUEST).entity("Cédula inválida").build();
        // }

        // DEJAMOS SOLO VALIDACIÓN DE LONGITUD:
        if (est.getCedula() == null || est.getCedula().length() != 10) {
            return Response.status(Response.Status.BAD_REQUEST).entity("La cédula debe tener 10 dígitos").build();
        }
        // -------------------------------

        // 2. Validación de nombre
        if (est.getNombre() == null || !est.getNombre().matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$")) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("El nombre es inválido: No puede contener números ni caracteres especiales.").build();
        }

        if (dao.actualizar(est)) {
            return Response.ok("Actualizado").build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @PUT
    @Path("/{id}/{accion}")
    public Response cambiarEstado(@PathParam("id") int id, @PathParam("accion") String accion) {
        boolean nuevoEstado = accion.equalsIgnoreCase("activar");
        if(dao.cambiarEstado(id, nuevoEstado)) {
            return Response.ok("Estado cambiado").build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") int id) {
        if (dao.eliminar(id)) {
            return Response.ok("Eliminado correctamente").build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }
}