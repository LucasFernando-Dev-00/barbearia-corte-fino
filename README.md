# Barbearia Corte Fino

Sistema web de agendamento online desenvolvido para a **Barbearia Corte Fino**, permitindo que clientes visualizem os serviços disponíveis, criem suas contas e reservem ou cancelem horários de atendimento sem filas ou conflitos de agenda.

Projeto desenvolvido como entrega acadêmica (**Sprint 3**) do curso de **Engenharia de Software** (Centro Universitário Eniac).

---

## Tecnologias Utilizadas

* **Back-end:** Java 25, Spring Boot 3.5.0, Spring Web, Spring Data JPA
* **Front-end:** Thymeleaf, HTML5, CSS3
* **Banco de Dados:** PostgreSQL 16 (containerizado via Docker)
* **Gerenciador de Dependências:** Maven

---

## Funcionalidades

* **Página Inicial (Home):** Apresentação da barbearia, horário de funcionamento e atalhos para agendamento.
* **Catálogo de Serviços:** Listagem dinâmica dos serviços (corte, barba, sobrancelha e combos) com descrição, duração e preço carregados do banco de dados.
* **Autenticação:** Cadastro de novos clientes, login com controle de sessão (`HttpSession`) e logout.
* **Agendamento Online:** Reserva de horários escolhendo serviço, data e hora, além da visualização e cancelamento de agendamentos ativos.

---

## Estrutura do Banco de Dados

O schema é gerado automaticamente via Hibernate/JPA e conta com três tabelas principais:
* `usuarios` (`id_usuario`, `nome`, `email`, `telefone`, `senha`)
* `servicos` (`id_servico`, `nome_servico`, `descricao`, `preco`, `duracao_minutos`)
* `agendamentos` (`id_agendamento`, `data_hora`, `status`, `usuario_id`, `servico_id`)

---

## Como Executar Localmente

### 1. Subir o banco de dados PostgreSQL via Docker
```bash
docker run -d --name barbearia-db \
  -e POSTGRES_DB=barbearia_db \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=123 \
  -p 5434:5432 \
  postgres:16-alpine
