package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Paciente;

public interface PacienteRepository {
    public Paciente buscarPorId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Paciente paciente);

    public void insertar(Paciente paciente);
}
