package uce.edu.ec.infraestructure.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import uce.edu.ec.domain.model.Vehiculo;

@ApplicationScoped
@Transactional
public class VehiculoRepositoryImpl implements PanacheRepositoryBase<Vehiculo, Integer>{

    @Inject
    EntityManager em;

    public Vehiculo buscarPorPlaca(String placa){
        TypedQuery<Vehiculo> miQuery = this.em.createQuery(
        "SELECT e FROM vehiculo e WHERE e.placa = :placa", Vehiculo.class);
        miQuery.setParameter("placa", placa);
        return miQuery.getSingleResult();
    }


}
