package ec.edu.uce.avanzada;

import java.time.LocalDate;

import ec.edu.uce.avanzada.application.HistoriaClinicaService;
import ec.edu.uce.avanzada.application.PacienteService;
import ec.edu.uce.avanzada.domain.model.HistoriaClinica;
import ec.edu.uce.avanzada.domain.model.Paciente;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication{
    @Inject
    private  PacienteService pacienteService;

    @Inject
    private HistoriaClinicaService historiaClinicaService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }


    @Override
    public int run(String... args) throws Exception {
        
        HistoriaClinica historia=this.historiaClinicaService.buscarPorId(1);
        System.out.println(historia.getTipoSangre());
        System.out.println(historia.getFechaApertura());
        
        return 0;
    }

}
