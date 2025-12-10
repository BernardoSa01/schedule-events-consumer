package com.example.schedule_events_consumer.consulta;

import java.time.LocalDateTime;

public record ConsultaDTO(Long idPaciente, LocalDateTime dataHora, String especialidade) {}
