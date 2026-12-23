package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.HistoriaClinica;
import ec.edu.uce.avanzada.domain.repository.HistoriaClinicaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class HistoriaClinicaRepositoryImpl implements HistoriaClinicaRepository {
    @Inject
    private EntityManager entityManager;
    
    @Override
    public HistoriaClinica buscarPorId(Integer id) {
        return this.entityManager.find(HistoriaClinica.class, id);
    }

    @Override
    public void eliminar(Integer id) {
        this.entityManager.refresh(this.buscarPorId(id));
    }

    @Override
    public void actualizar(HistoriaClinica historia) {
        this.entityManager.merge(historia);
    }

    @Override
    public void insertar(HistoriaClinica historia) {
        this.entityManager.persist(historia);
    }

}
