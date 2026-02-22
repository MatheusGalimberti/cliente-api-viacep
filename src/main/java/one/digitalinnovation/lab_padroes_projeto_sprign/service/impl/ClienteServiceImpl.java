package one.digitalinnovation.lab_padroes_projeto_sprign.service.impl;

import one.digitalinnovation.lab_padroes_projeto_sprign.client.ViaCepClient;
import one.digitalinnovation.lab_padroes_projeto_sprign.model.Cliente;
import one.digitalinnovation.lab_padroes_projeto_sprign.model.Endereco;
import one.digitalinnovation.lab_padroes_projeto_sprign.repository.ClienteRepository;
import one.digitalinnovation.lab_padroes_projeto_sprign.repository.EnderecoRepository;
import one.digitalinnovation.lab_padroes_projeto_sprign.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class ClienteServiceImpl implements ClienteService {

    @Autowired
    private  final ClienteRepository clienteRepository;

    @Autowired
    private final EnderecoRepository enderecoRepository;

    @Autowired
    private final ViaCepClient viaCep;

    public ClienteServiceImpl(ClienteRepository clienteRepository, EnderecoRepository enderecoRepository, ViaCepClient viaCep) {
        this.clienteRepository = clienteRepository;
        this.enderecoRepository = enderecoRepository;
        this.viaCep = viaCep;
    }

    @Override
    public Iterable<Cliente> buscarTodos() {
        return clienteRepository.findAll();
    }

    @Override
    public Cliente buscarPorID(UUID id) {
      Optional<Cliente> cliente = clienteRepository.findById(id);
      return cliente.get();
    }

    @Override
    public UUID inserir(Cliente cliente) {
        salvarClienteComCep(cliente);
        return cliente.getId();
    }


    @Override
    public void atualizar(Cliente cliente, UUID id) {
        Optional<Cliente> clienteBanco = clienteRepository.findById(id);
        if(clienteBanco.isPresent()){
            salvarClienteComCep(cliente);
        }
    }

    @Override
    public void deletarPorID(UUID id) {
        clienteRepository.deleteById(id);
    }
    private void salvarClienteComCep(Cliente cliente) {
        String cep = cliente.getEndereco().getCep();
        Endereco endereco = enderecoRepository.findById(cep).orElseGet(() -> {
            Endereco novoEndereco = viaCep.consultarCep(cep);
            enderecoRepository.save(novoEndereco);
            return novoEndereco;
        });

        cliente.setEndereco(endereco);

        clienteRepository.save(cliente);
    }
}
