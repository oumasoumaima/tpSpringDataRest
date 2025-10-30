package com.example.authentication.tp_springdatarest.repositories;

import com.example.authentication.tp_springdatarest.model.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;
@RepositoryRestResource(path = "eleves")
public interface EtudiantRepository extends JpaRepository<Etudiant, Integer> {
    public List<Etudiant> findEtudiantByNom(@Param("n") String nom);

    void deleteById(Integer id);
}
