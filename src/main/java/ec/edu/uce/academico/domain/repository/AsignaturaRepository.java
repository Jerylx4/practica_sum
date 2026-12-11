package ec.edu.uce.academico.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.academico.domain.model.Asignatura;

public interface AsignaturaRepository {

    public void create(Asignatura asignatura);

    public Optional<Asignatura> read(Integer id);

    public void update(Asignatura asignatura);

    public void delete(Integer id);

    public List<Asignatura> readByLevel(Integer nivel);

    public List<Asignatura> readByText(String txt);

    public Long countTotal();
}
