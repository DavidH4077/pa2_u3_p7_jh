package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Piloto;

public interface PilotoRepository {
    public Piloto buscarPorId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Piloto piloto);

    public void insertar(Piloto piloto);
}
