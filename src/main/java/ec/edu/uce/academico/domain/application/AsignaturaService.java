package ec.edu.uce.academico.domain.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.academico.domain.model.Asignatura;
import ec.edu.uce.academico.domain.repository.AsignaturaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class AsignaturaService {

    @Inject
    private AsignaturaRepository asignaturaRepository;

    public void registrar (Asignatura asignatura){
        this.asignaturaRepository.create(asignatura);
    }

    public Optional<Asignatura> buscar (Integer id){
        return this.asignaturaRepository.read(id);
    }

    public void actualizar (Asignatura asignatura){
        this.asignaturaRepository.update(asignatura);
    }

    public void eliminar (Integer id){
        this.asignaturaRepository.delete(id);
    }

    public List<Asignatura> buscarPorNivel(Integer nivel){
        return this.asignaturaRepository.readByLevel(nivel);
    }

    public List<Asignatura> buscarPorTexto(String txt){
        return this.asignaturaRepository.readByText(txt);
    }

    public Long contarAsignaturas(){
        return this.asignaturaRepository.countTotal();
    }
}
