package com.aluracursos.forohub.controller;

import com.aluracursos.forohub.domain.topico.Topico;
import com.aluracursos.forohub.domain.topico.TopicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository repository;

    // LISTAR TODOS LOS TOPICOS
    @GetMapping
    public List<Topico> listar() {
        return repository.findAll();
    }
    // CREAR NUEVO TOPICO
    @PostMapping
    public Topico crear(@Valid @RequestBody Topico topico) {
        return repository.save(topico);

    }
    @GetMapping("/{id}")
    public Topico detallar(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tópico no encontrado"));
    }

    @PutMapping("/{id}")
    public Topico actualizar(@PathVariable Long id,@Valid @RequestBody Topico datosActualizados) {

        Topico topico = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tópico no encontrado"));

        topico.setTitulo(datosActualizados.getTitulo());
        topico.setMensaje(datosActualizados.getMensaje());
        topico.setAutor(datosActualizados.getAutor());
        topico.setCurso(datosActualizados.getCurso());

        return repository.save(topico);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {

        if (!repository.existsById(id)) {
            throw new RuntimeException("Tópico no encontrado");
        }

        repository.deleteById(id);
    }
}
