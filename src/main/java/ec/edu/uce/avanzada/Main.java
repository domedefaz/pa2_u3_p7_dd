package ec.edu.uce.avanzada;

import ec.edu.uce.avanzada.application.PasaporteService;
import ec.edu.uce.avanzada.application.PersonaService;
import ec.edu.uce.avanzada.domain.model.Pasaporte;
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

    @Override
    public int run(String... args) throws Exception {

        Pasaporte pasaporte = this.pasaporteService.buscarPorId(2);
        System.out.println(pasaporte.getFechaEmision());
        System.out.println(pasaporte.getNumero());

        return 0;
    }

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

}