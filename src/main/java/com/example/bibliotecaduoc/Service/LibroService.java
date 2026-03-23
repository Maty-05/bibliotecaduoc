package com.example.bibliotecaduoc.Service;

import com.example.bibliotecaduoc.Model.Libro;
import com.example.bibliotecaduoc.Repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroService {
    @Autowired
    private LibroRepository libroRepository;

    public List<Libro> obtenerLibros() {
        return libroRepository.obtenerLibros();
    }

    public Libro obtenerPorId(int id) {
        return libroRepository.buscarPorId(id);
    }

    public List<Libro> buscarPorAutor(String autor) { return libroRepository.buscarPorAutor(autor);}

    public int cantidadLibrosPorAnio(int anio) { return libroRepository.cantidadLibrosPorAnio(anio);}

    public Libro libroMasAntiguo() { return libroRepository.libroMasAntiguo();}

    public Libro libroMasNuevo() { return libroRepository.libroMasNuevo();}

    public List<Libro> librosOrdenadosPorAnio() { return libroRepository.librosOrdenadosPorAnio(); }

    public Libro obtenerPorIsbn(String isbn) {
        return libroRepository.buscarPorIsbn(isbn);
    }

    public Libro guardar(Libro libro) {
        return libroRepository.guardar(libro);
    }

    public Libro actualizar(int id, Libro libro) {
        return libroRepository.actualizar(id, libro);
    }

    public boolean eliminar(int id) {
        return libroRepository.eliminar(id);
    }

    public int totalLibrosV1() { return libroRepository.obtenerLibros().size(); }

    public int totalLibrosV2() {
        return libroRepository.totalLibros();
    }
}