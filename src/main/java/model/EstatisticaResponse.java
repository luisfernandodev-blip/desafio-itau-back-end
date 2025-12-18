package br.com.desafioitau.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EstatisticaResponse {

    private long count;
    private double sum;
    private double avg;
    private double min;
    private double max;

}