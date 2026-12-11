package ec.edu.uce.academico.domain.repository;

import java.util.Optional;

import ec.edu.uce.academico.domain.model.Estudiante;

public interface EstudianteRepository {
    public void create(Estudiante estudiante);

    public Optional<Estudiante> read(Integer id);

    public void update(Estudiante estudiante);

    public void delete(Integer id);
}
