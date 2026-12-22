package ec.edu.uce.avanzada;

import java.time.LocalDate;

import ec.edu.uce.avanzada.application.PasaporteService;
import ec.edu.uce.avanzada.application.PersonaService;
import ec.edu.uce.avanzada.domain.model.Pasaporte;
import ec.edu.uce.avanzada.domain.model.Persona;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication{
    @Inject
    private  PersonaService personaService;

    @Inject
    private PasaporteService pasaporteService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }


    @Override
    public int run(String... args) throws Exception {
        
        /*
        //insertar Persona sin pasaporte
        Persona p1=new Persona();
        p1.setCedula("0401938022");
        p1.setNombre("David");
        //this.personaService.guardar(p1);
        */

        /*
        //insertar Persona con su pasaporte
        Persona p2=new Persona();
        p2.setCedula("0401995321");
        p2.setNombre("Matias");
        //this.personaService.guardar(p2);//cometo pero tengo que generar desencadenamiento en casacada

        Pasaporte pas1=new Pasaporte();
        pas1.setFechaEmision(LocalDate.now());
        pas1.setNumero("021212212");
        pas1.setPersona(p2);
        this.pasaporteService.guardar(pas1);
        */

        /*Persona persona=this.personaService.buscarPorId(1);
        System.out.println(persona);*/

        Pasaporte pasaporte=this.pasaporteService.buscarPorId(2);
        System.out.println(pasaporte);
        
        return 0;
    }

}
