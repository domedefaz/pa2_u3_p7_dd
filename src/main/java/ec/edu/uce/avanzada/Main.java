package ec.edu.uce.avanzada;

import java.time.LocalDate;

import ec.edu.uce.avanzada.application.EstudianteService;
import ec.edu.uce.avanzada.application.MatriculaService;
import ec.edu.uce.avanzada.domain.model.Estudiante;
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

        /*
         * //insertar Estudiante sin matricula
         * Estudiante e1 = new Estudiante();
         * e1.setCodigo("EST-001");
         * e1.setNombre("Domenica");
         * //this.estudianteService.guardar(e1);
         */

        
          //insertar Estudiante con su matricula en cascada
          Estudiante e2 = new Estudiante();
          e2.setCodigo("EST-002");
          e2.setNombre("Alejandra");
        
          Matricula m1 = new Matricula();
          m1.setFechaRegistro(LocalDate.now());
          m1.setNumero("MAT-2026-001");
          m1.setEstudiante(e2);
          this.matriculaService.guardar(m1);
         

        /*
         * Estudiante estudiante = this.estudianteService.buscarPorId(1);
         * System.out.println(estudiante);
         */

        Matricula matricula = this.matriculaService.buscarPorId(1);
        System.out.println(matricula);

        return 0;
    }
}