package senai.weg.cadastroCliente.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import senai.weg.cadastroCliente.dto.pedido.PedidoRequest;
import senai.weg.cadastroCliente.dto.pedido.PedidoResponse;
import senai.weg.cadastroCliente.mapper.PedidoMapper;
import senai.weg.cadastroCliente.model.Cliente;
import senai.weg.cadastroCliente.model.Pedido;
import senai.weg.cadastroCliente.repository.ClienteRepository;
import senai.weg.cadastroCliente.repository.PedidoRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoService {


    private final PedidoRepository pedidoRepository;
    private final PedidoMapper pedidoMapper;

    private final ClienteRepository clienteRepository;


    public PedidoResponse create(PedidoRequest pedidoRequest) {

        Cliente cliente = clienteRepository.findById(pedidoRequest.clienteId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        Pedido pedido = pedidoMapper.toEntity(pedidoRequest);
        pedido.setDataGeracao(LocalDate.now());
        pedido.setCliente(cliente);


        Pedido pedidoSalvo = pedidoRepository.save(pedido);
        return pedidoMapper.toDTO(pedidoSalvo);
    }

    public List<PedidoResponse> listAll() {

        if (pedidoRepository.findAll().isEmpty()) {
            throw new RuntimeException("Nao existe nenhum pedido cadastrado");
        } else {
            List<Pedido> pedidos = pedidoRepository.findAll();
            List<PedidoResponse> dtos = new ArrayList<>();


            for (Pedido pedido : pedidos) {
                dtos.add(pedidoMapper.toDTO(pedido));
            }
            return dtos;

        }

    }

    public PedidoResponse findById(Long id) {
        if (pedidoRepository.findById(id).isEmpty()) {
            throw new RuntimeException("Nao existe nenhum pedido com esse id");
        } else {
            Pedido pedido = pedidoRepository.findById(id).orElseThrow();
            PedidoResponse pedidoResponse = pedidoMapper.toDTO(pedido);

            return pedidoResponse;
        }

    }

    public PedidoResponse update(Long id, PedidoRequest pedidoRequest) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Não existe nenhum pedido com este id"));

        Cliente cliente = clienteRepository.findById(pedidoRequest.clienteId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        pedido.setCliente(cliente);

        Pedido pedido1 = pedidoRepository.save(pedido);
        return pedidoMapper.toDTO(pedido1);
    }

    public void delete(Long id) {

        if (pedidoRepository.existsById(id)) {
            pedidoRepository.deleteById(id);

        } else {
            throw new RuntimeException("Este pedido não existe");
        }

    }



    public List<PedidoResponse> findByClienteId(Long clienteId) {
        return pedidoRepository.findByClienteId(clienteId)
                .stream()
                .map(pedidoMapper::toDTO)
                .toList();
    }

    public List<PedidoResponse> findByClienteNome(String nome) {
        return pedidoRepository.findByClienteNomeContainingIgnoreCase(nome)
                .stream()
                .map(pedidoMapper::toDTO)
                .toList();
    }

    public List<PedidoResponse> findByIdAndDescricao(Long id, String descricao) {
        return pedidoRepository.findByIdAndDescricaoContainingIgnoreCase(id, descricao)
                .stream()
                .map(pedidoMapper::toDTO)
                .toList();
    }

}
