package com.metaindustria.alertaapi.service;

import com.metaindustria.alertaapi.model.Alerta;
import com.metaindustria.alertaapi.repository.AlertaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AlertaService {

    @Autowired
    private AlertaRepository alertaRepository;

    // =====================
    // CRIAR
    // =====================
    public Alerta criar(Alerta alerta) {
        return alertaRepository.save(alerta);
    }

    // =====================
    // LISTAR TODOS
    // =====================
    public List<Alerta> listarTodos() {
        return alertaRepository.findAll();
    }

    // =====================
    // BUSCAR POR ID
    // =====================
    public Optional<Alerta> buscarPorId(Long id) {
        return alertaRepository.findById(id);
    }

    // =====================
    // ATUALIZAR
    // =====================
    public Optional<Alerta> atualizar(Long id, Alerta dadosAtualizados) {
        return alertaRepository.findById(id).map(alertaExistente -> {
            alertaExistente.setTitulo(dadosAtualizados.getTitulo());
            alertaExistente.setDescricao(dadosAtualizados.getDescricao());
            alertaExistente.setSeveridade(dadosAtualizados.getSeveridade());
            alertaExistente.setOrigem(dadosAtualizados.getOrigem());
            alertaExistente.setLocalizacao(dadosAtualizados.getLocalizacao());
            alertaExistente.setTipo(dadosAtualizados.getTipo());
            alertaExistente.setStatus(dadosAtualizados.getStatus());
            alertaExistente.setAcaoTomada(dadosAtualizados.getAcaoTomada());

            // Se o status foi marcado como RESOLVIDO, registra a data de resolução
            if ("RESOLVIDO".equalsIgnoreCase(dadosAtualizados.getStatus())
                    && alertaExistente.getDataResolucao() == null) {
                alertaExistente.setDataResolucao(LocalDateTime.now());
            }

            return alertaRepository.save(alertaExistente);
        });
    }

    // =====================
    // DELETAR
    // =====================
    public boolean deletar(Long id) {
        if (alertaRepository.existsById(id)) {
            alertaRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // =====================
    // FILTROS
    // =====================
    public List<Alerta> listarPorStatus(String status) {
        return alertaRepository.findByStatus(status.toUpperCase());
    }

    public List<Alerta> listarPorSeveridade(String severidade) {
        return alertaRepository.findBySeveridade(severidade.toUpperCase());
    }

    public List<Alerta> listarPorTipo(String tipo) {
        return alertaRepository.findByTipo(tipo.toUpperCase());
    }
}
