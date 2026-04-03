package senai.weg.cadastroCliente.dto.pedido;

import java.sql.Date;
import java.time.LocalDate;

public record PedidoResponse(


        long id,
        LocalDate dataGeracao,
        long clienteId
) {
}
