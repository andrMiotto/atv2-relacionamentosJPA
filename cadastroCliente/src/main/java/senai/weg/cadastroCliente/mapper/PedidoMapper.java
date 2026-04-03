package senai.weg.cadastroCliente.mapper;

import org.springframework.stereotype.Component;
import senai.weg.cadastroCliente.dto.pedido.PedidoRequest;
import senai.weg.cadastroCliente.dto.pedido.PedidoResponse;
import senai.weg.cadastroCliente.model.Pedido;

@Component
public class PedidoMapper {


    public Pedido toEntity(PedidoRequest pedidoRequest){
        return new Pedido();
    }

    public PedidoResponse toDTO(Pedido pedido){
        return new PedidoResponse(pedido.getId(), pedido.getDataGeracao(),pedido.getCliente().getId());
    }

}
