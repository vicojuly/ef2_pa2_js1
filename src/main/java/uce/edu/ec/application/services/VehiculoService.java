package uce.edu.ec.application.services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.application.interceptores.Auditar;
import uce.edu.ec.domain.model.Vehiculo;
import uce.edu.ec.infraestructure.repository.VehiculoRepositoryImpl;

@ApplicationScoped
@Transactional
public class VehiculoService {

    @Inject
    private VehiculoRepositoryImpl vehiculoRepository;

    @Auditar
    public void guardar(Vehiculo vehiculo){
        this.vehiculoRepository.persist(vehiculo);
    }

    @Auditar
    public Vehiculo buscarPorPlaca(String placa){
        return this.vehiculoRepository.buscarPorPlaca(placa);
    }

    public Vehiculo buscarPorId(Integer id){
        return this.vehiculoRepository.findById(id);
    }

    @Auditar
    public void eliminar(Integer id){
        Vehiculo vehiculo = this.buscarPorId(id);
        this.vehiculoRepository.delete(vehiculo);
    }

    @Auditar
    public Vehiculo actualizarPorPlaca(String placa, Vehiculo vehiculo){
        Vehiculo vehi = this.buscarPorPlaca(placa);
        if(vehi != null){
            vehi.setMarca(vehiculo.getMarca());
            vehi.setModelo(vehiculo.getModelo());
            vehi.setPlaca(vehiculo.getPlaca());
        }
        return vehi;
    }


}
