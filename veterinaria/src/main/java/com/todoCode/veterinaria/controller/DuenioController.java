package com.todoCode.veterinaria.controller;

import com.todoCode.veterinaria.model.Duenio;
import com.todoCode.veterinaria.service.IDuenioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class DuenioController {
    @Autowired
    private IDuenioService duennioServ;

    //Endpoint para Crear un nuevo dueño
    @PostMapping ("/duenios/crear")
    public ResponseEntity<String> createDuenio(@RequestBody Duenio duenio){
        duennioServ.saveDuenio(duenio);
        return ResponseEntity.status(201).body("El dueño fue creado con exito"); //el codigo 201 se usa para created
    }

    //Enpoint para traer un dueño
    @GetMapping ("/duenios/traer")
    public ResponseEntity<Duenio> readDuenio(@RequestParam Long idDuenio){
        Duenio due = duennioServ.findDuenio(idDuenio);
        return ResponseEntity.status(200).body(due);
    }

    //Endpoint para editar un dueño
    @PutMapping("/duenios/editar")
    public ResponseEntity<Duenio> updateDuenio(@RequestBody Duenio duenio){
        Duenio due = duennioServ.editDuenio(duenio);
        if(due == null){
            return ResponseEntity.status(404).build();
        }
        return ResponseEntity.status(200).body(due);
    }

    //Endpoint para eliminar un dueño
    @DeleteMapping ("/duenios/eliminar")
    public ResponseEntity<Duenio> deleteDuenio(@RequestBody Long idDuenio){
        Duenio due = duennioServ.deleteDuenio(idDuenio);
        if (due == null){
            return ResponseEntity.status(404).build();
        }
        return ResponseEntity.status(200).body(due);
    }

}
