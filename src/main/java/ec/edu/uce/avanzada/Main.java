package ec.edu.uce.avanzada;

import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.avanzada.application.CarreraService;
import ec.edu.uce.avanzada.application.FacultadService;
import ec.edu.uce.avanzada.application.MateriaService;
import ec.edu.uce.avanzada.application.UniversidadService;
import ec.edu.uce.avanzada.domain.model.Carrera;
import ec.edu.uce.avanzada.domain.model.Facultad;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {
    @Inject
    private UniversidadService universidadService;

    @Inject
    private MateriaService materiaService;

    @Inject
    private FacultadService facultadService;

    @Inject
    private CarreraService carreraService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        Facultad f1 = new Facultad();
        f1.setCodigo("FICA");
        f1.setNombre("Facultad de Ingenieria y Ciencias Aplicadas");

        Carrera c1 = new Carrera();
        c1.setNombre("Computacion");
        c1.setDuracion(9);
        c1.setFacultad(f1);

        Carrera c2 = new Carrera();
        c2.setNombre("Sistemas de Informacion");
        c2.setDuracion(9);
        c2.setFacultad(f1);

        Carrera c3 = new Carrera();
        c3.setNombre("Ingenieria Civil");
        c3.setDuracion(10);
        c3.setFacultad(f1);

        List<Carrera> carreras = new ArrayList<>();
        carreras.add(c1);
        carreras.add(c2);
        carreras.add(c3);
        f1.setCarreras(carreras);

        this.facultadService.guardar(f1);

        Facultad facultad = this.facultadService.buscarPorId(f1.getId());
        System.out.println(facultad);

        return 0;
    }

}