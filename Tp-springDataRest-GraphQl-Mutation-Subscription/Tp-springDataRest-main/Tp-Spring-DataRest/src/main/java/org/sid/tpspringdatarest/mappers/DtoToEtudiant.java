package org.sid.tpspringdatarest.mappers;


import org.sid.tpspringdatarest.dtos.EtudiantDTO;
import org.sid.tpspringdatarest.model.Centre;
import org.sid.tpspringdatarest.model.Etudiant;
import org.sid.tpspringdatarest.repository.CentreRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DtoToEtudiant {

    @Autowired
    CentreRepository centreRepository;

    public void toEtudiant(Etudiant et, EtudiantDTO dto){
        if(dto != null){
            BeanUtils.copyProperties(dto, et);
            Centre centre = centreRepository.findById(dto.centreId()).orElse(null);
            et.setCentre(centre);
        }
    }
}