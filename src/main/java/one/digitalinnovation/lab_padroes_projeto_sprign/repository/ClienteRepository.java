package one.digitalinnovation.lab_padroes_projeto_sprign.repository;

import one.digitalinnovation.lab_padroes_projeto_sprign.model.Cliente;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ClienteRepository extends CrudRepository<Cliente, UUID> {

}
