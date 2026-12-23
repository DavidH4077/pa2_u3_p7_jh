package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Paciente;
import ec.edu.uce.avanzada.domain.repository.PacienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PacienteService {
    @Inject
    private PacienteRepository pacienteRepository;

    public Paciente buscarPorId(Integer id){
        return this.pacienteRepository.buscarPorId(id);
    }

    public void eliminar(Integer id){
        this.pacienteRepository.eliminar(id);
    }

    public void actualizar(Paciente paciente){
        this.pacienteRepository.actualizar(paciente);
    }

    public void guardar(Paciente paciente){
        this.pacienteRepository.insertar(paciente);
    }
}
