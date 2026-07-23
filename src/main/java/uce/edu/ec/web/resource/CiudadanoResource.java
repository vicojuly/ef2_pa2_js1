package uce.edu.ec.web.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import uce.edu.ec.application.services.ProcesadorCiudadanoService;


@Path("/ciudadano")
public class CiudadanoResource {

    @Inject
    ProcesadorCiudadanoService ciudadanoService;

    @Path("/guardar/{path}")
    @POST
    public String guardar(@PathParam("/path")String path) throws Exception{
        this.ciudadanoService.procesar(path);
        return "Se ha guardado correctamente";
    }

}
