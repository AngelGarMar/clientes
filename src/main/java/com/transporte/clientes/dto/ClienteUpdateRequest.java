package com.transporte.clientes.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.io.Serializable;

@Data
public class ClienteUpdateRequest implements Serializable {
    @NotBlank(message = "El campo nombre no puede ser vacío.")
    @Size(min = 1, max = 20)
    private String nombre;
    @Size(min = 0, max = 20)
    private String apaterno;
    @Size(min = 0, max = 20)
    private String amaterno;
    @NotNull(message = "El campo edad no puede ser vacío.")
    @Min(value = 1, message = "La edad mínima permitida es 1")
    private Integer edad;
    // Obligatorio: la columna `celular` es NOT NULL varchar(10) y la entidad exige 10 caracteres.
    @NotBlank(message = "El campo celular no puede ser vacío.")
    @Pattern(regexp = "^\\d{10}$", message = "El campo celular debe tener exactamente 10 números.")
    private String celular;
}
