package br.com.finrecon.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Transacao {

    @Id
    private Long id;

    private String tipo; // EX: "DEBITO", "CREDITO"
    private String data;
    private double valor;
    private String cpf;
    private String descricao;
    private String categoria;
    private String statusConciliacao;

}

