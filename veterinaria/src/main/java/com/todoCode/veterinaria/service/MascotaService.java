package com.todoCode.veterinaria.service;

import com.todoCode.veterinaria.dto.DuenioMascotaDto;
import com.todoCode.veterinaria.model.Mascota;
import com.todoCode.veterinaria.repository.IMascotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MascotaService implements IMascotaService{
    @Autowired
    private IMascotaRepository mascotaRepo;

    @Override
    public void saveMascota(Mascota mascota) {
        mascotaRepo.save(mascota);
    }

    @Override
    public List<Mascota> getMascotas() {
        List<Mascota> listaMascotas = mascotaRepo.findAll();
        return listaMascotas;
    }

    @Override
    public Mascota editMascota(Mascota mascota) {
        if (this.findMascota(mascota.getIdMascota()) != null){
            this.saveMascota(mascota);
            return mascota;
        }
        return null;
    }

    @Override
    public Mascota deleteMascota(Long idMascota) {
        Mascota masc = mascotaRepo.findById(idMascota).orElse(null);
        if(masc != null){
            mascotaRepo.deleteById(idMascota);
            return masc;
        }
        return null;
    }

    @Override
    public Mascota findMascota(Long idMascota) {
        return mascotaRepo.findById(idMascota).orElse(null);
    }

    @Override
    public List<Mascota> filtrarMascotas(String especie, String raza) {
        List<Mascota> listaFiltrada = new ArrayList<>();

        for (Mascota m: mascotaRepo.findAll()){
            if (m.getEspecie().equalsIgnoreCase(especie) &&
                    m.getRaza().equalsIgnoreCase(raza)){
                listaFiltrada.add(m);
            }
        }
        return listaFiltrada;
    }


    @Override
    public List<DuenioMascotaDto> obtenerMascotasConDuenio() {
        List<DuenioMascotaDto> listaMascotasConDuenio= new ArrayList<>();

        for (Mascota m: mascotaRepo.findAll()){
            listaMascotasConDuenio.add(new DuenioMascotaDto(
                    m.getNombre(), m.getEspecie(), m.getRaza(),
                    m.getDuenio().getNombre(), m.getDuenio().getApellido()));
        }
        return listaMascotasConDuenio;
    }
}
