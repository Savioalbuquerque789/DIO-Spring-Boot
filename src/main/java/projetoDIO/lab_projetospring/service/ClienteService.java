package projetoDIO.lab_projetospring.service;

import org.springframework.stereotype.Service;
import projetoDIO.lab_projetospring.model.Cliente;

public interface ClienteService {
    Iterable<Cliente> buscarTodos();
    Cliente buscarPorId(Long id);
    void inserir(Cliente cliente);
    void atualizar(Long id, Cliente cliente);
    void deletar(Long id);
}
