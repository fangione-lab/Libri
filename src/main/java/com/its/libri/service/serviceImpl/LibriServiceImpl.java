package com.its.libri.service.serviceImpl;

import com.its.libri.entity.Libri;
import com.its.libri.service.LibriService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LibriServiceImpl implements LibriService {

    private List<Libri> libro = new ArrayList<>();
    public LibriServiceImpl() {
        Libri libri = new Libri();
        libri.setId(1);
        libri.setNome("Harry potter e la pietra filosofale");
        libri.setAutore("J.K. Rowling");
        libri.setPrezzo(9.99);
        libro.add(libri);

        Libri libri2 = new Libri();
        libri2.setId(2);
        libri2.setNome("Peter Pan");
        libri2.setAutore("James Matthew Barrie");
        libri2.setPrezzo(7.99);
        libro.add(libri2);
    }

    @Override
    public List<Libri> getAll(){
        return libro;
    }

    @Override
    public String create(Libri libri) {
        return createAvanzata(libri);
    }

    @Override
    public String createAvanzata(Libri libri){
        String msg = "";
        boolean libroTrovato = false;
        if(libri!=null){

            for (Libri libriLista : libro){
                if (libri.getId().equals(libriLista.getId())){
                    msg = "Impossibile registrare 2 Libri con lo stesso id";
                    libroTrovato = true;
                    break;
                }
            }

            if(!libroTrovato){
                if(libri.getNome()!=null && libri.getAutore()!=null && libri.getId()>0 && libri.getPrezzo()>0){
                    libro.add(libri);
                    msg = "Libro registrato con successo";

                } else {
                    msg = "Impossibile registrare libro: valorizzare tutti i campi o inserire un id > 0!";
                }
            }

        }
        return msg;



        }
        @Override

        public Libri getById(Integer id) {
        for (Libri libriLista : libro) {
            if (libriLista.getId().equals(id)) {
                return libriLista;
            }
        }
        return null;
        }

        @Override
        public String deledeById(Integer id){
        boolean libroTrovato = false;
        for(Libri libriLista : libro) {
            if (libriLista.getId() == id ){
                libroTrovato = true;
                break;
            }
        }
        if(!libroTrovato){
            return "Impossibile eliminare libro";
        }

        libro.remove(getById(id));
        return "libro eleminato con successo";

        }
    }


