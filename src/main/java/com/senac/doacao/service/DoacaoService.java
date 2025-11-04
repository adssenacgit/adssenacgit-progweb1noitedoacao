package com.senac.doacao.service;

import com.senac.doacao.dto.DoacaoCriarDTO;
import com.senac.doacao.dto.DoadorCriarDto;
import com.senac.doacao.entity.Doacao;
import com.senac.doacao.repository.DoacaoRepository;
import com.senac.doacao.repository.DoadorFeignClient;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class DoacaoService {
    private final DoacaoRepository doacaoRepository;
    private final DoadorFeignClient doadorFeignClient;

    public DoacaoService(DoacaoRepository doacaoRepository, DoadorFeignClient doadorFeignClient) {
        this.doacaoRepository = doacaoRepository;
        this.doadorFeignClient = doadorFeignClient;
    }

    public List<Doacao> listarPorDoadorId(Integer doadorId) {
        return doacaoRepository.findByDoadorId(doadorId).orElse(null);
    }

    public void criarDoacao(DoacaoCriarDTO doacaoDto) {
        //
        DoadorCriarDto doadorDTO = new DoadorCriarDto();
        doadorDTO.setNome(doacaoDto.getNome());
        doadorDTO.setEndereco(doacaoDto.getEndereco());
        Integer idDoador = doadorFeignClient.criarDoador(doadorDTO).getBody().getIdDoador();

        Doacao doacaoNova = new Doacao();
        doacaoNova.setData(LocalDate.now());
        doacaoNova.setValor(doacaoDto.getValor());
        doacaoNova.setStatus(1);
        doacaoNova.setDoadorId(idDoador);

        doacaoRepository.save(doacaoNova);
    }
}
