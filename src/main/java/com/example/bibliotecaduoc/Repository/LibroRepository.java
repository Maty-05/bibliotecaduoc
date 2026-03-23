package com.example.bibliotecaduoc.Repository;

import com.example.bibliotecaduoc.Model.Libro;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class LibroRepository {

    public LibroRepository() {
        listaLibros.add(new Libro(1, "9789561234567", "Cien años de soledad",     "Sudamericana",         1967, "Gabriel García Márquez"));
        listaLibros.add(new Libro(2, "9789569876543", "Don Quijote de la Mancha", "Francisco de Robles",  1605, "Miguel de Cervantes"));
        listaLibros.add(new Libro(3, "9789561111111", "La sombra del viento",     "Planeta",              2001, "Carlos Ruiz Zafón"));
        listaLibros.add(new Libro(4, "9789562222222", "El Hobbit",                "Minotauro",            1937, "J.R.R. Tolkien"));
        listaLibros.add(new Libro(5, "9789563333333", "1984",                     "Secker & Warburg",     1949, "George Orwell"));
        listaLibros.add(new Libro(6, "9789569646638", "Fuego y Sangre",           "Penguin Random House ",2018, "George R. R. Martin"));
        listaLibros.add(new Libro(7, "9789563494150", "Quique Hache",             "Sm Ediciones",         2014, "Sergio Gomez"));
        listaLibros.add(new Libro(8, "9781484256251", "Spring Boot Persistence´s","Apress",               2020, "Anghel Leonard"));
        listaLibros.add(new Libro(9, "9789566075752", "Harry Potter y LPF",       "Salamandra",           2024, "J. K. Rowling"));
        listaLibros.add(new Libro(10, "9780439139601","Harry Potter y EPDA",      "Scholastic",           1999, "J. K. Rowling"));

    }


    private List<Libro> listaLibros = new ArrayList<>();

    public List<Libro> obtenerLibros() {
        return listaLibros;
    }

    public Libro buscarPorId(int id) {
        for (Libro libro : listaLibros) {
            if (libro.getId() == id) {
                return libro;
            }
        }
        return null;
    }

    public Libro buscarPorIsbn(String isbn) {
        for (Libro libro : listaLibros) {
            if (libro.getIsbn().equals(isbn)) {
                return libro;
            }
        }
        return null;
    }

    public Libro guardar(Libro libro) {
        listaLibros.add(libro);
        return libro;
    }
    public int totalLibros() {
        return listaLibros.size();
    }

    public List<Libro> buscarPorAutor(String autor) {
        List<Libro> lista = new ArrayList<>();

        for (Libro libro : listaLibros) {
            if (libro.getAutor().equals(autor)) {
                lista.add(libro);
            }
        }

        return lista;
    }

    public int cantidadLibrosPorAnio(int anio) {
        int total = 0;

        for (Libro libro : listaLibros) {
            if (libro.getFechaPublicacion() == anio) {
                total++;
            }
        }

        return total;
    }

    public Libro libroMasAntiguo() {
        if (listaLibros.size() == 0) return null;

        Libro antiguo = listaLibros.get(0);

        for (Libro libro : listaLibros) {
            if (libro.getFechaPublicacion() < antiguo.getFechaPublicacion()) {
                antiguo = libro;
            }
        }

        return antiguo;
    }

    public Libro libroMasNuevo() {
        if (listaLibros.size() == 0) return null;

        Libro nuevo = listaLibros.get(0);

        for (Libro libro : listaLibros) {
            if (libro.getFechaPublicacion() > nuevo.getFechaPublicacion()) {
                nuevo = libro;
            }
        }

        return nuevo;
    }

    public List<Libro> librosOrdenadosPorAnio() {
        List<Libro> lista = new ArrayList<>(listaLibros);

        for (int posicionActual = 0; posicionActual < lista.size(); posicionActual++) {
            for (int siguientePosicion = posicionActual + 1; siguientePosicion < lista.size(); siguientePosicion++) {
                if (lista.get(posicionActual).getFechaPublicacion() > lista.get(siguientePosicion).getFechaPublicacion()) {
                    Libro temp = lista.get(posicionActual);
                    lista.set(posicionActual, lista.get(siguientePosicion));
                    lista.set(siguientePosicion, temp);
                }
            }
        }

        return lista;
    }



    public Libro actualizar(int id, Libro libroActualizado) {
        for (int i = 0; i < listaLibros.size(); i++) {
            if (listaLibros.get(i).getId() == id) {
                listaLibros.set(i, libroActualizado);
                return libroActualizado;
            }
        }
        return null;
    }

    public boolean eliminar(int id) {
        return listaLibros.removeIf(libro -> libro.getId() == id);
    }

}