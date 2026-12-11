package ec.edu.uce;

import java.time.LocalDateTime;
import java.util.List;

import ec.edu.uce.academico.domain.application.AsignaturaService;
import ec.edu.uce.academico.domain.application.EstudianteService;
import ec.edu.uce.academico.domain.model.Asignatura;
import ec.edu.uce.academico.domain.model.Estudiante;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class App implements QuarkusApplication{

    @Inject
    private AsignaturaService asignaturaService;

    @Inject
    private EstudianteService estudianteService;

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        
        /* 
        Asignatura a1 = new Asignatura();
        a1.setCodigo("PA-201");
        a1.setNombre("Programación Avanzada II");
        a1.setNivel(5);
        a1.setNumeroCreditos(4);
        a1.setFechaCreacion(LocalDateTime.now());

        Asignatura a2 = new Asignatura();
        a2.setCodigo("BD-202");
        a2.setNombre("Bases de Datos Avanzadas");
        a2.setNivel(5);
        a2.setNumeroCreditos(4);
        a2.setFechaCreacion(LocalDateTime.now());
        
        asignaturaService.registrar(a1);
        asignaturaService.registrar(a2); 
        */


        List<Asignatura> asignaturaLista = asignaturaService.buscarPorNivel(5);
        asignaturaLista.forEach((x) -> System.out.println(x));

        List<Asignatura> asignaturaListaDos = asignaturaService.buscarPorTexto("base");
        asignaturaListaDos.forEach((x) -> System.out.println(x));

        System.out.println("Asignaturas totales: " + this.asignaturaService.contarAsignaturas());

        /* */
        Estudiante est = new Estudiante();
        est.setCedula("1723456789");
        est.setNombre("Ana Pérez");
        est.setCorreo("ana.perez@uce.edu.ec");
        System.out.println("=== [2.1] Creando estudiante ===");
        estudianteService.registrar(est);

        est.setCorreo("ana.perez.actualizado@uce.edu.ec");
        estudianteService.actualizar(est);

        estudianteService.eliminar(est.getId());
        return 0;
    }

}
