package com.terrabovino.backend.dto.response;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class SesionActivaResponseDTO {
    private Long id;
    private Long usuarioId;
    private String ipOrigen;
    private String dispositivoNavegador;
    private LocalDateTime fechaInicioSesion;
    private LocalDateTime ultimaActividad;
    private String estadoSesion;
}
