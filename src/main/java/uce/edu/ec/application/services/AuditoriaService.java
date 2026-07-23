package uce.edu.ec.application.services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.domain.model.Auditoria;
import uce.edu.ec.infraestructure.repository.AuditoriaRepositoryImpl;

@Transactional
@ApplicationScoped
public class AuditoriaService {

    @Inject
    private AuditoriaRepositoryImpl auditoriaRepository;

      public void guardar(Auditoria auditoria){
        this.auditoriaRepository.persist(auditoria);
    }

    public Auditoria buscarPorId(Integer id){
        return this.auditoriaRepository.findById(id);
    }

}
