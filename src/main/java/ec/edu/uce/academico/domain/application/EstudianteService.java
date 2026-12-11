package ec.edu.uce.academico.domain.application;

import java.util.Optional;

import ec.edu.uce.academico.domain.infrastructure.persistence.interceptor.AuditoriaOp;
import ec.edu.uce.academico.domain.model.Estudiante;
import ec.edu.uce.academico.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EstudianteService {

    @Inject
    private EstudianteRepository estudianteRepository;

    @AuditoriaOp
    public void registrar (Estudiante estudiante){
        this.estudianteRepository.create(estudiante);
    }

    public Optional<Estudiante> buscar (Integer id){
        return this.estudianteRepository.read(id);
    }

    @AuditoriaOp
    public void actualizar (Estudiante estudiante){
        this.estudianteRepository.update(estudiante);
    }

    @AuditoriaOp
    public void eliminar (Integer id){
        this.estudianteRepository.delete(id);
    }
}
