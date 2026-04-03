package senai.weg.cadastroCliente.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import senai.weg.cadastroCliente.model.Pedido;

import java.util.ArrayList;
import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido,Long> {



    List<Pedido> findByIdAndDescricaoContainingIgnoreCase(Long id, String descricao);
    List<Pedido> findByClienteId(Long clienteId);
    List<Pedido> findByClienteNomeContainingIgnoreCase(String nome);



}
