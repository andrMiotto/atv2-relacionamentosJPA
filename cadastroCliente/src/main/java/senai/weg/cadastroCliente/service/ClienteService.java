package senai.weg.cadastroCliente.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import senai.weg.cadastroCliente.dto.cliente.ClienteRequest;
import senai.weg.cadastroCliente.dto.cliente.ClienteResponse;
import senai.weg.cadastroCliente.mapper.ClienteMapper;
import senai.weg.cadastroCliente.model.Cliente;
import senai.weg.cadastroCliente.model.Pedido;
import senai.weg.cadastroCliente.repository.ClienteRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService {


    private final ClienteRepository clienteRepository;

    private final ClienteMapper clienteMapper;

    public ClienteResponse create(ClienteRequest clienteRequest) {

        Cliente cliente = clienteMapper.toEntity(clienteRequest);

        Cliente cliente1 = clienteRepository.save(cliente);


        ClienteResponse clienteResponse = clienteMapper.toDTO(cliente1);

        return clienteResponse;
    }

    public List<ClienteResponse> listAll() {

        if (clienteRepository.findAll().isEmpty()) {
            throw new RuntimeException("Nao existe nenhum cliente cadastrado");
        } else {
            List<Cliente> clientes = clienteRepository.findAll();
            List<ClienteResponse> dtos = new ArrayList<>();


            for (Cliente cliente : clientes) {
                dtos.add(clienteMapper.toDTO(cliente));
            }
            return dtos;

        }

    }

    public ClienteResponse findById(Long id) {
        if (clienteRepository.findById(id).isEmpty()) {
            throw new RuntimeException("Nao existe nenhum cliente com esse id");
        } else {
            Cliente cliente = clienteRepository.findById(id).orElseThrow();
            ClienteResponse clienteResponse = clienteMapper.toDTO(cliente);

            return clienteResponse;
        }

    }

    public ClienteResponse update(Long id, ClienteRequest clienteRequest) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Não existe nenhum cliente com este id"));
        cliente.setNome(clienteRequest.nome());

        cliente.setIdade(clienteRequest.idade());
        cliente.setCpf(clienteRequest.cpf());


        Cliente clienteSalvo = clienteRepository.save(cliente);


        return clienteMapper.toDTO(clienteSalvo);


    }

    public void delete(Long id) {

        if (clienteRepository.existsById(id)) {
            clienteRepository.deleteById(id);

        } else {
            throw new RuntimeException("Este cliente não existe");
        }

    }

}
