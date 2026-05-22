package com.metaindustria.alertaapi.repository;

import com.metaindustria.alertaapi.model.Alerta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlertaRepository extends JpaRepository<Alerta, Long> {

    // Busca alertas por status (ABERTO, EM_ANALISE, RESOLVIDO)
    List<Alerta> findByStatus(String status);

    // Busca alertas por severidade (BAIXA, MEDIA, ALTA, CRITICA)
    List<Alerta> findBySeveridade(String severidade);

    // Busca alertas por tipo (TEMPERATURA, PRESSAO, etc.)
    List<Alerta> findByTipo(String tipo);

    // Busca alertas por origem (nome do sensor/equipamento)
    List<Alerta> findByOrigem(String origem);
}
