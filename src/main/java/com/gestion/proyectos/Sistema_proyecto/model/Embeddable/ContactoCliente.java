package com.gestion.proyectos.Sistema_proyecto.model.Embeddable;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Embeddable
@Data
public class ContactoCliente {
    private String nombreRepresentante;
    private String emailContacto;
    private String telefono;
}
