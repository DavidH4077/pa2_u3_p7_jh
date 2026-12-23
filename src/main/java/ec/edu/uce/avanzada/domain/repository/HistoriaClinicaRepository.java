package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.HistoriaClinica;

public interface HistoriaClinicaRepository {
    public HistoriaClinica buscarPorId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(HistoriaClinica historia);

    public void insertar(HistoriaClinica historia);
}
