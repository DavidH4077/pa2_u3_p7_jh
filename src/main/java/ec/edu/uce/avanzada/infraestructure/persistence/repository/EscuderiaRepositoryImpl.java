package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Escuderia;
import ec.edu.uce.avanzada.domain.repository.EscuderiaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EscuderiaRepositoryImpl implements EscuderiaRepository {
    @Inject
    private EntityManager entityManager;
    @Override
    public Escuderia buscarPorId(Integer id) {
        return this.entityManager.find(Escuderia.class, id);
    }

    @Override
    public void eliminar(Integer id) {
        this.entityManager.remove(id);
    }

    @Override
    public void actualizar(Escuderia escuderia) {
        this.entityManager.merge(escuderia);
    }

    @Override
    public void insertar(Escuderia escuderia) {
        this.entityManager.persist(escuderia);
    }

}
