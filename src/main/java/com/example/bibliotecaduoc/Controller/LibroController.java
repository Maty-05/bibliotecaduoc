package com.example.bibliotecaduoc.Controller;

import com.example.bibliotecaduoc.Model.Libro;
import com.example.bibliotecaduoc.Service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/libros")
public class LibroController {

    @Autowired
    private LibroService libroService;

    // GET
    @GetMapping
    public List<Libro> listarLibros() {
        return libroService.obtenerLibros();
    }

    // POST
    @PostMapping
    public Libro agregarLibro(@RequestBody Libro libro) {
        return libroService.guardar(libro);
    }

    // GET por ID
    @GetMapping("/{id}")
    public Libro buscarLibro(@PathVariable int id) {
        return libroService.obtenerPorId(id);
    }

    // PUT
    @PutMapping("/{id}")
    public Libro actualizarLibro(@PathVariable int id, @RequestBody Libro libro) {
        return libroService.actualizar(id, libro);
    }

    @GetMapping("/total")
    public int totalLibroV2() {
        return libroService.totalLibrosV2();
    }

    @GetMapping("/autor/{autor}")
    public List<Libro> buscarPorAutor(@PathVariable String autor) {
        return libroService.buscarPorAutor(autor);
    }

    @GetMapping("/anio/{anio}")
    public int cantidadPorAnio(@PathVariable int anio) {
        return libroService.cantidadLibrosPorAnio(anio);
    }

    @GetMapping("/antiguo")
    public Libro libroAntiguo() {
        return libroService.libroMasAntiguo();
    }

    @GetMapping("/nuevo")
    public Libro libroNuevo() {
        return libroService.libroMasNuevo();
    }

    @GetMapping("/ordenados")
    public List<Libro> ordenados() {
        return libroService.librosOrdenadosPorAnio();
    }

    @GetMapping("/isbn/{isbn}")
    public Libro buscarPorIsbn(@PathVariable String isbn) {
        return libroService.obtenerPorIsbn(isbn);
    }


    @DeleteMapping("/{id}")
    public boolean eliminarLibro(@PathVariable int id) {
        return libroService.eliminar(id);
    }
}


