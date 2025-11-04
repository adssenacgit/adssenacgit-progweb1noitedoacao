package com.senac.doacao.repository;

import com.senac.doacao.dto.DoadorCriarDto;
import com.senac.doacao.dto.DoadorCriarResponseDto;
import com.senac.doacao.dto.DoadorDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Component
@FeignClient(name="doador", url = "10.136.64.18:8081", path = "/api/doador/criar")
public interface DoadorFeignClient {
    @PostMapping
    public ResponseEntity<DoadorCriarResponseDto> criarDoador(DoadorCriarDto doadorDto);
}
