package senai.weg.cadastroCliente.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<PedidoResponse> create(@RequestBody PedidoRequest pedidoRequest) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(pedidoService.create(pedidoRequest));

    }

    @GetMapping("/list")
    public ResponseEntity<List<PedidoResponse>> listAll() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(pedidoService.listAll());

    }


    @GetMapping("/list/{id}")
    public ResponseEntity<PedidoResponse> listId(@PathVariable("id") Long id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(pedidoService.findById(id));

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<PedidoResponse> update(@PathVariable("id") long id, @RequestBody PedidoRequest pedidoRequest) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(pedidoService.update(id, pedidoRequest));

    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        pedidoService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
