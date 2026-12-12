# Checklist de Implementação — Service Desk

Este documento registra o que foi encontrado implementado no código e o que ainda precisa ser desenvolvido em relação aos requisitos de `docs/requirements/funtional-requirements.md`.

A análise considera o código e os testes disponíveis no repositório no momento desta revisão. **[x] indica implementação identificada no código; não significa que a suíte de testes foi executada nesta revisão.**

## Legenda

- [x] Implementado no fluxo atual.
- [~] Parcialmente implementado: existe uma parte funcional, mas há regras ou cenários pendentes.
- [ ] Não implementado ou não localizado no código analisado.

---

## 1. Resumo dos requisitos

### 1.1. Gestão de Chamados

- [~] **RF01 — Abrir chamado**
- [x] **RF02 — Identificar chamado**
- [~] **RF03 — Registrar solicitante**
- [~] **RF04 — Definir prioridade**
- [x] **RF05 — Consultar chamado**
- [ ] **RF06 — Atualizar dados do chamado**
- [ ] **RF07 — Consultar chamados por critérios**
- [ ] **RF08 — Atribuir responsável**
- [ ] **RF09 — Alterar responsável**
- [ ] **RF10 — Iniciar atendimento**
- [ ] **RF11 — Concluir chamado**
- [ ] **RF12 — Reabrir chamado**
- [ ] **RF13 — Cancelar chamado**

### 1.2. Comentários e Histórico

- [ ] **RF14 — Adicionar comentário**
- [ ] **RF15 — Consultar comentários**
- [ ] **RF16 — Consultar histórico**

### 1.3. Controle de Tempo de Atendimento

- [x] **RF17 — Registrar data de abertura**
- [ ] **RF18 — Registrar início do atendimento**
- [ ] **RF19 — Registrar conclusão**
- [ ] **RF20 — Calcular tempo de solução**

### 1.4. Identidade e Acesso

- [~] **RF21 — Cadastrar User**
- [x] **RF22 — Consultar User**
- [x] **RF23 — Atualizar User**
- [x] **RF24 — Desativar User**
- [ ] **RF25 — Autenticar User**
- [ ] **RF26 — Gerenciar role de acesso**
- [ ] **RF27 — Consultar próprio perfil**

### 1.5. Gestão de Organização

- [x] **RF28 — Cadastrar setor**
- [x] **RF29 — Consultar setores**
- [~] **RF30 — Atualizar e desativar setor**

### 1.6. Indicadores e Relatórios

- [ ] **RF31 — Consultar indicadores de chamados**
- [ ] **RF32 — Consultar indicadores por User responsável**
- [ ] **RF33 — Consultar tempo médio de solução**

---

## 2. Detalhamento por requisito

### 2.1. Gestão de Chamados

#### RF01 — Abrir chamado <badge color="warning">Parcial</badge>

Implementado:
- [x] Endpoint de criação `POST /api/tickets`.
- [x] Validação de título não vazio e tamanho mínimo no DTO.
- [x] Validação de descrição não vazia e tamanho mínimo no DTO.
- [x] Validação de presença de `sectorId` e `requesterId` no DTO.
- [x] Verificação de existência do User solicitante.
- [x] Verificação de existência do setor.
- [x] Criação com status `PENDENTE`.
- [x] Criação com prioridade `BAIXA`.
- [x] Geração de UUID e data de abertura no backend.
- [ ] Rejeitar setor inativo na abertura, conforme a regra de não utilizar setores desativados em novas operações.
- [ ] Definir e aplicar a política para solicitante inativo.
- [ ] Depois da autenticação, obter o solicitante do contexto autenticado, em vez de confiar no `requesterId` do payload.
- [ ] Adicionar testes específicos para todas as regras de criação, incluindo setor/User inexistente ou inativo.

Observação: o fluxo de abertura existe, mas ainda recebe o solicitante no corpo da requisição. Isso é uma pendência esperada até a implementação da autenticação.

#### RF02 — Identificar chamado

- [x] Gerar identificador UUID no backend durante a criação.
- [x] Persistir o identificador como ID do chamado.
- [x] Não disponibilizar operação para alterar o ID.
- [x] Teste de criação existente; revisar se a asserção verifica explicitamente a geração e persistência do ID.

#### RF03 — Registrar solicitante <badge color="warning">Parcial</badge>

- [x] Receber um `requesterId` no fluxo atual.
- [x] Verificar se o User informado existe.
- [x] Persistir a referência em `Ticket.requesterId`.
- [ ] Impedir que o cliente escolha arbitrariamente o solicitante após a autenticação.
- [ ] Derivar o solicitante do User autenticado no backend.
- [ ] Remover `requesterId` de `CreateTicketDTO` quando o fluxo autenticado estiver implementado.

#### RF04 — Definir prioridade <badge color="warning">Parcial</badge>

- [x] Definir prioridade inicial como `BAIXA` na abertura.
- [x] Disponibilizar `PATCH /api/tickets/{ticketId}/priority`.
- [x] Validar presença da prioridade no DTO.
- [x] Consultar o chamado antes de alterar a prioridade.
- [x] Impedir alteração para a prioridade que o chamado já possui.
- [x] Preservar os demais atributos ao criar uma cópia com a prioridade alterada.
- [ ] Validar também prioridade nula no caso de uso/domínio, para que a regra não dependa exclusivamente da validação HTTP.
- [ ] Complementar testes para prioridade nula e preservação dos demais atributos.

#### RF05 — Consultar chamado

- [x] Disponibilizar `GET /api/tickets/{ticketId}`.
- [x] Validar ID nulo no caso de uso.
- [x] Retornar erro de aplicação quando o chamado não existir.
- [x] Converter o domínio para DTO de resposta.
- [x] Testes de sucesso e cenário de chamado inexistente identificados.

#### RF06 — Atualizar dados do chamado

- [ ] Definir quais atributos são editáveis em cada estado.
- [ ] Criar caso de uso e endpoint de atualização.
- [ ] Implementar as restrições de atualização no domínio/aplicação.
- [ ] Preservar ID, solicitante e datas de eventos.
- [ ] Criar testes de atualização válida e inválida.

#### RF07 — Consultar chamados por critérios

- [ ] Criar consulta paginada/listagem de chamados.
- [ ] Implementar filtros por status, prioridade, solicitante, setor, responsável e período.
- [ ] Definir combinação dos filtros e comportamento para filtros ausentes.
- [ ] Criar testes para filtros isolados e combinados.

#### RF08 — Atribuir responsável

- [ ] Criar caso de uso para atribuir responsável.
- [ ] Validar existência e estado do User indicado.
- [ ] Validar elegibilidade do User para assumir atendimento.
- [ ] Persistir `assigneeId`.
- [ ] Definir se o chamado precisa estar em um estado específico para receber atribuição.
- [ ] Registrar a atribuição no histórico.
- [ ] Implementar autorização quando a autenticação estiver disponível.
- [ ] Criar testes de atribuição válida e inválida.

#### RF09 — Alterar responsável

- [ ] Criar caso de uso para substituir o responsável.
- [ ] Validar novo responsável e sua elegibilidade.
- [ ] Preservar solicitante e demais dados do chamado.
- [ ] Registrar responsável anterior, novo responsável e instante da alteração.
- [ ] Definir estados em que a troca é permitida.
- [ ] Implementar autorização.
- [ ] Criar testes de troca válida e inválida.

#### RF10 — Iniciar atendimento

- [ ] Implementar comportamento de domínio para iniciar atendimento.
- [ ] Permitir somente a transição definida, inicialmente `PENDENTE -> EM_ATENDIMENTO`.
- [ ] Registrar `firstStartedAt` na primeira inicialização.
- [ ] Preservar o primeiro instante de início.
- [ ] Definir e validar se é obrigatório possuir responsável antes de iniciar.
- [ ] Implementar endpoint e caso de uso.
- [ ] Implementar autorização para as roles permitidas quando houver autenticação.
- [ ] Criar testes para transições válidas, inválidas e registro temporal.

#### RF11 — Concluir chamado

- [ ] Implementar comportamento de domínio para concluir atendimento.
- [ ] Permitir conclusão somente a partir dos estados definidos.
- [ ] Alterar status para `CONCLUIDO`.
- [ ] Registrar instante da conclusão.
- [ ] Preservar registros de ciclos anteriores.
- [ ] Implementar endpoint, caso de uso e autorização.
- [ ] Criar testes de conclusão válida e inválida.

#### RF12 — Reabrir chamado

- [ ] Definir estado de destino após reabertura.
- [ ] Implementar comportamento de domínio para reabrir.
- [ ] Permitir reabertura somente a partir de estados definidos.
- [ ] Preservar registros de conclusões anteriores.
- [ ] Representar os ciclos de atendimento de forma rastreável.
- [ ] Implementar endpoint, caso de uso e autorização.
- [ ] Criar testes de reabertura válida e inválida.

#### RF13 — Cancelar chamado

- [ ] Definir quais estados permitem cancelamento.
- [ ] Implementar comportamento de domínio para cancelar.
- [ ] Alterar status para `CANCELADO`.
- [ ] Registrar `cancelledAt`.
- [ ] Preservar chamado e histórico.
- [ ] Implementar endpoint, caso de uso e autorização.
- [ ] Criar testes de cancelamento válido e inválido.

### 2.2. Comentários e Histórico

#### RF14 — Adicionar comentário

- [ ] Criar modelo de domínio e persistência de comentário.
- [ ] Associar comentário a um chamado existente.
- [ ] Registrar conteúdo, autor e data/hora.
- [ ] Obter autor da identidade autenticada quando houver autenticação.
- [ ] Criar endpoint, caso de uso e testes.

#### RF15 — Consultar comentários

- [ ] Criar consulta de comentários por chamado.
- [ ] Garantir que sejam retornados somente comentários do chamado consultado.
- [ ] Ordenar comentários cronologicamente.
- [ ] Criar endpoint e testes.

#### RF16 — Consultar histórico

- [ ] Definir modelo para eventos históricos.
- [ ] Registrar eventos relevantes do ciclo de vida e alterações.
- [ ] Identificar ator e instante de cada evento, quando aplicável.
- [ ] Impedir alteração/exclusão por operações comuns.
- [ ] Criar consulta, endpoint e testes.

### 2.3. Controle de Tempo de Atendimento

#### RF17 — Registrar data de abertura

- [x] Gerar `Instant.now()` no serviço de abertura.
- [x] Persistir em `Ticket.createdAt`.
- [x] Não receber a data de abertura do DTO.

#### RF18 — Registrar início do atendimento

- [ ] Registrar `firstStartedAt` na primeira transição válida para atendimento.
- [ ] Garantir que o instante não seja sobrescrito.
- [ ] Criar testes temporais.

#### RF19 — Registrar conclusão

- [ ] Registrar instante a cada conclusão válida.
- [ ] Preservar conclusões anteriores em reaberturas.
- [ ] Definir estrutura capaz de representar múltiplos ciclos, se necessário.
- [ ] Criar testes para conclusão e reabertura sucessivas.

#### RF20 — Calcular tempo de solução

- [ ] Definir configuração de expediente.
- [ ] Modelar dias úteis e feriados.
- [ ] Implementar cálculo considerando somente intervalos válidos.
- [ ] Definir como reaberturas e múltiplos ciclos afetam o cálculo.
- [ ] Criar testes para limites de expediente, fins de semana, feriados e reaberturas.

### 2.4. Identidade e Acesso

#### RF21 — Cadastrar User <badge color="warning">Parcial</badge>

- [x] Disponibilizar cadastro por `POST /api/users`.
- [x] Receber nome, e-mail e senha.
- [x] Normalizar e-mail para minúsculas e remover espaços externos.
- [x] Verificar unicidade do e-mail.
- [x] Codificar senha com BCrypt antes de persistir.
- [x] Criar User ativo.
- [x] Atribuir `Role.COLLABORATOR` como role inicial.
- [ ] Permitir atribuição controlada de outras roles no fluxo administrativo, conforme RF26.
- [ ] Definir se o setor deve ser informado no cadastro ou associado em operação separada.
- [ ] Complementar validações e testes de dados obrigatórios e normalização.

Observação: o cadastro atual não recebe Role; todo User é criado como `COLLABORATOR`. Isso é compatível com a decisão atual de role inicial, mas não implementa gerenciamento de role.

#### RF22 — Consultar User

- [x] Disponibilizar `GET /api/users/{id}`.
- [x] Consultar User por ID.
- [x] Tratar User inexistente.
- [x] Utilizar DTO de resposta.
- [ ] Revisar explicitamente que senha/hash nunca seja incluído na resposta.

#### RF23 — Atualizar User

- [x] Atualizar nome.
- [x] Atualizar e-mail.
- [x] Verificar unicidade do novo e-mail.
- [x] Normalizar e-mail.
- [x] Atualizar senha com hash BCrypt.
- [x] Exigir confirmação de senha no fluxo de alteração de senha.
- [ ] Definir e implementar autorização para alteração de dados próprios ou de terceiros.
- [ ] Avaliar política de reautenticação para alteração de e-mail/senha, quando autenticação existir.
- [ ] Complementar testes de validação e preservação dos demais campos.

#### RF24 — Desativar User

- [x] Disponibilizar operação de desativação.
- [x] Consultar User antes de desativar.
- [x] Impedir desativação repetida.
- [x] Realizar desativação lógica, preservando o registro.
- [ ] Impedir autenticação e operações protegidas por Users desativados quando RF25 estiver implementado.
- [ ] Implementar autorização administrativa para desativação.

#### RF25 — Autenticar User

- [ ] Implementar autenticação usando e-mail como login.
- [ ] Validar senha usando o hash persistido.
- [ ] Impedir autenticação de User inativo.
- [ ] Estabelecer contexto autenticado com ID e Role.
- [ ] Configurar mecanismo de sessão/token e ciclo de vida das credenciais.
- [ ] Substituir o atual `permitAll()` por regras de acesso.
- [ ] Criar testes de autenticação válida, inválida e User inativo.

#### RF26 — Gerenciar role de acesso

- [ ] Criar caso de uso para alterar Role.
- [ ] Permitir somente os valores `COLLABORATOR`, `TECHNICIAN` e `ADMIN`.
- [ ] Manter exatamente uma Role por User.
- [ ] Restringir a operação a ator administrativo autorizado.
- [ ] Criar testes de alteração e autorização.

#### RF27 — Consultar próprio perfil

- [ ] Criar endpoint/caso de uso de perfil próprio.
- [ ] Obter o User exclusivamente do contexto autenticado.
- [ ] Não aceitar ID arbitrário para representar o próprio perfil.
- [ ] Não expor hash de senha.
- [ ] Criar testes de identidade e autorização.

### 2.5. Gestão de Organização

#### RF28 — Cadastrar setor

- [x] Disponibilizar `POST /api/sectors`.
- [x] Verificar duplicidade de nome no serviço.
- [x] Gerar UUID.
- [x] Criar setor ativo.
- [x] Registrar datas de criação/atualização.
- [ ] Definir se a unicidade considera também setores inativos.
- [ ] Verificar normalização de nome e validações de entrada.

#### RF29 — Consultar setores

- [x] Disponibilizar `GET /api/sectors`.
- [x] Retornar setores persistidos.
- [ ] Definir se a consulta deve retornar todos os setores ou somente ativos por padrão.
- [ ] Adicionar filtros por estado, caso sejam necessários ao requisito.

#### RF30 — Atualizar e desativar setor <badge color="warning">Parcial</badge>

- [x] Disponibilizar operação de desativação.
- [x] Consultar setor antes de desativar.
- [x] Impedir desativação repetida.
- [x] Realizar desativação lógica.
- [ ] Implementar atualização do nome do setor.
- [ ] Definir política de alteração de nome e unicidade.
- [ ] Definir como setores desativados afetam novas associações e chamados.
- [ ] Implementar autorização administrativa.

**Funcionalidade adicional encontrada:** existe `PUT /api/users/{userId}/sectors/{sectorId}` para associar User a setor. O serviço valida existência e estado ativo de User e setor, e impede associação repetida ao mesmo setor. Essa operação complementa o modelo organizacional, embora não corresponda isoladamente a um RF numerado atual.

### 2.6. Indicadores e Relatórios

#### RF31 — Consultar indicadores de chamados

- [ ] Definir indicadores e filtros suportados.
- [ ] Implementar consultas agregadas por status, prioridade e setor.
- [ ] Criar endpoint e testes.

#### RF32 — Consultar indicadores por User responsável

- [ ] Definir métricas por responsável.
- [ ] Diferenciar chamados atribuídos de chamados efetivamente atendidos.
- [ ] Implementar consulta considerando histórico/atribuições.
- [ ] Criar endpoint e testes.

#### RF33 — Consultar tempo médio de solução

- [ ] Definir universo de chamados considerado no cálculo.
- [ ] Reutilizar a regra de cálculo do RF20.
- [ ] Implementar filtros e agregação.
- [ ] Criar endpoint e testes.

---

## 3. Infraestrutura e aspectos transversais identificados

Estes itens não são RFs isolados, mas afetam a robustez da implementação.

### Segurança

- [x] Dependência/configuração do Spring Security presente.
- [x] Codificação de senha com BCrypt presente.
- [ ] Autenticação efetiva ainda não implementada.
- [ ] Autorização por Role ainda não implementada.
- [ ] A configuração atual permite todas as requisições com `permitAll()`; substituir quando a autenticação for desenvolvida.
- [ ] Proteger endpoints administrativos e operações sobre Users/Setores.
- [ ] Derivar identidade do solicitante e autor de comentário do contexto autenticado.

### Persistência e banco de dados

- [x] Mapeamentos JPA e repositórios de persistência presentes para User, Sector e Ticket.
- [x] Flyway consta nas dependências do projeto.
- [ ] Flyway está desabilitado na configuração H2 atual.
- [ ] Hibernate está configurado com `ddl-auto: update`; avaliar migrações versionadas e `ddl-auto: validate` quando o schema estiver estabilizado.
- [ ] Revisar constraints e índices de unicidade/referência no banco, não apenas validações na aplicação.

### Testes

- [x] Existem testes unitários para os casos de uso de criação/consulta/alteração de prioridade de Ticket.
- [x] Existem testes unitários para casos de uso de User e Sector, incluindo associação de User a setor.
- [ ] Garantir cobertura dos critérios de aceitação de cada RN/RG.
- [ ] Adicionar testes de integração dos endpoints e persistência.
- [ ] Adicionar testes de segurança após implementar autenticação/autorização.
- [ ] Executar a suíte completa e registrar o resultado antes de considerar uma etapa concluída.

---

## 4. Próxima sequência sugerida

A próxima entrega recomendada continua sendo o **RF10 — Iniciar atendimento**, porque introduz o comportamento central do ciclo de vida do Ticket sem exigir que a autenticação esteja pronta.

1. [ ] Definir as decisões pendentes: necessidade de responsável atribuído, estados permitidos e efeito temporal.
2. [ ] Implementar no domínio a transição válida de `PENDENTE` para `EM_ATENDIMENTO`.
3. [ ] Registrar `firstStartedAt` sem sobrescrever o primeiro instante.
4. [ ] Criar testes unitários para transições válidas e inválidas.
5. [ ] Criar caso de uso, porta e endpoint.
6. [ ] Atualizar este checklist após validar a implementação.

Depois, seguir para RF11 (conclusão), RF12 (reabertura), RF13 (cancelamento) e RF08/RF09 (atribuição e troca de responsável), respeitando as dependências de domínio entre essas operações. A autenticação/autorização pode ser implementada em uma etapa própria e, então, aplicada aos RFs anteriores que dependem dela.

---

## 5. Limites desta revisão

- O status foi inferido da presença de código, endpoints, serviços, DTOs e testes no repositório.
- A existência de um teste não comprova, por si só, que ele passa; a suíte não foi executada durante esta revisão.
- Itens marcados como parciais devem ser fechados comparando as regras específicas do RF no documento de requisitos com os testes e o comportamento final.
- Quando uma regra ainda depende de decisão de domínio, ela permanece como pendência de definição, não como implementação presumida.

---

#### *v2.0.0 — revisão baseada no código e nos requisitos*
