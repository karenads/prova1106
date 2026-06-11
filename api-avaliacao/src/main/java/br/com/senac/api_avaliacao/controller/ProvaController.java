package br.com.senac.api_avaliacao.controller;


import br.com.senac.api_avaliacao.dtos.ProvaFiltroDto;
import br.com.senac.api_avaliacao.dtos.ProvaRequestDto;
import br.com.senac.api_avaliacao.entidades.Prova;
import br.com.senac.api_avaliacao.services.ProvaService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/prova")
public class ProvaController {
    ProvaService provaService;

    public ProvaController(ProvaService provaService){ this.provaService = provaService;}

    @GetMapping("/listar")
    public ResponseEntity<List<Prova>> listar(ProvaFiltroDto filtro) {
        return ResponseEntity
                .ok(provaService.listar(filtro));
    }

    @GetMapping("/listar/{id}")
    public ResponseEntity<Prova> listarPorId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(provaService.listarPorId(id));
        } catch (RuntimeException e){
            return ResponseEntity.badRequest().body(null);
        } catch (Exception e){
            return ResponseEntity.internalServerError().body(null);
        }
    }

    @PostMapping("/criar")
    public ResponseEntity<Prova> criar(
            @RequestBody ProvaRequestDto cliente) {
        try {
            return ResponseEntity.ok(provaService.criar(cliente));
        }catch (Exception e){
            return ResponseEntity.badRequest().body(null);
        }
    }

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<Prova> atualizar(
            @RequestBody ProvaRequestDto cliente,
            @PathVariable Long id) {
        try {
            return ResponseEntity.ok(provaService.atualizar(id, cliente));
        } catch (RuntimeException e){
            return ResponseEntity.badRequest().body(null);
        } catch (Exception e){
            return ResponseEntity.internalServerError().body(null);
        }
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletar(
            @PathVariable Long id) {
        try {
            provaService.deletar(id);
            return ResponseEntity.ok(null);
        }catch (RuntimeException e){
            return ResponseEntity.badRequest().body(null);
        }catch (Exception e){
            return ResponseEntity.internalServerError().body(null);
        }
    }






}
