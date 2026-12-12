package org.iesch.ad.bloque2_ejer2.service;

// import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.iesch.ad.bloque2_ejer2.model.Categoria;
import org.iesch.ad.bloque2_ejer2.model.Libro;
import org.springframework.stereotype.Service;
import org.iesch.ad.bloque2_ejer2.repository.CategoriaRepository;
import org.iesch.ad.bloque2_ejer2.repository.LibroRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BibliotecaService {

    private final LibroRepository libroRepository;
    private final CategoriaRepository categoriaRepository;


    @Transactional
    public void crearCategoria(String nombre) {

        // Verificar que la categoria no exista para crear una nueva
        Optional<Categoria> categoriaExiste = categoriaRepository.findByNombre(nombre);

        if (categoriaExiste.isPresent()) throw new IllegalArgumentException("Ya existe una categoria por ese nombre: "+nombre);

        Categoria categoria = new Categoria();

        categoria.setNombre(nombre);

        categoriaRepository.save(categoria);
    }

    @Transactional
    public void crearLibro(String titulo, String autor, Long categoriaId) {

        // Verificar que la categoria existe
        Optional<Categoria> categoriaExiste = categoriaRepository.findById(categoriaId);

        if (categoriaExiste.isPresent()){
            
            // Crear libro
            Libro libro = new Libro();
            
            // Recuperar categoria
            Categoria categoria = categoriaExiste.get();
            
            // Settear atributos de libro
            libro.setTitulo(titulo);
            libro.setAutor(autor);
            libro.setCategoria(categoria);
            
            // Añadirlo a la lista de categoria
            categoria.addLibro(libro);
            
            // Guardar en la base de datos
            libroRepository.save(libro);
            
        } else {
            throw new IllegalArgumentException("No existe la categoria: "+categoriaId+", primero creala y luego crea el libro ");
        }
    }

    @Transactional(readOnly = true)
    public List<Categoria> listarCategorias() {
        return categoriaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Libro> listarLibros(Long idCategoria) {

        if (idCategoria == null) return libroRepository.findAll();

        Categoria categoria = categoriaRepository.findById(idCategoria).orElseThrow(() -> new IllegalArgumentException("No existe la categoria con ese id: "+idCategoria));

        return libroRepository.findByCategoria_id(categoria.getId());
    }

    @Transactional
    public void borrarLibro(Long idLibro) {

        // Verificar que el libro exista
        Optional<Libro> libroExiste = libroRepository.findById(idLibro);

        if (libroExiste.isPresent()){

            Libro libro = libroExiste.get();

            Categoria categoria = libro.getCategoria();

            categoria.deleteLibro(libro);

            libroRepository.deleteById(libro.getId());

        } else {
            throw new IllegalArgumentException("No existe un libro por ese id: "+idLibro);
        }
    }

    @Transactional
    public void borrarCategoria(Long idCategoria) {

        // Verificar que exista la categoria
        Optional<Categoria> categoriaExiste = categoriaRepository.findById(idCategoria);

        if (categoriaExiste.isPresent()) {

            // Si existe, recuperar su lista de libros, y luego comprobar si está vacía para poder eliminar la categoria
            Categoria categoria = categoriaExiste.get();

            long numLibros = libroRepository.countByCategoria_id(categoria.getId());

            if (numLibros > 0) throw new IllegalStateException("No se puede borrar la categoria "+categoria.getNombre()+
                    " porque tiene libros: "+numLibros);

            categoriaRepository.delete(categoria);

        } else {
            throw new IllegalArgumentException("No existe una categoria con ese id: "+idCategoria);
        }
    }

    @Transactional
    public void cambiarCategoria(Long idLibro, Long idCategoria) {

        Libro libroExiste = libroRepository.findById(idLibro).orElseThrow(() -> new NullPointerException("No existe un libro con ese id: "+idLibro));

        Categoria categoriaExiste = categoriaRepository.findById(idCategoria).orElseThrow(() -> new IllegalArgumentException("No existe la categoria especificada: "+idCategoria));

        // Obtener su categoria anterior
        Categoria vieja = libroExiste.getCategoria();

        // Obtener categoria nueva
        Categoria nueva = categoriaExiste;

        // Comprobar que el libro se encuentre en una categoria distinta al cambio especificado
        if (vieja.getId().equals(nueva.getId())) throw new IllegalArgumentException("El libro ya pertenece a esa categoria: "+vieja.getNombre());

        vieja.deleteLibro(libroExiste);
        nueva.addLibro(libroExiste);

        libroRepository.save(libroExiste);
    }


    // ---------- EXTRA: trasladar libros ----------

    /**
     * Mueve todos los libros de la categoría origen a la categoría destino.
     * Si borrarOrigen es true, borra la categoría origen (ya vacía) en la misma transacción:
     * o se hace todo o no se hace nada.
     *
     * @return número de libros trasladados
     */

    @Transactional
    public int trasladarLibros(Long idOrigen, Long idDestino, boolean borrarOrigen){
        // Comprobar que el ide de origen sea diferente al origen de destino
        if (idOrigen.equals(idDestino)) throw new IllegalArgumentException("La categoria de origen y destino deben ser distintos");

        // Obtener categorias
        Categoria categoriaOrigen = categoriaRepository.findById(idOrigen).orElseThrow(() -> new IllegalArgumentException("Categoria origen === No existe una categoria con ese id: "+idOrigen));

        Categoria categoriaDestino = categoriaRepository.findById(idDestino).orElseThrow(() -> new IllegalArgumentException("Categoria destino === No existe una categoria con ese id: "+idDestino));

        // Obtener lista de la categoria de origen, hacer una copia e ir eliminando cada elemento en la categoria de origen y añadiendo cada elemento en la otra lista (destino)
        List<Libro>listaOrigen = new ArrayList<>(categoriaOrigen.getLibros());

        // Recorrer y operar la lista
        for (Libro libro: listaOrigen){
            categoriaOrigen.deleteLibro(libro);
            categoriaDestino.addLibro(libro);
        }

        if (borrarOrigen) categoriaRepository.delete(categoriaOrigen);

        return listaOrigen.size();


    }

}
