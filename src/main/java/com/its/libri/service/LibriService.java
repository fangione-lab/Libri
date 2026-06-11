package com.its.libri.service;

import com.its.libri.entity.Libri;

import java.util.List;

public interface LibriService {
    List<Libri> getAll();

    String create(Libri libri);

    String createAvanzata(Libri libri);

    Libri getById(Integer id);

    String deledeById(Integer id);
}

