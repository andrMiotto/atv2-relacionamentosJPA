package senai.weg.cadastroCliente.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import senai.weg.cadastroCliente.dto.pedido.PedidoRequest;
import senai.weg.cadastroCliente.dto.pedido.PedidoResponse;
import senai.weg.cadastroCliente.service.PedidoService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/pedido")
public class PedidoController {

    private final PedidoService pedidoService;


    @PostMapping("/register")
    public PedidoResponse create(@RequestBody PedidoRequest pedidoRequest) {
        return pedidoService.create(pedidoRequest);

    }

    @GetMapping("/list")
    public List<PedidoResponse> listAll() {
        return pedidoService.listAll();

    }


    @GetMapping("/list/{id}")
    public PedidoResponse listId(@PathVariable("id") Long id) {
        return pedidoService.findById(id);

    }

    @PutMapping("/update/{id}")
    public PedidoResponse update(@PathVariable("id") long id, @RequestBody PedidoRequest pedidoRequest) {
        return pedidoService.update(id, pedidoRequest);

    }


    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable("id") Long id) {
        pedidoService.delete(id);
    }

}
