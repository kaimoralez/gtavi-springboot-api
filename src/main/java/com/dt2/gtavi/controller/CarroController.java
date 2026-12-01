package com.dt2.gtavi.controller;

import com.dt2.gtavi.entities.Carro;
import com.dt2.gtavi.repository.CarroRepository;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Veículos", description = "Gerenciamento de carros e veículos")
@RestController
@RequestMapping("api/veiculos")
public class CarroController {
    private final CarroRepository repository;

    public CarroController( CarroRepository repository){
        this.repository = repository;
    }

    @PostMapping
    public String criarCarro (@Valid @RequestBody Carro c){
        try {
            repository.save(c);
            return "Carro salvo com sucesso";
        } catch (Exception E) {
            return "Dados incorretos";
        }
    }

    @GetMapping
    public List<Carro> mostrarCarros(){
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public void buscarID(@PathVariable int id){
        repository.findById(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable int id){
        repository.deleteById(id);
    }

    @PutMapping("/{id}")
    public void atulizar(@PathVariable int id, @Valid @RequestBody Carro c){
        Carro carro = repository.getReferenceById(id);
        carro.setNome(c.getNome());
        carro.setMarca(c.getMarca());
        carro.setCategoria(c.getCategoria());
        carro.setDescricao(c.getDescricao());
        carro.setImagem(c.getImagem());
        repository.save(carro);

    }

}
