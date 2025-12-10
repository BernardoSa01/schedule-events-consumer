package com.example.schedule_events_consumer.consulta;

import java.time.LocalDateTime;

public record ConsultaDTO(Long idPaciente, String nomePaciente, LocalDateTime dataHora, String especialidade) {}
