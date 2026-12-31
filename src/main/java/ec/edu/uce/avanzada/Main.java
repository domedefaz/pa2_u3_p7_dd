package ec.edu.uce.avanzada;

import ec.edu.uce.avanzada.application.EstudianteService;
import ec.edu.uce.avanzada.application.MatriculaService;
import ec.edu.uce.avanzada.domain.model.Matricula;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {
    @Inject
    private EstudianteService estudianteService;

    @Inject
    private MatriculaService matriculaService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        Matricula matricula = this.matriculaService.buscarPorId(1);
        System.out.println(matricula.getNumero());
        System.out.println(matricula.getFechaRegistro());

        return 0;
    }
}