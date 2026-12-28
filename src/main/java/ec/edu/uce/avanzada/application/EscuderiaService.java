package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Escuderia;
import ec.edu.uce.avanzada.domain.repository.EscuderiaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EscuderiaService {
    @Inject
    private EscuderiaRepository escuderiaRepository;

    public Escuderia buscarPorId(Integer id) {
        return this.escuderiaRepository.buscarPorId(id);
    }

    public void eliminar(Integer id) {
        this.escuderiaRepository.eliminar(id);
    }

    public void actualizar(Escuderia escuderia) {
        this.escuderiaRepository.actualizar(escuderia);
    }

    public void insertar(Escuderia escuderia) {
        this.escuderiaRepository.insertar(escuderia);
    }
}
