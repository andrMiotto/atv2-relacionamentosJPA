package senai.weg.cadastroCliente.mapper;

import jakarta.persistence.Column;
import org.springframework.stereotype.Component;
import senai.weg.cadastroCliente.dto.cliente.ClienteRequest;
import senai.weg.cadastroCliente.dto.cliente.ClienteResponse;
import senai.weg.cadastroCliente.model.Cliente;

@Component
public class ClienteMapper {


    public Cliente toEntity(ClienteRequest clienteRequest){
        return new Cliente(clienteRequest.nome(),clienteRequest.idade(),clienteRequest.cpf());
    }

    public ClienteResponse toDTO(Cliente cliente){
        return new ClienteResponse(cliente.getId(), cliente.getNome(),cliente.getIdade(), cliente.getCpf());
    }
}
