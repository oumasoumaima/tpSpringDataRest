package com.example.authentication.appwebclient.controllers;

import com.example.authentication.appwebclient.services.EtudiantWebClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
@RestController
public class WebClientController {
    @Autowired
    EtudiantWebClient etudiantWebClient;
    @GetMapping("/all")
    public Map getEtudiants(){
        return etudiantWebClient.getEtudiants();
    }
    @GetMapping("/supp/{p}")
    public String suppEtudiant(@PathVariable("p") Integer id){
        return etudiantWebClient.deleteEtudiant(id);
    }

    //................................
}