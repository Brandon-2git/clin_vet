package com.todoCode.veterinaria.service;

import com.todoCode.veterinaria.dto.DuenioMascotaDto;
import com.todoCode.veterinaria.model.Mascota;

import java.util.List;

public interface IMascotaService {
    //Método para de alta una Mascota
    public void saveMascota(Mascota mascota);

    //Método para obtener la lista de Mascotas
    public List<Mascota> getMascotas();

    //Método para editar una mascota
    public Mascota editMascota(Mascota mascota);

    //Método para eliminar una mascota
    public Mascota deleteMascota(Long idMascota);

    //Método para buscar una mascota
    public Mascota findMascota(Long idMascota);

    //Método para filtrar por especie y raza
    public List<Mascota>  filtrarMascotas(String especie, String raza);

    //Método para obtener los datos de un dueño y sus mascotas
    public List<DuenioMascotaDto> obtenerMascotasConDuenio();
}
