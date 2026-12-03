package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "cartas")
public class Carta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_carta")
    private Long idCarta;

    @Column(nullable = false)
    private String pergunta;

    @Column(nullable = false)
    private String resposta;

    @Column(name = "data_criacao_carta", nullable = false)
    private LocalDateTime dataCriacaoCarta;

    @Column(name = "data_ultima_revisao")
    private LocalDateTime dataUltimaRevisao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Dificuldade dificuldade;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_baralho", nullable = false)
    private Baralho baralho;

    public Long getIdCarta() { return idCarta; }
    public void setIdCarta(Long idCarta) { this.idCarta = idCarta; }

    public String getPergunta() { return pergunta; }
    public void setPergunta(String pergunta) { this.pergunta = pergunta; }

    public String getResposta() { return resposta; }
    public void setResposta(String resposta) { this.resposta = resposta; }

    public LocalDateTime getDataCriacaoCarta() { return dataCriacaoCarta; }
    public void setDataCriacaoCarta(LocalDateTime dataCriacaoCarta) { this.dataCriacaoCarta = dataCriacaoCarta; }

    public LocalDateTime getDataUltimaRevisao() { return dataUltimaRevisao; }
    public void setDataUltimaRevisao(LocalDateTime dataUltimaRevisao) { this.dataUltimaRevisao = dataUltimaRevisao; }

    public Dificuldade getDificuldade() { return dificuldade; }
    public void setDificuldade(Dificuldade dificuldade) { this.dificuldade = dificuldade; }

    public Baralho getBaralho() { return baralho; }
    public void setBaralho(Baralho baralho) { this.baralho = baralho; }
}