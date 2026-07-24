package com.todoCode.veterinaria.controller;

import com.todoCode.veterinaria.dto.DuenioMascotaDto;
import com.todoCode.veterinaria.model.Mascota;
import com.todoCode.veterinaria.service.IMascotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MascotaController {

    @Autowired
    private IMascotaService mascotaServ;

    //Endpoint para crear una mascota
    @PostMapping ("/mascotas/crear")
    public ResponseEntity<String> createMascota(@RequestBody Mascota mascota){
        mascotaServ.saveMascota(mascota);
        return ResponseEntity.status(201).body("La mascota fue creada con exito");
    }

    //Endpoint para obtener una mascota
    @GetMapping ("/mascotas/traer")
    public ResponseEntity<Mascota> readMascota(@RequestParam Long idMascota){
        Mascota mas = mascotaServ.findMascota(idMascota);
        return ResponseEntity.status(200).body(mas);
    }

    //Endpoint pra editar una mascota
    @PutMapping ("/mascotas/editar")
    public ResponseEntity<Mascota> editMascota(@RequestBody Mascota mascota){
        Mascota mas = mascotaServ.editMascota(mascota);
        if (mas == null){
            return ResponseEntity.status(404).build();
        }
        return ResponseEntity.status(200).body(mas);
    }

    //Endpoint para eliminar una mascota
    @DeleteMapping("/mascotas/eliminar")
    public ResponseEntity<Mascota> deleteMascota(@RequestParam Long idMascota){
        Mascota mas = mascotaServ.deleteMascota(idMascota);
        if (mas == null){
            return ResponseEntity.status(404).build();
        }
        return ResponseEntity.status(200).body(mas);
    }

    //Endpoint para filtrar por especie y su raza
    @GetMapping("/mascotas/obtener/lista_filtrada")
    public ResponseEntity<List<Mascota>> mascotaFiltrada(@RequestParam String especie,
                                                   @RequestParam String raza){
        List<Mascota> masFiltrada = mascotaServ.filtrarMascotas(especie, raza);
        return  ResponseEntity.status(200).body(masFiltrada);
    }

    //Endpoint para obtner el listado de la mascota y su dueño
    @GetMapping("/mascotas/obtener/lista")
    public ResponseEntity<List<DuenioMascotaDto>> listaMascotas(){
        List<DuenioMascotaDto> listaMascotas = mascotaServ.obtenerMascotasConDuenio();
        return ResponseEntity.status(200).body(listaMascotas);
    }


}
