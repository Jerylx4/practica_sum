package ec.edu.uce.academico.domain.infrastructure.persistence.repository;

import java.util.Optional;

import ec.edu.uce.academico.domain.model.Estudiante;
import ec.edu.uce.academico.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class EstudianteRepositoryImpl implements EstudianteRepository{
    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Estudiante estudiante) {
        this.entityManager.persist(estudiante);
    }

    @Override
    public Optional<Estudiante> read(Integer id) {
        Estudiante a = this.entityManager.find(Estudiante.class, id);
        return Optional.ofNullable(a);
    }

    @Override
    public void update(Estudiante estudiante) {
        this.entityManager.merge(estudiante);
    }

    @Override
    public void delete(Integer id) {
        Optional<Estudiante> a = this.read(id);
        a.ifPresent(this.entityManager::remove);
    }
}
