package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Piloto;
import ec.edu.uce.avanzada.domain.repository.PilotoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PilotoRepositoryImpl implements PilotoRepository{
    @Inject
    private EntityManager entityManager;
    @Override
    public Piloto buscarPorId(Integer id) {
        return this.entityManager.find(Piloto.class, id);
    }

    @Override
    public void eliminar(Integer id) {
        this.entityManager.remove(id);
    }

    @Override
    public void actualizar(Piloto piloto) {
        this.entityManager.merge(piloto);
    }

    @Override
    public void insertar(Piloto piloto) {
        this.entityManager.persist(piloto);
    }

}
