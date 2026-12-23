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
        
        
        //insertar Paciente sin pasaporte
        Paciente pa1=new Paciente();
        pa1.setCedula("0401938022");
        pa1.setNombre("David");
        pa1.setApellido("Herrera");
        //this.pacienteService.guardar(pa1);
        
        
        
        //insertar Persona con su pasaporte
        Paciente pa2=new Paciente();
        pa2.setCedula("0401995321");
        pa2.setNombre("Matias");
        pa2.setApellido("Nuñez");
        //this.pacienteService.guardar(pa2);

        HistoriaClinica his1=new HistoriaClinica();
        his1.setTipoSangre("O+");
        his1.setFechaApertura(LocalDate.now());
        his1.setPaciente(pa2);
        //this.historiaClinicaService.guardar(his1);
        

        Paciente persona=this.pacienteService.buscarPorId(1);
        System.out.println(persona);

        HistoriaClinica historia=this.historiaClinicaService.buscarPorId(1);
        System.out.println(historia);
        
        return 0;
    }

}
