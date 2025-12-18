package service;

import br.com.desafioitau.model.EstatisticaResponse;
import model.TransacaoRequest;
import repository.TransacaoRepository;

import java.time.OffsetDateTime;
import java.util.DoubleSummaryStatistics;

public class EstatisticaService {

    private final TransacaoRepository repository;

    public EstatisticaService(TransacaoRepository repository) {
        this.repository = repository;
    }

    public EstatisticaResponse calcular() {

        OffsetDateTime agora = OffsetDateTime.now();
        OffsetDateTime limite = agora.minusSeconds(60);

        DoubleSummaryStatistics stats = repository.listarTodas()
                .stream()
                .filter(t -> t.getDataHora().isAfter(limite))
                .mapToDouble(TransacaoRequest::getValor)
                .summaryStatistics();

        EstatisticaResponse response = new EstatisticaResponse();

        if (stats.getCount() == 0) {
            return response;
        }

        response.setCount(stats.getCount());
        response.setSum(stats.getSum());
        response.setAvg(stats.getAverage());
        response.setMin(stats.getMin());
        response.setMax(stats.getMax());

        return response;
    }
}
