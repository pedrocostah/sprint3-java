package br.com.fiap.model;

import java.time.LocalDateTime;

public class Consulta {
    private Long id;
    private Long pacienteId;
    private LocalDateTime dataHora;
    private String especialidade;
    private String link;
    private ConsultaStatus status;

    public Consulta() {}
    public Consulta(Long id, Long pacienteId, LocalDateTime dataHora, String especialidade, String link, ConsultaStatus status) {
        this.id = id; this.pacienteId = pacienteId; this.dataHora = dataHora; this.especialidade = especialidade; this.link = link; this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getPacienteId() { return pacienteId; }
    public void setPacienteId(Long pacienteId) { this.pacienteId = pacienteId; }
    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }
    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }
    public String getLink() { return link; }
    public void setLink(String link) { this.link = link; }
    public ConsultaStatus getStatus() { return status; }
    public void setStatus(ConsultaStatus status) { this.status = status; }

    @Override public String toString() {
        return "Consulta{id=" + id + ", dataHora=" + dataHora + ", especialidade='" + especialidade + "', status=" + status + "}";
    }
}

