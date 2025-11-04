package com.senac.doacao.repository;

import com.senac.doacao.entity.Doacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface DoacaoRepository extends JpaRepository<Doacao, Integer> {
    Optional<List<Doacao>> findByDoadorId(Integer doadorId);
}
