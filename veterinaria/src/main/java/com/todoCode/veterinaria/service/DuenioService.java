package com.todoCode.veterinaria.service;

import com.todoCode.veterinaria.model.Duenio;
import com.todoCode.veterinaria.repository.IDuenioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DuenioService implements IDuenioService{

    @Autowired
    private IDuenioRepository duenioRepo;

    @Override
    public void saveDuenio(Duenio duenio) {
        duenioRepo.save(duenio);
    }

    @Override
    public List<Duenio> getDuenios() {
        List<Duenio> listaDuenios = duenioRepo.findAll();
        return listaDuenios;
    }

    @Override
    public Duenio editDuenio(Duenio duenio) {
        if (this.findDuenio(duenio.getIdDuenio()) != null){
            this.saveDuenio(duenio);
            return duenio;
        }
        return null;
    }

    @Override
    public Duenio deleteDuenio(Long idDuenio) {
        Duenio due = duenioRepo.findById(idDuenio).orElse(null);

        if (due != null){
            duenioRepo.deleteById(idDuenio);
            return due;
        }
        return null;
    }

    @Override
    public Duenio findDuenio(Long idDuenio) {
        return duenioRepo.findById(idDuenio).orElse(null);
    }
}
