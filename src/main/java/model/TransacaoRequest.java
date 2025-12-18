package model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

import java.time.OffsetDateTime;

@Setter
@Getter
@AllArgsConstructor

public class TransacaoRequest {


    private Double valor;
    private OffsetDateTime dataHora;

}
