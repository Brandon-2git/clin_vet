package com.todoCode.veterinaria.service;

import com.todoCode.veterinaria.dto.DuenioMascotaDto;
import com.todoCode.veterinaria.model.Duenio;

import java.util.List;

public interface IDuenioService {
    //Método para de alta un dueño
    public void saveDuenio(Duenio duenio);

    //Método para obtener la lista de dueños
    public List<Duenio> getDuenios();

    //Método para editar un dueño
    public Duenio editDuenio(Duenio uenio);

    //Método para eliminar un dueño
    public Duenio deleteDuenio(Long idDuenio);

    //Método para buscar un duenio por su id
    public Duenio findDuenio(Long idDuenio);

}
