package com.its.libri.controller;

import com.its.libri.entity.Libri;
import com.its.libri.service.LibriService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/Libri")
public class LibriController {

    @Autowired
    private LibriService libriService;


    @GetMapping("/elenco")
    public List<Libri> getAll() {
        return libriService.getAll();
    }

    @PostMapping("/salva-libro")
    public String create(@RequestBody Libri libri) {
        return libriService.create(libri);
    }

    @PostMapping("/salva-libro-avanzato")
    public String createAvanzata(@RequestBody Libri libri) {
        return libriService.createAvanzata(libri);
    }

    @GetMapping("/cerca-libro/{id}")
    public Libri getById(@PathVariable Integer id){
        return libriService.getById(id);
    }
    @GetMapping("/cancella-libro/{id}")
    public Libri deleteById(@PathVariable Integer id){
        return libriService.getById(id);
    }
}

