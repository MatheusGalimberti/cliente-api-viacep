package one.digitalinnovation.lab_padroes_projeto_sprign.service;

import one.digitalinnovation.lab_padroes_projeto_sprign.model.Cliente;

import java.util.UUID;


public interface ClienteService {

    public Iterable<Cliente> buscarTodos();

    public Cliente buscarPorID(UUID id);

    public UUID inserir(Cliente cliente);

    public void atualizar(Cliente cliente, UUID id);

    public void deletarPorID(UUID id);


}
