package com.senac.doacao.controller;

import com.senac.doacao.dto.DoacaoCriarDTO;
import com.senac.doacao.entity.Doacao;
import com.senac.doacao.service.DoacaoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/doacao")
public class DoacaoController {
    private final DoacaoService doacaoService;

    public DoacaoController(DoacaoService doacaoService) {
        this.doacaoService = doacaoService;
    }

    @GetMapping("/listardoacaoporiddoador/{doadorId}")
    public ResponseEntity<List<Doacao>> listarPorUsuarioId(@PathVariable Integer doadorId){
        return ResponseEntity.ok(doacaoService.listarPorDoadorId(doadorId));
    }

    @PostMapping("/criardoacao")
    public ResponseEntity<Void> criarDoacao (@RequestBody DoacaoCriarDTO doacao){
        doacaoService.criarDoacao(doacao);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }
}
