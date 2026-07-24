package com.todoCode.veterinaria.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@Entity //porque se una entidad en la base de datos
public class Mascota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMascota;
    private String nombre;
    private String apellido;
    private String especie;
    private String raza;
    private String color;

    @ManyToOne
    @JoinColumn(name = "idDuenio") //defina el fk en la tabla de mascota con el iddueño
    @JsonBackReference //Evita recursion infinita al convertir a JSON (Mascota -> duenio -> mascota...)
    private Duenio duenio;

    public Mascota(){ }

    public Mascota(Long idMascota, String nombre,String apellido, String especie, String raza, String color, Duenio duenio) {
        this.idMascota = idMascota;
        this.nombre = nombre;
        this.apellido = apellido;
        this.especie = especie;
        this.raza = raza;
        this.color = color;
        this.duenio = duenio;
    }
}
