package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Piloto;
import ec.edu.uce.avanzada.domain.repository.PilotoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PilotoService {
    @Inject
    private PilotoRepository pilotoRepository;

    public Piloto buscarPorId(Integer id) {
        return this.pilotoRepository.buscarPorId(id);
    }

    public void eliminar(Integer id) {
        this.pilotoRepository.eliminar(id);
    }

    public void actualizar(Piloto piloto) {
        this.pilotoRepository.actualizar(piloto);
    }

    public void insertar(Piloto piloto) {
        this.pilotoRepository.insertar(piloto);
    }

}
