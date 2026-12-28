package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Escuderia;

public interface EscuderiaRepository {
    public Escuderia buscarPorId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Escuderia escuderia);

    public void insertar(Escuderia escuderia);

}
