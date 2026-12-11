package ec.edu.uce.academico.domain.infrastructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.academico.domain.model.Asignatura;
import ec.edu.uce.academico.domain.repository.AsignaturaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class AsignaturaRepositoryImpl implements AsignaturaRepository{

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Asignatura asignatura) {
        this.entityManager.persist(asignatura);
    }

    @Override
    public Optional<Asignatura> read(Integer id) {
        Asignatura a = this.entityManager.find(Asignatura.class, id);
        return Optional.ofNullable(a);
    }

    @Override
    public void update(Asignatura asignatura) {
        this.entityManager.merge(asignatura);
    }

    @Override
    public void delete(Integer id) {
        Optional<Asignatura> a = this.read(id);
        a.ifPresent(this.entityManager::remove);
    }

    @Override
    public List<Asignatura> readByLevel(Integer nivel) {

        TypedQuery<Asignatura> query = this.entityManager
            .createQuery("SELECT a from Asignatura a WHERE a.nivel = :nivel", Asignatura.class)
            .setParameter("nivel", nivel);

        return query.getResultList();
    }

    @Override
    public List<Asignatura> readByText(String txt) {
        
        Query query = this.entityManager
            .createNativeQuery("SELECT * FROM asignaturas a WHERE LOWER(a.asgn_nombre) LIKE LOWER(:txt)", Asignatura.class)
            .setParameter("txt","%" + txt + "%");
        
        return query.getResultList();
    }

    @Override
    public Long countTotal() {
        TypedQuery<Long> query = this.entityManager
            .createQuery("SELECT COUNT(a) FROM Asignatura a", Long.class);
        return query.getSingleResult();
    }

    

    

}
