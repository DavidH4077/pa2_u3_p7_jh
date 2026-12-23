package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.HistoriaClinica;
import ec.edu.uce.avanzada.domain.repository.HistoriaClinicaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class HistoriaClinicaService {
    @Inject
    private HistoriaClinicaRepository historiaClinicaRepository;
    
    public HistoriaClinica buscarPorId(Integer id){
        return this.historiaClinicaRepository.buscarPorId(id);
    }

    public void eliminar(Integer id){
        this.historiaClinicaRepository.eliminar(id);
    }

    public void actualizar(HistoriaClinica historia){
        this.historiaClinicaRepository.actualizar(historia);
    }

    public void guardar(HistoriaClinica historia){
        this.historiaClinicaRepository.insertar(historia);
    }
}
