package uce.edu.ec.application.services;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.domain.model.Ciudadano;
import uce.edu.ec.infraestructure.repository.CiudadanoRepositoryImpl;

@Transactional
@ApplicationScoped
public class CiudadanoService {

    @Inject
    private CiudadanoRepositoryImpl ciudadanoRepo;

    public void guardar(List<Ciudadano> ciudadanos){
        for (Ciudadano elem :ciudadanos) {
            this.ciudadanoRepo.persist(elem);
        }
        
    }

}
