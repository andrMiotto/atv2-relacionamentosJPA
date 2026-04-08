package senai.weg.cadastroCliente.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import senai.weg.cadastroCliente.dto.cliente.ClienteRequest;
import senai.weg.cadastroCliente.dto.cliente.ClienteResponse;
import senai.weg.cadastroCliente.service.ClienteService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/cliente")
public class ClienteController {


    private final ClienteService clienteService;


    @PostMapping("/register")
    public ResponseEntity<ClienteResponse> create(@RequestBody ClienteRequest clienteRequest) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(clienteService.create(clienteRequest));

    }

    @GetMapping("/list")
    public ResponseEntity<List<ClienteResponse>> listAll() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(clienteService.listAll());

    }


    @GetMapping("/list/{id}")
    public ResponseEntity<ClienteResponse> listId(@PathVariable("id") Long id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(clienteService.findById(id));

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ClienteResponse> update(@PathVariable("id") long id, @RequestBody ClienteRequest clienteRequest) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(clienteService.update(id, clienteRequest));

    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ClienteResponse> delete(@PathVariable("id") Long id) {
        clienteService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }


}
