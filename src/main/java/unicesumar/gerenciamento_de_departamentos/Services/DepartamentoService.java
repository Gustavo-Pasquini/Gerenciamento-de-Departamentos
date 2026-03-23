package unicesumar.gerenciamento_de_departamentos.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import unicesumar.gerenciamento_de_departamentos.Models.DepartamentoModel;
import unicesumar.gerenciamento_de_departamentos.Repositories.DepartamentoRepository;

import java.util.List;

@Service
public class DepartamentoService {

    @Autowired
    private DepartamentoRepository departamentoRepository;

    public DepartamentoModel criarDepartamento(DepartamentoModel pedidoModel) {
        return departamentoRepository.save(pedidoModel);
    }

    public List<DepartamentoModel> listarDepartamentos() {
        return departamentoRepository.findAll();
    }

    public DepartamentoModel listarDepartamentoPorId(Long id) {
        return departamentoRepository.findById(id).get();
    }

    public void deletarDepartamentoPorId(Long id) {
        departamentoRepository.deleteById(id);
    }
}
