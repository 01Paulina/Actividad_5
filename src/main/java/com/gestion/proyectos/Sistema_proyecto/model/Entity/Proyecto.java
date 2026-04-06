package com.gestion.proyectos.Sistema_proyecto.model.Entity;

import com.gestion.proyectos.Sistema_proyecto.model.Embeddable.ContactoCliente;
import com.gestion.proyectos.Sistema_proyecto.model.Enums.EstadoProyecto;
import com.gestion.proyectos.Sistema_proyecto.model.Enums.Prioridad;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "proyectos")
@Data
@EqualsAndHashCode(callSuper = true)

public class Proyecto extends BaseEntity {

    private String nombre;
    private String descripcion;
    
    @Embedded 
    private ContactoCliente contactoCliente;

    @Enumerated(EnumType.STRING)
    private EstadoProyecto estado;

    @Enumerated(EnumType.STRING)
    private Prioridad prioridad;
}