package controller;

import model.TransacaoRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import service.TransacaoDeServico;

@RestController
@RequestMapping("/transacao")
public class TransacaoController {

    private final TransacaoDeServico service;

    public TransacaoController(TransacaoDeServico service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void criar(@RequestBody TransacaoRequest request) {
        service.processar(request);
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.OK)
    public void deletar() {
        service.limpar();
    }
}
