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
public class Main implements QuarkusApplication {

    @Inject
    private PersonaService personaService;

    @Inject
    private PasaporteService pasaporteService;
    
    public static void main(String[] args) {
       Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        
        //insertar persona sin pasaporte
       /*  Persona p1 = new Persona();
        p1.setCedula("1753029642");
        p1.setNombre("Domenica");
        this.personaService.guardar(p1);*/

        //insertar this.personaService

        //insertar persona con su pasaporte
        Persona p2 = new Persona();
        p2.setCedula("1753029643");
        p2.setNombre("Alejandra");
        this.personaService.guardar(p2);

        Pasaporte pas2 = new Pasaporte();
        pas2.setFechaEmision(LocalDate.now());
        pas2.setNumero("123456789");
        pas2.setPersona(p2);
        this.pasaporteService.guardar(pas2);
        return 0;
    }

}
