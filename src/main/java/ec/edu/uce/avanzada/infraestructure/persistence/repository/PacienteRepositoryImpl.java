package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Paciente;
import ec.edu.uce.avanzada.domain.repository.PacienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PacienteRepositoryImpl implements PacienteRepository {
    @Inject
    private EntityManager entityManager;

    @Override
    public Paciente buscarPorId(Integer id) {
        return this.entityManager.find(Paciente.class, id);
    }

    @Override
    public void eliminar(Integer id) {
        this.entityManager.remove(this.buscarPorId(id));
    }

    @Override
    public void actualizar(Paciente paciente) {
        this.entityManager.merge(paciente);
    }

    @Override
    public void insertar(Paciente paciente) {
        this.entityManager.persist(paciente);
    }

}
