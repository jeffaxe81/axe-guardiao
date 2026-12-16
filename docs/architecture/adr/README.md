# Registro de decisões arquiteturais

Aprovadas pelo responsável do projeto. Registro consolidado resumido; versões exatas, licenças transitivas e homologação pendentes. Nenhuma decisão implica implementação concluída.

## ADR-001 — Aprovada

Kotlin nativo Android; Apache-2.0.

## ADR-002 — Aprovada

Jetpack Compose; Apache-2.0.

## ADR-003 — Aprovada

Material 3 e AXE Design System; acessibilidade, TalkBack, botões 72dp, texto ampliado.

## ADR-004 — Aprovada

Clean Architecture, MVVM e UDF; domínio independente, módulos por funcionalidade.

## ADR-005 — Aprovada

Coroutines, Flow, StateFlow, SharedFlow; AXE Event Processor; eventos críticos persistentes, prioridades e deduplicação.

## ADR-006 — Aprovada

Hilt e Dagger; contratos de dependência, injeção por construtor.

## ADR-007 — Aprovada

Navigation 3; rotas tipadas, autorização no servidor, recuperação e prioridade de emergência.

## ADR-008 — Aprovada

Room, SQLite e DataStore; AXE Persistence Engine; criptografia obrigatória, migração, retenção e fila offline.

## ADR-009 — Aprovada

Android Keystore, SQLCipher Community e Tink; AXE Security Engine; criptografia autenticada, rotação, recuperação e revogação.

## ADR-010 — Aprovada

OkHttp, Retrofit, Kotlin Serialization e Okio; AXE Network Engine; TLS, idempotência, retry seguro e sincronização offline.

## ADR-011 — Aprovada

WorkManager e APIs nativas; AXE Background Engine; tarefas duráveis, sem garantia de execução imediata.

## ADR-012 — Aprovada

CallScreeningService, RoleManager, TelecomManager e TelephonyManager; AXE Telephony Engine; orçamento interno 1s, fallback permitir, sem captura de áudio, bloqueio autorizado.

## ADR-013 — Aprovada

libphonenumber e E.164; AXE Phone Reputation Engine; risco 0–100, confiança separada, expiração, contestação, nenhuma denúncia isolada gera bloqueio global.

## ADR-014 — Aprovada

Sharesheet, ZXing, CameraX e HttpUrl; AXE Message Protection Engine; compartilhamento voluntário, QR e PIX estrutural, sem abrir links ou pagar automaticamente.

## ADR-015 — Aprovada

ONNX Runtime MIT, LiteRT Apache-2.0 alternativo, PyTorch e scikit-learn; AXE AI Fraud Engine; 40 componentes e 10 modelos planejados, inferência offline, explicabilidade, assinatura, rollback, auditoria de dados e modelos.

## ADR-016 — Aprovada

FCM principal, UnifiedPush alternativo, WebSocket complementar e NotificationManager; AXE Notification Engine; 35 componentes, fila persistente, escalonamento, confirmação humana, criptografia, idempotência, auditoria de fornecedores e LGPD.

## ADR-017 — Aprovada

Node.js 24 LTS (MIT e avisos de terceiros), TypeScript (Apache-2.0), NestJS e Fastify (MIT); AXE Backend Core proprietário, monólito modular evolutivo, 50 componentes lógicos em dez grupos: fundação, identidade, família, antifraude, reputação, emergências, comunicação, IA, comercial e governança (cinco por grupo). Camadas presentation, application, domain e infrastructure; domínio independente de frameworks e provedores. HTTPS, OAuth2/OIDC, MFA administrativo, autorização contextual, isolamento familiar, idempotência, auditoria, minimização e criptografia. Extração de serviços somente mediante necessidade comprovada. Metas propostas: disponibilidade 99,9%, API p95 300 ms, persistência de emergência p95 200 ms, RPO 5 min, RTO 30 min; não constituem SLA validado. Versões exatas e licenças transitivas pendentes de auditoria. Banco, filas e provedores serão objeto de ADRs próprias. Aprovação não implica implementação ou homologação. Visibilidade pública preservada por decisão expressa; não publicar segredos ou material confidencial.

## ADR-018 — Aprovada

PostgreSQL 18 (PostgreSQL License), node-postgres (MIT) e AXE Data Engine proprietário: 40 componentes lógicos em oito grupos (fundação, isolamento, consultas, migrações, segurança, recuperação, eventos e governança); 50 entidades conceituais em dez domínios (identidade, família, antifraude, reputação, telefonia, emergências, comunicação, IA, comercial e governança). RLS nas tabelas familiares, autorização na aplicação, papéis operacionais sem superusuário ou BYPASSRLS, propriedade separada, contexto autenticado limitado à transação, consultas parametrizadas, SCRAM-SHA-256, TLS validado, criptografia, auditoria e retenção. Backup completo/incremental, WAL, PITR, offsite e restore isolado; ferramentas específicas em ADR futura. Metas propostas: disponibilidade 99,9%, consultas p95 50 ms, transações críticas p95 100 ms, emergência ponta a ponta p95 200 ms, RPO 5 min, RTO 30 min; sem SLA comprovado. Escalabilidade progressiva conforme medições. Modelo conceitual sujeito a refinamento e LGPD. ORM em ADR própria. Versões exatas e licenças transitivas pendentes de auditoria. Aprovação não implica implementação ou homologação. Visibilidade preservada.

## ADR-019 — Aprovada

Drizzle ORM e Drizzle Kit, condicionados à verificação das licenças dos pacotes efetivamente distribuídos (ORM Apache-2.0; divergência documental MIT/Apache-2.0 no Kit a resolver). AXE Schema Engine proprietário, 35 componentes lógicos em sete grupos: modelagem, versionamento, migrações, segurança, integridade, recuperação e governança. SQL versionado, SHA-256, revisão e aprovação, preflight, advisory locks, conta exclusiva de migração, proteção RLS, detecção de drift, auditoria e estratégia Expand and Contract. Proibidas migrações automáticas no startup produtivo, alteração de migração aplicada e operações destrutivas sem autorização específica; push restrito a ambientes descartáveis. Transações quando compatíveis, recuperação por correção progressiva ou backup/PITR conforme impacto. Metas propostas: 100% migrações versionadas e verificadas, zero perda de dados ou alterações RLS não autorizadas, RPO 5 min e RTO 30 min; não homologadas. Especializa o AXE Data Engine sem duplicação. Aprovação não implica implementação. Visibilidade preservada.

## ADR-020 — Aprovada

Valkey (BSD-3-Clause), BullMQ Community e ioredis (MIT), condicionados à auditoria das licenças e compatibilidade das versões. AXE Queue Engine proprietário: 40 componentes lógicos em oito grupos (fundação, eventos, prioridades, confiabilidade, concorrência, cache, segurança e monitoramento). Quinze filas propostas: emergency-events, emergency-escalation, emergency-acknowledgment, fraud-alerts, reputation-critical, family-notifications, notification-receipts, wellbeing-events, device-sync, reputation-updates, model-distribution, ai-inference, subscription-events, audit-processing, retention-processing. Prioridades P0 emergência, P1 antifraude, P2 família, P3 sincronização, P4 administração; capacidade reservada P0. PostgreSQL como fonte durável, Transactional Outbox, reentrega, idempotência, reconciliação, retry/backoff e dead letters; sem promessa exactly-once. Cache separado das filas em produção, noeviction para filas, TLS, ACL, minimização de payload, autorização revalidada, isolamento familiar e limites de carga. Locks distribuídos não substituem transações e constraints. TTLs e metas de latência sujeitos a homologação; sem garantia de entrega emergencial. BullMQ Pro não aprovado. Aprovação não implica implementação. Visibilidade preservada.

## ADR-021 — Aprovada

Keycloak Community e AppAuth Android (Apache-2.0), jose (MIT), OAuth 2.0, OpenID Connect, WebAuthn e FIDO2, condicionados à auditoria de licenças e compatibilidade. AXE Identity Engine proprietário: 45 componentes lógicos em nove grupos (fundação, autenticação, tokens/sessões, dispositivos, família, recuperação, antifraude, privacidade e operação). Oito perfis: SUPER_ADMIN, SECURITY_ADMIN, SUPPORT_AGENT, BILLING_ADMIN, FAMILY_ADMIN, GUARDIAN, PROTECTED_USER, SERVICE_ACCOUNT. Authorization Code + PKCE, navegador do sistema, cliente móvel público sem segredo, validação de assinatura/issuer/audience/expiração, TLS, MFA administrativo e familiar, autenticação adaptada à acessibilidade da pessoa protegida, biometria local sem coleta AXE, rotação e revogação de sessões, recuperação autorizada e auditada, banco de identidade separado. Access token inicial 5 min; demais tempos de sessão sujeitos a homologação. Revogação não implica invalidação instantânea de JWT; operações críticas revalidam autorização. Discagem emergencial local independente de login remoto. Sem acesso familiar irrestrito ou tomada unilateral de conta. Realm de clientes compartilhado inicialmente, autorização contextual no backend; ADR específica de autorização posterior. Metas operacionais propostas não homologadas. Aprovação não implica implementação. Visibilidade preservada.

## ADR-022 — Aprovada

OpenFGA e OpenFGA JS SDK (Apache-2.0), CASL (MIT), condicionados à auditoria de licenças e compatibilidade. AXE Authorization Engine proprietário: 45 componentes lógicos em nove grupos (fundação, RBAC, ABAC, ReBAC, isolamento familiar, consentimento, segurança operacional, consistência e auditoria). Catálogo inicial de 60 permissões granulares em 12 domínios, cinco por domínio: identidade, sessões/dispositivos, família, delegações, telefonia, antifraude, emergências, notificações, reputação/IA, comercial, privacidade e administração. Negação por padrão, privilégios mínimos, validação obrigatória no backend, RLS como defesa adicional, escopo autenticado, consentimento vigente e revogação. PostgreSQL como fonte oficial de vínculos e consentimentos; OpenFGA como projeção sincronizada via Transactional Outbox, com reconciliação, versionamento e negação diante de divergência ou indisponibilidade. Revalidar estado oficial antes de operações protegidas, impedir concessão prematura e serializar alterações críticas conforme necessidade. CASL não contorna restrições relacionais; interface não constitui fronteira de segurança. Sem cache de decisões críticas inicialmente. Suporte temporário, justificado e auditado; sem acesso familiar irrestrito, tomada de identidade ou captura de mensagens privadas. Emergências locais independentes de serviços remotos. Metas propostas: CASL p95 5 ms, OpenFGA p95 30 ms, decisão completa p95 50 ms, disponibilidade 99,9%; não homologadas. Aprovação não implica implementação. Visibilidade preservada.

## ADR-023 — Aprovada

React 19 (MIT), TypeScript (Apache-2.0), Vite (MIT) e AXE Web Core proprietário, condicionados à auditoria de licenças e compatibilidade. 50 componentes lógicos em dez grupos: fundação, navegação, identidade/sessões, autorização, comunicação, apresentação, acessibilidade, segurança/privacidade, desempenho e governança. Portais independentes SPA/CSR com BFF, origens e clientes de identidade separados, contratos compartilhados e autorização obrigatória no backend. Portal familiar: 20 módulos (dashboard, família, protegidos, responsáveis, convites, emergências, atendimento, histórico, antifraude, indicadores, contatos, números confiáveis, regras, reputação, notificações, dispositivos, privacidade, assinaturas, ajuda, conta). Portal administrativo: 25 módulos (dashboard, usuários, famílias, permissões, dispositivos, sessões, emergências, antifraude, denúncias, reputação, contestações, modelos IA, distribuição, planos, assinaturas, finanças, suporte, notificações, filas, auditoria, LGPD, desempenho, disponibilidade, configurações, versões). HTTPS, cookies HttpOnly/Secure/SameSite, CSRF, CSP, sanitização, sem tokens em localStorage ou segredos no bundle, minimização de cache e telemetria, logout e isolamento familiar. WCAG 2.2 AA, teclado, leitores de tela, responsividade, redução de movimento e internacionalização. Metas propostas LCP p75 2,5 s, INP p75 200 ms, CLS p75 0,1, Lighthouse desempenho 90/acessibilidade 95, disponibilidade 99,9%; não homologadas. Sem microfrontends inicialmente; bibliotecas visuais, estado e roteamento em ADRs posteriores. Aprovação não implica implementação. Visibilidade preservada.

## ADR-024 — Aprovada

Tailwind CSS 4, shadcn/ui e Radix UI (MIT), Lucide (ISC e avisos MIT aplicáveis), condicionados à auditoria de licenças e compatibilidade. AXE Web Design System proprietário: 60 componentes lógicos em dez grupos (fundação visual, controles, formulários, navegação, dados, feedback, proteção/emergências, família, estados e acessibilidade). 150 tokens semânticos: cores 40, tipografia 25, espaçamento 20, dimensionamento 20, bordas 15, elevação 10, movimento 10, estados 10. Cinco temas: Light, Dark, High Contrast, Senior e White Label. WCAG 2.2 AA, contraste, teclado, leitores de tela, ampliação até 200%, movimento reduzido, controles principais preferencialmente 44x44 CSS px ou maiores, alertas com texto e ícone, sem efeitos piscantes. Identidade visual personalizável sem suprimir avisos obrigatórios; paleta e dimensões preliminares sujeitas a validação. CSP, sanitização, recursos locais licenciados, sem HTML/scripts arbitrários em white label, confirmação de operações destrutivas e autorização no backend. Preservar avisos legais do código incorporado; sem dependências premium aprovadas. Metas propostas: 60 componentes documentados, 150 tokens, cinco temas, Lighthouse acessibilidade 95 e conformidade WCAG 2.2 AA; não homologadas. Aprovação não implica implementação. Visibilidade preservada.

## ADR-025 — Aprovada

Zustand, TanStack Router e TanStack Query v5 (MIT), condicionados à auditoria de licenças e compatibilidade. AXE Web State Engine proprietário: 45 componentes lógicos em nove grupos (fundação, estado global, roteamento, dados remotos, cache/sincronização, eventos críticos, sessões/isolamento, resiliência e governança). 20 domínios: sessão, família, preferências, acessibilidade, navegação, notificações, emergências, antifraude, protegidos, responsáveis, dispositivos, consentimentos, reputação, conectividade, sincronização, assinaturas, administração, formulários, operações pendentes e erros. React Hooks para estado local, Zustand para interface, Router para rotas tipadas, Query para dados remotos, BFF para sessão e PostgreSQL como fonte oficial. Cache em memória segregado por identidade e família; cancelar consultas, descartar respostas antigas e limpar contexto na troca de família, logout ou revogação. Sem tokens em Zustand/localStorage, dados sensíveis em URLs ou persistência automática de operações críticas no navegador. Sem confirmação otimista de emergência, consentimento, privilégios ou assinatura. Revalidar sessão na reconexão, indicar dados desatualizados, reconciliar eventos e distinguir aceitação do provedor, recebimento, ciência e atendimento humano. Stale/GC iniciais sujeitos a homologação; emergência stale 0 s/GC 30 s, sem garantia de atualização automática. Metas propostas estado local p95 16 ms, navegação sem rede p95 100 ms, zero vazamento de cache ou falsas confirmações; não homologadas. Especializa AXE Web Core sem duplicação. Aprovação não implica implementação. Visibilidade preservada.

## ADR-026 — Aprovada

Socket.IO, WebSocket e Server-Sent Events (SSE), Socket.IO Redis Adapter, Valkey e OkHttp WebSocket, condicionados à auditoria de licenças, versões e compatibilidade. AXE Realtime Engine proprietário: 50 componentes lógicos em dez grupos (fundação, conexões, autenticação/autorização, distribuição, isolamento familiar, emergências, confiabilidade, escalabilidade, segurança/privacidade e monitoramento). Catálogo inicial de 30 eventos e 12 categorias de canais; assinatura autorizada no servidor, sem ingresso livre por identificador. Socket.IO nos portais web; SSE para fluxos unidirecionais específicos; WebSocket nativo para integrações justificadas; FCM para Android em segundo plano. Socket.IO e WebSocket nativo não são diretamente intercambiáveis. PostgreSQL e Transactional Outbox são fontes duráveis; Valkey Pub/Sub é transporte efêmero e não substitui persistência, replay ou reconciliação. Deduplicação, idempotência durável, sequência por fluxo, recuperação por API, reconexão com backoff/jitter, backpressure e limites de conexão/payload. WSS/HTTPS, sessão BFF e cookies seguros, validação de origem, autorização por evento e canal, revogação efetiva, proteção contra abuso, minimização e auditoria. Emergência distingue evento registrado, aceitação do provedor, recebimento técnico, reconhecimento humano e atendimento confirmado; não presumir entrega nem atendimento. Metas propostas: distribuição interna p95 até 100 ms, propagação interna emergencial p95 até 250 ms, atualização de portal conectado p95 até 500 ms em rede controlada, disponibilidade mensal 99,9%; não homologadas nem garantias de entrega. Licenças indicativas: Socket.IO, adapter e ws MIT; OkHttp Apache-2.0; Valkey BSD-3-Clause, sujeitas à auditoria de dependências transitivas. Aprovação não implica implementação ou homologação. Visibilidade preservada. Sem testes, builds, Actions ou deploy por esta decisão.

## ADR-027 — Aprovada

OpenAPI 3.1, AsyncAPI, Zod, Ajv, Scalar e Orval, com AXE API Contract Engine proprietário de 45 componentes lógicos, condicionados à auditoria das versões, licenças diretas e transitivas e compatibilidade. Nove grupos de cinco responsabilidades: catálogo e modelagem de contratos; schemas e validação; versionamento e evolução; geração de clientes; documentação e descoberta; segurança e isolamento familiar; compatibilidade e migração; auditoria e rastreabilidade; governança e publicação. OpenAPI descreve endpoints HTTP; AsyncAPI descreve mensagens e eventos; JSON Schema e validadores são aplicados nas fronteiras apropriadas, com Zod para validações TypeScript e Ajv para schemas JSON quando cabível. Contratos versionados como fonte controlada, geração reprodutível de clientes web e Android conforme ferramentas compatíveis, sem presumir que Orval gera clientes Kotlin. Compatibilidade retroativa avaliada antes de mudanças disruptivas; política explícita de depreciação e migração. Validação obrigatória no backend, autenticação e autorização contextual por operação, isolamento familiar e LGPD, limites de payload, tratamento de erros consistente, idempotência em operações críticas e proibição de segredos ou dados pessoais em exemplos públicos. Documentação interativa Scalar sem operações privilegiadas abertas ao público; especificações públicas minimizadas. Contratos de emergência distinguem persistência, aceite do provedor, recebimento, ciência e atendimento humano, sem falsa confirmação. Licenciamento comercial permissivo pretendido, sujeito à auditoria das versões e componentes efetivamente incorporados. A aprovação não implica implementação concluída nem homologação; sem testes, builds, Actions ou deploy. Preservar branch main e visibilidade do repositório.

## ADR-028 — Aprovada

OpenTelemetry, Prometheus, Grafana, Loki, Tempo e Alertmanager, condicionados à auditoria das versões, licenças diretas/transitivas, compatibilidade e condições de distribuição e hospedagem. AXE Observability Engine proprietário com 50 componentes lógicos em dez grupos de cinco responsabilidades: instrumentação, métricas, logs, rastreamento distribuído, alertas, desempenho, disponibilidade, segurança, auditoria e governança. Instrumentação de Android, portais e backend conforme viabilidade, com correlação de eventos por identificadores opacos, sem exposição de identidade ou dados sensíveis. Métricas de latência, erros, disponibilidade, filas e entregas; painéis operacionais e alertas com limites configuráveis, prevenção de fadiga e escalonamento. Logs estruturados com minimização, mascaramento, retenção definida, controle de acesso, segregação por escopo e vedação de tokens, segredos, conteúdos privados ou dados pessoais desnecessários. Traces com amostragem, limites de cardinalidade e propagação segura; proibição de identificadores familiares sensíveis em labels e atributos de alta cardinalidade. Auditoria de operações críticas com integridade, controle de acesso e retenção proporcional à LGPD; observabilidade não substitui trilha de auditoria transacional durável no PostgreSQL. Distinguir pedido de emergência persistido, notificação aceita pelo provedor, recebimento técnico, reconhecimento humano e atendimento confirmado; monitoramento não constitui garantia de entrega ou socorro. Acesso administrativo restrito e auditado, isolamento familiar e nenhum monitoramento oculto. Metas e dimensionamento sujeitos a homologação posterior. Aprovação documental não implica implementação, testes, builds, Actions ou deploy. Preservar main, visibilidade do repositório e demais projetos.

## ADR-029 — Aprovada

Trivy, Syft, Cosign, Gitleaks, Semgrep e Renovate, sujeitos à auditoria de versões, licenças diretas e transitivas, compatibilidade e condições de uso comercial. AXE Software Supply Chain Engine proprietário com 45 componentes lógicos em nove grupos de cinco responsabilidades: inventário/SBOM, análise de dependências, licenciamento, integridade e proveniência, detecção de segredos, políticas e análise estática, rastreabilidade, atualizações e governança. Inventário por versão, SBOM e identificação de componentes distribuídos; varredura de vulnerabilidades com priorização contextual e revisão de falsos positivos; análise de licença e obrigações de atribuição; assinatura e verificação de artefatos com gestão segura de chaves e política de proveniência; detecção preventiva de credenciais, revogação e resposta a vazamentos; regras de análise estática revisadas e exceções justificadas, com prazo e auditoria; atualizações por Renovate sujeitas à revisão humana, sem merge automático ou promoção produtiva. Aplicar princípio do menor privilégio, segregar credenciais, não publicar segredos, SBOM com informações sensíveis ou relatórios confidenciais no repositório público. Preservar rastreabilidade entre fonte, dependências, artefatos e versões. Adoção das ferramentas não significa ausência de vulnerabilidades nem homologação. Aprovação apenas documental: não executar scanners, testes, builds, GitHub Actions, CI, deploy ou mudanças em produção. Preservar branch main, visibilidade e demais projetos.

## ADR-030 — Aprovada

Restic, pgBackRest, OpenBao, SOPS e age, sujeitos à auditoria de versões, licenças diretas/transitivas, compatibilidade e obrigações comerciais. AXE Recovery Engine proprietário com 45 componentes lógicos em nove grupos de cinco responsabilidades: políticas de backup, captura e consistência, integridade, retenção, restauração e PITR, segredos e chaves, continuidade operacional, auditoria e governança. PostgreSQL: backup completo/diferencial/incremental e arquivamento contínuo de WAL via pgBackRest, com PITR e consistência verificada; Restic para conjuntos de arquivos e configurações apropriados, com criptografia, repositório remoto/offsite e retenção. Não tratar backup de arquivos como substituto de backup transacional do PostgreSQL. OpenBao para segredos, rotação, revogação e controles de acesso; SOPS + age para arquivos de configuração criptografados, com separação de funções e chaves de recuperação protegidas. Inventário e proteção de dependências externas, configurações de identidade e metadados necessários à restauração. Procedimentos documentados de recuperação em ambiente isolado, preflight, verificação de integridade, reconciliação de eventos, rollback seguro, cadeia de custódia e autorização dupla para operações destrutivas. Dados de famílias isolados, minimização, LGPD, criptografia em trânsito e repouso, segregação de credenciais e retenção proporcional. Objetivos iniciais RPO 5 minutos e RTO 30 minutos para serviços críticos são metas propostas, não SLA nem capacidade comprovada; emergências e notificações não têm entrega garantida por backup. Aprovação documental não implica implementação ou homologação. Sem testes, builds, GitHub Actions, CI, deploy ou alteração em produção. Preservar main, visibilidade do repositório e outros projetos.

## ADR-031 — Pendente (fontes de dados)

Pesquisa e inteligência de reputação telefônica em avaliação. PostgreSQL como fonte oficial; possíveis índices pg_trgm, FTS, Meilisearch e pgvector somente conforme necessidade demonstrada. Antes de aprovar ingestão externa, confirmar proveniência, termos de uso, licença, acesso automatizado permitido, finalidade, atualização, qualidade e base legal LGPD. Não presumir acesso livre a bases de operadoras, Anatel ou ABR Telecom; vedada coleta automatizada que contorne controles ou redistribuição sem autorização. Nenhuma denúncia isolada autoriza bloqueio global. Não aprovada, não implementada.

## ADR-032 — Aprovada

AXE Privacy & Compliance Engine proprietário: arquitetura transversal de proteção de dados, consentimento e governança LGPD no Android, backend e portais. Escopo funcional inicial em nove domínios: inventário e classificação de dados; bases legais e finalidades; transparência e consentimentos quando aplicáveis; direitos dos titulares e solicitações; minimização e retenção; anonimização e pseudonimização; controles de acesso e isolamento familiar; incidentes e auditoria; governança e avaliação de riscos. Consentimento não substitui outras bases legais legítimas nem autoriza coleta desnecessária; registrar versão, finalidade, momento e revogação quando consentimento for a base aplicável. Garantir meios acessíveis de informação, acesso, correção, eliminação quando cabível, oposição e revisão de decisões automatizadas conforme a legislação aplicável. Prazos de retenção definidos por finalidade, necessidade, obrigações legais e política aprovada, sem estabelecer prazos arbitrários nesta ADR. Separar dados de denúncia de informações de titulares; restringir consultas e exportações de números, impedir enumeração, scraping e reidentificação indevida. Não capturar áudio de chamadas, mensagens privadas ou monitorar pessoas ocultamente; proteger autonomia da pessoa acompanhada e exigir autorização contextual, com cuidado especial para idosos e usuários vulneráveis. Criptografia, trilhas de auditoria minimizadas, segregação por família, revogação e atendimento a incidentes. Avaliação de impacto e revisão jurídica antes de processamento de alto risco ou integrações externas; atenção a transferências internacionais e operadores. Dados de reputação e fontes externas somente após avaliação de legalidade, licença e qualidade conforme ADR-031 pendente. Não prometer anonimato irreversível onde houver possibilidade de reidentificação. Esta é uma decisão arquitetural, não atestado de conformidade jurídica nem implementação concluída. Sem testes, builds, Actions, CI, deploy ou alterações em produção; preservar main, visibilidade do repositório e demais projetos.

## Restrições comuns
LGPD, autonomia, minimização, isolamento familiar, sem monitoramento oculto, sem garantia de detecção ou entrega. Código visível publicamente; não publicar segredos, dados pessoais ou material confidencial.
