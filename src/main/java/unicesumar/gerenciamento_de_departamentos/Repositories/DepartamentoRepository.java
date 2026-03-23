package unicesumar.gerenciamento_de_departamentos.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import unicesumar.gerenciamento_de_departamentos.Models.DepartamentoModel;

public interface DepartamentoRepository extends JpaRepository<DepartamentoModel, Long> {
}
