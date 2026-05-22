package com.metaindustria.alertaapi.controller;

import com.metaindustria.alertaapi.model.Alerta;
import com.metaindustria.alertaapi.service.AlertaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alertas")
public class AlertaController {

    @Autowired
    private AlertaService alertaService;

    // =====================
    // POST /alertas
    // Registrar novo alerta
    // =====================
    @PostMapping
    public ResponseEntity<Alerta> criar(@Valid @RequestBody Alerta alerta) {
        Alerta criado = alertaService.criar(alerta);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    // =====================
    // GET /alertas
    // Listar todos os alertas
    // =====================
    @GetMapping
    public ResponseEntity<List<Alerta>> listarTodos() {
        List<Alerta> alertas = alertaService.listarTodos();
        return ResponseEntity.ok(alertas);
    }

    // =====================
    // GET /alertas/{id}
    // Buscar alerta por ID
    // =====================
    @GetMapping("/{id}")
    public ResponseEntity<Alerta> buscarPorId(@PathVariable Long id) {
        return alertaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // =====================
    // PUT /alertas/{id}
    // Atualizar alerta (ex: mudar status, registrar ação tomada)
    // =====================
    @PutMapping("/{id}")
    public ResponseEntity<Alerta> atualizar(@PathVariable Long id,
                                            @Valid @RequestBody Alerta alerta) {
        return alertaService.atualizar(id, alerta)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // =====================
    // DELETE /alertas/{id}
    // Remover alerta
    // =====================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (alertaService.deletar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // =====================
    // GET /alertas/status/{status}
    // Filtrar por status (ABERTO, EM_ANALISE, RESOLVIDO)
    // =====================
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Alerta>> listarPorStatus(@PathVariable String status) {
        List<Alerta> alertas = alertaService.listarPorStatus(status);
        return ResponseEntity.ok(alertas);
    }

    // =====================
    // GET /alertas/severidade/{severidade}
    // Filtrar por severidade (BAIXA, MEDIA, ALTA, CRITICA)
    // =====================
    @GetMapping("/severidade/{severidade}")
    public ResponseEntity<List<Alerta>> listarPorSeveridade(@PathVariable String severidade) {
        List<Alerta> alertas = alertaService.listarPorSeveridade(severidade);
        return ResponseEntity.ok(alertas);
    }

    // =====================
    // GET /alertas/tipo/{tipo}
    // Filtrar por tipo (TEMPERATURA, PRESSAO, etc.)
    // =====================
    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<Alerta>> listarPorTipo(@PathVariable String tipo) {
        List<Alerta> alertas = alertaService.listarPorTipo(tipo);
        return ResponseEntity.ok(alertas);
    }
}
