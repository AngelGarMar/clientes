package com.transporte.clientes.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.util.List;

@Entity
@Table(name = "clientes")
@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotBlank
    @Size(min = 1, max = 20)
    private String nombre;
    @Size(min = 0, max = 20)
    private String apaterno;
    @Size(min = 0, max = 20)
    private String amaterno;
    @NotNull
    private Integer edad;
    @NotBlank
    @Size(min = 10, max = 10)
    private String celular;
    @Size(min = 0, max = 20)
    private String tarjeta;
    @Size(min = 0, max = 45)
    private String insen;
    @Size(min = 0, max = 100) // igual que la columna varchar(100)
    private String foto;
    private Timestamp creado;
    private Timestamp actualizado;
    private int estatus;
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Puntos> puntos;
}
