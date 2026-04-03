package senai.weg.cadastroCliente.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import senai.weg.cadastroCliente.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
