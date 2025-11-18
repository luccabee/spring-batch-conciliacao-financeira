package br.com.finrecon.repository;

import br.com.finrecon.domain.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransacaoRepository extends JpaRepository<Transacao, Long>{

}
