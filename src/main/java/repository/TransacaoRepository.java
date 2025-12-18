package repository;

import model.TransacaoRequest;

import java.util.ArrayList;
import java.util.List;

public class TransacaoRepository {

    private final List<TransacaoRequest> transacoes = new ArrayList<>();

    public void save(TransacaoRequest transacao) {
        transacoes.add(transacao);
    }
    public List<TransacaoRequest> listarTodas(){
        return transacoes;
    }
    public void limpar(){
        transacoes.clear();
    }
}
