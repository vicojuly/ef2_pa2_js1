package uce.edu.ec.infraestructure.repository;


import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import uce.edu.ec.domain.model.Ciudadano;

@Transactional
@ApplicationScoped
public class CiudadanoRepositoryImpl implements PanacheRepositoryBase<Ciudadano, Integer>{

}

