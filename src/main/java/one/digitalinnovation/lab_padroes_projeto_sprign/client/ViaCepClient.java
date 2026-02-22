package one.digitalinnovation.lab_padroes_projeto_sprign.client;

import one.digitalinnovation.lab_padroes_projeto_sprign.model.Endereco;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "viacep", url = "https://viacep.com.br/ws")
public interface ViaCepClient {

    @GetMapping(value = "/{cep}/json")
    Endereco consultarCep(@PathVariable("cep") String cep);
}
