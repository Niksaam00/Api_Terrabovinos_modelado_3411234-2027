package com.terrabovino.backend.dto.response;
import java.math.BigDecimal;
import java.time.LocalDate;
public record PesajeResponseDTO(Long id, Long bovinoId, LocalDate fechaPesaje, BigDecimal pesoKg, BigDecimal condicionCorporal, String observaciones, BigDecimal gananciaDiariaKg) {}
