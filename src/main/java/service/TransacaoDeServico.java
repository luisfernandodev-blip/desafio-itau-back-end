package service;

import exception.UnprocessableEntityException;
import model.TransacaoRequest;
import repository.TransacaoRepository;

import java.time.OffsetDateTime;

public class TransacaoDeServico {

    private final TransacaoRepository repository;

    public TransacaoDeServico(TransacaoRepository repository) {
        this.repository = repository;
    }

    public void processar(TransacaoRequest transacao) {

        if (transacao.getValor() == null || transacao.getDataHora() == null) {
            throw new IllegalArgumentException();
        }

        if (transacao.getValor() < 0) {
            throw new UnprocessableEntityException();
        }

        if (transacao.getDataHora().isAfter(OffsetDateTime.now())) {
            throw new UnprocessableEntityException();
        }

        repository.save(transacao);
    }

    public void limpar() {
        repository.limpar();
    }
}