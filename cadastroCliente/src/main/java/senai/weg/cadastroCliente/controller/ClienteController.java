package senai.weg.cadastroCliente.controller;

import lombok.RequiredArgsConstructor;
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
    public ClienteResponse create(@RequestBody ClienteRequest clienteRequest) {
        return clienteService.create(clienteRequest);

    }

    @GetMapping("/list")
    public List<ClienteResponse> listAll() {
        return clienteService.listAll();

    }


    @GetMapping("/list/{id}")
    public ClienteResponse listId(@PathVariable("id") Long id) {
        return clienteService.findById(id);

    }

    @PutMapping("/update/{id}")
    public ClienteResponse update(@PathVariable("id") long id, @RequestBody ClienteRequest clienteRequest) {
        return clienteService.update(id, clienteRequest);

    }


    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable("id") Long id) {
        clienteService.delete(id);
    }


}
