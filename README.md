# 🚨 Alerta API — Monitoramento Industrial (Metaindústria)

API REST desenvolvida em **Spring Boot** para gestão de alertas industriais no contexto da Metaindústria.
Permite registrar, consultar e resolver alertas gerados por sensores e equipamentos de linhas de produção.

---

## 👥 Integrantes

| Nome | RM |
|------|----|
| (Preencher) | (Preencher) |
| (Preencher) | (Preencher) |
| (Preencher) | (Preencher) |

---

## 📦 Entidade Principal: `Alerta`

| Campo           | Tipo          | Descrição                                              |
|-----------------|---------------|--------------------------------------------------------|
| `id`            | Long          | Identificador único (gerado automaticamente)           |
| `titulo`        | String        | Título do alerta (ex: "Temperatura crítica detectada") |
| `descricao`     | String        | Descrição detalhada da ocorrência                      |
| `severidade`    | String        | BAIXA, MEDIA, ALTA ou CRITICA                         |
| `origem`        | String        | Sensor ou equipamento que gerou o alerta               |
| `localizacao`   | String        | Local físico (ex: "Linha A - Setor 3")                 |
| `tipo`          | String        | TEMPERATURA, PRESSAO, VIBRACAO, UMIDADE, FALHA_MECANICA|
| `status`        | String        | ABERTO, EM_ANALISE ou RESOLVIDO (padrão: ABERTO)       |
| `acaoTomada`    | String        | Descrição da ação corretiva (preenchido ao resolver)   |
| `dataAbertura`  | LocalDateTime | Preenchido automaticamente na criação                  |
| `dataResolucao` | LocalDateTime | Preenchido automaticamente ao marcar como RESOLVIDO    |

---

## 🔗 Endpoints Disponíveis

### Base URL: `http://localhost:8080`

| Método | Endpoint                          | Descrição                              |
|--------|-----------------------------------|----------------------------------------|
| POST   | `/alertas`                        | Registrar novo alerta                  |
| GET    | `/alertas`                        | Listar todos os alertas                |
| GET    | `/alertas/{id}`                   | Buscar alerta por ID                   |
| PUT    | `/alertas/{id}`                   | Atualizar alerta (status, ação, etc.)  |
| DELETE | `/alertas/{id}`                   | Remover alerta                         |
| GET    | `/alertas/status/{status}`        | Filtrar por status                     |
| GET    | `/alertas/severidade/{severidade}`| Filtrar por severidade                 |
| GET    | `/alertas/tipo/{tipo}`            | Filtrar por tipo                       |

---

## 🧪 Exemplos de Requisição

### POST /alertas — Abrir novo alerta
```json
{
  "titulo": "Temperatura crítica detectada",
  "descricao": "Sensor T-01 registrou 98°C, acima do limite máximo de 80°C.",
  "severidade": "CRITICA",
  "origem": "Sensor T-01",
  "localizacao": "Linha de Produção A - Setor 3",
  "tipo": "TEMPERATURA"
}
```

### PUT /alertas/1 — Resolver alerta
```json
{
  "titulo": "Temperatura crítica detectada",
  "descricao": "Sensor T-01 registrou 98°C, acima do limite máximo de 80°C.",
  "severidade": "CRITICA",
  "origem": "Sensor T-01",
  "localizacao": "Linha de Produção A - Setor 3",
  "tipo": "TEMPERATURA",
  "status": "RESOLVIDO",
  "acaoTomada": "Sistema de resfriamento acionado manualmente. Temperatura normalizada."
}
```

---

## 🏗️ Arquitetura em Camadas

```
src/main/java/com/metaindustria/alertaapi/
├── AlertaApiApplication.java       ← Ponto de entrada
├── controller/
│   └── AlertaController.java       ← Endpoints REST
├── service/
│   └── AlertaService.java          ← Regras de negócio
├── repository/
│   └── AlertaRepository.java       ← Acesso ao banco
└── model/
    └── Alerta.java                 ← Entidade JPA
```

---

## 🗄️ Banco de Dados

- **Banco:** H2 em **modo file** (dados persistidos após reinicialização)
- **Arquivo:** `./data/alertadb.mv.db`
- **Console H2:** [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
  - JDBC URL: `jdbc:h2:file:./data/alertadb`
  - Usuário: `admin`  |  Senha: `admin123`

---

## ▶️ Como Rodar o Projeto

### Pré-requisitos
- Java 17+
- Maven 3.8+

```bash
# 1. Clone o repositório
git clone https://github.com/SEU_USUARIO/alerta-api.git
cd alerta-api

# 2. Execute
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

API disponível em: **http://localhost:8080**

---

## 📋 Códigos de Resposta HTTP

| Código | Significado                       |
|--------|-----------------------------------|
| 200    | OK — sucesso                      |
| 201    | Created — alerta criado           |
| 204    | No Content — deletado com sucesso |
| 400    | Bad Request — dados inválidos     |
| 404    | Not Found — alerta não encontrado |

---

## 🛠️ Tecnologias

| Tecnologia      | Versão |
|-----------------|--------|
| Java            | 17     |
| Spring Boot     | 3.2.5  |
| Spring Web      | —      |
| Spring Data JPA | —      |
| H2 Database     | —      |
| Bean Validation | —      |
| Maven           | 3.8+   |
