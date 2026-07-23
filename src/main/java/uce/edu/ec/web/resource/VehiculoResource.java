package uce.edu.ec.web.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import uce.edu.ec.application.services.VehiculoService;
import uce.edu.ec.domain.model.Vehiculo;

@Path("/vehiculo")
public class VehiculoResource {

    @Inject
    private VehiculoService vehiculoService;

    @Path("/guardar")
    @POST
    public void guardar(Vehiculo vehiculo){
        this.vehiculoService.guardar(vehiculo);
    }

    @Path("/buscarPorPlaca/{placa}")
    @GET
    public Vehiculo buscarPorPlaca(@PathParam("{placa}")String placa){
        return this.vehiculoService.buscarPorPlaca(placa);
    }

    @Path("/buscarPorId/{id}")
    @GET
    public Vehiculo buscarPorId(@PathParam("{id}")Integer id){
        return this.vehiculoService.buscarPorId(id);
    }

    @Path("/eliminar/{id}")
    @DELETE
    public void eliminar(@PathParam("{id}") Integer id){
        this.vehiculoService.eliminar(id);
    }

    @Path("/actualizarPorPlaca/{placa}")
    @PUT
    public Vehiculo actualizarPorPlaca(@PathParam("{placa}")String placa, Vehiculo vehiculo){
        Vehiculo vehi = this.buscarPorPlaca(placa);
        if(vehi != null){
            vehi.setMarca(vehiculo.getMarca());
            vehi.setModelo(vehiculo.getModelo());
            vehi.setPlaca(vehiculo.getPlaca());
        }
        return vehi;
    }


}
