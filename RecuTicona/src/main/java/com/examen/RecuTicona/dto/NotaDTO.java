package com.examen.RecuTicona.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class NotaDTO {
    private Long id;
    private Long estudianteId;
    private Long materiaId;
    private Long nota;
}
