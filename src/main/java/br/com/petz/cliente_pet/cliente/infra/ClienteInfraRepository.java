package br.com.petz.cliente_pet.cliente.infra;

import br.com.petz.cliente_pet.cliente.domain.Cliente;
import br.com.petz.cliente_pet.handler.APIException;
import br.com.petz.cliente_pet.reposytory.ClienteRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
@Log4j2
public class ClienteInfraRepository implements ClienteRepository {
    private final br.com.petz.cliente_pet.cliente.domain.infra.ClienteSpringDataJPARepository clienteSpringDataJPARepository;

    public ClienteInfraRepository(br.com.petz.cliente_pet.cliente.domain.infra.ClienteSpringDataJPARepository clienteSpringDataJPARepository) {
        this.clienteSpringDataJPARepository = clienteSpringDataJPARepository;
    }

    @Override
    public Cliente salva(Cliente cliente) {
        log.info("[inicia] ClienteInfraRepository - salva");
        try {
            clienteSpringDataJPARepository.save(cliente);
        }catch (DataIntegrityViolationException e){
            throw APIException.build(HttpStatus.BAD_REQUEST, "Existem dados duplicados" , e);
        }
        log.info("[finaliza] ClienteInfraRepository - salva");
        return cliente;
    }

    @Override
    public List<Cliente> buscaTodosClientes() {
        log.info("[inicia] ClienteInfraRepository - buscaTodosClientes");
        List<Cliente> todosClientes = clienteSpringDataJPARepository.findAll();
        log.info("[finaliza] ClienteInfraRepository - buscaTodosClientes");
        return todosClientes;
    }

    @Override
    public Cliente buscaClienteAtravesId(UUID idCliente) {
        log.info("[inicia] ClienteInfraRepository - buscaClienteAtravesId");
       Cliente cliente = clienteSpringDataJPARepository.findById(idCliente)
               .orElseThrow(() -> new RuntimeException("Cliente não encontrado!"));
        log.info("[finaliza] ClienteInfraRepository - buscaClienteAtravesId");
        return cliente;
    }
}
