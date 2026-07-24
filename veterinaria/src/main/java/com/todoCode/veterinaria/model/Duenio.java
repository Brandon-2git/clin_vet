package com.todoCode.veterinaria.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter
@Entity //convierte esta clase en una entidad de jpa (tabla de la base de datos)
public class Duenio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDuenio;
    private String dni;
    private String nombre;
    private String apellido;
    private String celular;

    //Si se elimina un dueño, tambien se eliminan sus mascotas asociadas
    @OneToMany (mappedBy = "duenio", //La relacion mapea al atributo duenio en mascota
                cascade = CascadeType.ALL, //Las operaciones del dueño se propagan a mascotas(guardar, editar, eliminar)
                orphanRemoval = true) //Si una mascota se quita del dueño, se elimina de la BD
    private List<Mascota> listaMascotas;

    public Duenio() { }

    public Duenio(Long idDuenio, String dni, String nombre, String apellido, String celular, List<Mascota> listaMascotas) {
        this.idDuenio = idDuenio;
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.celular = celular;
        this.listaMascotas = listaMascotas;
    }
}
