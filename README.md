# OrbitGuard — Plataforma de Prevenção e Resposta a Desastres com Dados Espaciais

## Sobre o Projeto

O **OrbitGuard** é uma API REST desenvolvida em **Java com Spring Boot** para auxiliar no monitoramento, prevenção e resposta a desastres naturais, como enchentes, queimadas, calor extremo, secas e deslizamentos.

A proposta do projeto é conectar dados espaciais, sensores IoT e gestão de resposta emergencial para apoiar cidadãos, gestores públicos e equipes de defesa civil na tomada de decisão.

A solução permite cadastrar regiões monitoradas, sensores IoT, leituras ambientais, alertas de risco, abrigos, recursos disponíveis, ocorrências e histórico de risco das regiões.

## Slogan

**Dados do espaço para proteger vidas na Terra.**

## Contexto da Global Solution

O projeto foi desenvolvido para a **Global Solution 2026/1** da FIAP, com o tema relacionado à **Economia Espacial**.

A ideia do OrbitGuard é aplicar tecnologias ligadas ao espaço, como dados climáticos e ambientais, para resolver problemas reais na Terra. No contexto da solução, fontes como NASA POWER, NASA FIRMS e NASA Earthdata podem ser utilizadas futuramente para enriquecer o cálculo de risco das regiões monitoradas.

## Problema Abordado

Eventos climáticos extremos estão cada vez mais frequentes e impactam diretamente cidades, comunidades vulneráveis, áreas rurais e regiões de risco.

Entre os principais problemas estão:

* Falta de monitoramento preventivo em regiões vulneráveis;
* Demora na geração de alertas para a população;
* Dificuldade em organizar abrigos e recursos disponíveis;
* Falta de histórico estruturado para análise de risco;
* Pouca integração entre dados ambientais, sensores locais e resposta emergencial.

## Objetivo da Solução

O objetivo do **OrbitGuard** é fornecer uma API capaz de centralizar informações sobre regiões de risco, sensores ambientais, alertas, abrigos, recursos e ocorrências, permitindo uma resposta mais rápida e organizada a desastres naturais.

A API foi construída seguindo boas práticas de desenvolvimento backend, utilizando arquitetura em camadas, DTOs, validação, tratamento de exceções, HATEOAS e documentação com Swagger/OpenAPI.

## Tecnologias Utilizadas

* Java 17
* Spring Boot 3.5.14
* Spring Web
* Spring Data JPA
* Spring Validation
* Spring HATEOAS
* Spring Security
* H2 Database
* Maven
* Lombok
* Swagger/OpenAPI
* Postman
* IntelliJ IDEA

## Arquitetura do Projeto

O projeto segue uma arquitetura em camadas, separando responsabilidades entre controllers, services, repositories, DTOs e entidades.

```txt
br.com.fiap.orbitguard
├── config
├── controller
├── dto
│   ├── request
│   └── response
├── entity
├── enums
├── exception
├── repository
└── service
```

### Descrição das Camadas

| Camada         | Responsabilidade                                              |
| -------------- | ------------------------------------------------------------- |
| `controller`   | Recebe as requisições HTTP e retorna as respostas da API      |
| `service`      | Contém as regras de negócio da aplicação                      |
| `repository`   | Faz a comunicação com o banco de dados usando Spring Data JPA |
| `entity`       | Representa as tabelas do banco de dados                       |
| `dto/request`  | Define os dados recebidos nas requisições                     |
| `dto/response` | Define os dados retornados nas respostas                      |
| `exception`    | Centraliza o tratamento de erros da aplicação                 |
| `config`       | Contém configurações como Security e OpenAPI                  |
| `enums`        | Contém os tipos fixos usados no sistema                       |

## Entidades do Sistema

O projeto possui as seguintes entidades principais:

| Entidade           | Descrição                                                                            |
| ------------------ | ------------------------------------------------------------------------------------ |
| `Usuario`          | Representa cidadãos, gestores públicos, operadores de defesa civil e administradores |
| `RegiaoMonitorada` | Representa regiões, bairros ou cidades monitoradas pelo sistema                      |
| `SensorIoT`        | Representa sensores instalados nas regiões                                           |
| `LeituraSensor`    | Armazena leituras ambientais dos sensores                                            |
| `AlertaRisco`      | Representa alertas gerados para regiões monitoradas                                  |
| `Abrigo`           | Representa locais seguros para evacuação                                             |
| `RecursoAbrigo`    | Representa recursos disponíveis em cada abrigo                                       |
| `Ocorrencia`       | Registra eventos reais relatados por usuários ou equipes                             |
| `HistoricoRisco`   | Armazena o histórico de cálculo de risco de uma região                               |
| `FonteEspacial`    | Representa fontes de dados espaciais, como NASA POWER, NASA FIRMS ou Earthdata       |

## Relacionamentos Principais

```txt
RegiaoMonitorada 1:N SensorIoT
SensorIoT 1:N LeituraSensor

RegiaoMonitorada 1:N AlertaRisco

RegiaoMonitorada 1:N Abrigo
Abrigo 1:N RecursoAbrigo

Usuario 1:N Ocorrencia
RegiaoMonitorada 1:N Ocorrencia
AlertaRisco 1:N Ocorrencia

RegiaoMonitorada 1:N HistoricoRisco
FonteEspacial 1:N HistoricoRisco
```

## Modelagem Avançada

O projeto contempla recursos de modelagem avançada exigidos na disciplina:

### Chave Composta

A entidade `HistoricoRisco` utiliza chave composta por meio da classe `HistoricoRiscoId`.

```txt
HistoricoRiscoId
├── regiaoId
└── dataHoraCalculo
```

Isso permite registrar vários cálculos de risco para uma mesma região em diferentes momentos.

### Embedded

A entidade `Abrigo` utiliza um objeto incorporado `Endereco`, permitindo organizar os dados de endereço dentro da própria tabela de abrigo.

### Múltiplas Tabelas

A aplicação possui múltiplas tabelas relacionadas, permitindo demonstrar persistência relacional com Spring Data JPA.

### Relacionamentos JPA

Foram utilizados relacionamentos como:

* `@ManyToOne`
* `@OneToMany`
* `@Embedded`
* `@EmbeddedId`
* `@MapsId`

## Funcionalidades Implementadas

### Região Monitorada

* Cadastrar região
* Listar regiões
* Buscar região por ID
* Buscar regiões por cidade
* Buscar regiões por tipo de risco
* Listar regiões ativas
* Atualizar região
* Remover região

### Usuário

* Cadastrar usuário
* Listar usuários
* Buscar usuário por ID
* Atualizar usuário
* Remover usuário

### Sensor IoT

* Cadastrar sensor
* Listar sensores
* Buscar sensor por ID
* Buscar sensores por região
* Atualizar sensor
* Remover sensor

### Leitura Sensor

* Cadastrar leitura
* Listar leituras
* Buscar leitura por ID
* Buscar leituras por sensor
* Atualizar leitura
* Remover leitura

### Alerta de Risco

* Cadastrar alerta
* Listar alertas
* Buscar alerta por ID
* Buscar alertas por região
* Buscar alertas por status
* Buscar alertas por tipo
* Buscar alertas por nível de risco
* Atualizar alerta
* Remover alerta

### Abrigo

* Cadastrar abrigo
* Listar abrigos
* Buscar abrigo por ID
* Buscar abrigos por região
* Listar abrigos ativos
* Listar abrigos com vagas disponíveis
* Atualizar abrigo
* Remover abrigo

### Recurso do Abrigo

* Cadastrar recurso
* Listar recursos
* Buscar recurso por ID
* Buscar recursos por abrigo
* Buscar recursos por tipo
* Atualizar recurso
* Remover recurso

### Ocorrência

* Cadastrar ocorrência
* Listar ocorrências
* Buscar ocorrência por ID
* Buscar ocorrências por usuário
* Buscar ocorrências por região
* Buscar ocorrências por alerta
* Buscar ocorrências por status
* Buscar ocorrências por tipo
* Atualizar ocorrência
* Remover ocorrência

### Histórico de Risco

* Cadastrar histórico de risco
* Listar históricos de risco
* Buscar históricos por região
* Buscar históricos por tipo de risco
* Buscar históricos por nível de risco
* Remover histórico de risco

## Principais Endpoints

### Regiões Monitoradas

```http
POST   /api/regioes
GET    /api/regioes
GET    /api/regioes/{id}
GET    /api/regioes/cidade/{cidade}
GET    /api/regioes/tipo-risco/{tipo}
GET    /api/regioes/ativas
PUT    /api/regioes/{id}
DELETE /api/regioes/{id}
```

### Usuários

```http
POST   /api/usuarios
GET    /api/usuarios
GET    /api/usuarios/{id}
PUT    /api/usuarios/{id}
DELETE /api/usuarios/{id}
```

### Sensores IoT

```http
POST   /api/sensores
GET    /api/sensores
GET    /api/sensores/{id}
GET    /api/sensores/regiao/{regiaoId}
PUT    /api/sensores/{id}
DELETE /api/sensores/{id}
```

### Leituras de Sensor

```http
POST   /api/leituras
GET    /api/leituras
GET    /api/leituras/{id}
GET    /api/leituras/sensor/{sensorId}
PUT    /api/leituras/{id}
DELETE /api/leituras/{id}
```

### Alertas de Risco

```http
POST   /api/alertas
GET    /api/alertas
GET    /api/alertas/{id}
GET    /api/alertas/regiao/{regiaoId}
GET    /api/alertas/status/{statusAlerta}
GET    /api/alertas/tipo/{tipoRisco}
GET    /api/alertas/nivel/{nivelRisco}
PUT    /api/alertas/{id}
DELETE /api/alertas/{id}
```

### Abrigos

```http
POST   /api/abrigos
GET    /api/abrigos
GET    /api/abrigos/{id}
GET    /api/abrigos/regiao/{regiaoId}
GET    /api/abrigos/ativos
GET    /api/abrigos/com-vagas
PUT    /api/abrigos/{id}
DELETE /api/abrigos/{id}
```

### Recursos de Abrigo

```http
POST   /api/recursos-abrigos
GET    /api/recursos-abrigos
GET    /api/recursos-abrigos/{id}
GET    /api/recursos-abrigos/abrigo/{abrigoId}
GET    /api/recursos-abrigos/tipo/{tipoRecurso}
PUT    /api/recursos-abrigos/{id}
DELETE /api/recursos-abrigos/{id}
```

### Ocorrências

```http
POST   /api/ocorrencias
GET    /api/ocorrencias
GET    /api/ocorrencias/{id}
GET    /api/ocorrencias/usuario/{usuarioId}
GET    /api/ocorrencias/regiao/{regiaoId}
GET    /api/ocorrencias/alerta/{alertaId}
GET    /api/ocorrencias/status/{statusOcorrencia}
GET    /api/ocorrencias/tipo/{tipoOcorrencia}
PUT    /api/ocorrencias/{id}
DELETE /api/ocorrencias/{id}
```

### Histórico de Risco

```http
POST   /api/historicos-risco
GET    /api/historicos-risco
GET    /api/historicos-risco/regiao/{regiaoId}
GET    /api/historicos-risco/tipo/{tipoRisco}
GET    /api/historicos-risco/nivel/{nivelRisco}
DELETE /api/historicos-risco/regiao/{regiaoId}/data/{dataHoraCalculo}
```

## Exemplos de Requisições

### Cadastrar Ocorrência

```http
POST /api/ocorrencias
```

```json
{
  "titulo": "Foco de queimada próximo à área residencial",
  "descricao": "Foi identificado foco de fumaça próximo a residências da região monitorada.",
  "tipoOcorrencia": "QUEIMADA",
  "statusOcorrencia": "REGISTRADA",
  "usuarioId": 1,
  "regiaoMonitoradaId": 1,
  "alertaRiscoId": null
}
```

### Cadastrar Histórico de Risco

```http
POST /api/historicos-risco
```

```json
{
  "regiaoMonitoradaId": 1,
  "fonteEspacialId": null,
  "dataHoraCalculo": "2026-06-05T14:30:00",
  "tipoRisco": "QUEIMADA",
  "nivelRisco": "ALTO",
  "scoreRisco": 87.50,
  "temperatura": 39.20,
  "umidade": 22.00,
  "chuvaMm": 0.00,
  "nivelAgua": 12.00,
  "focoIncendioDetectado": true,
  "recomendacao": "Emitir alerta para moradores próximos e acionar equipe de resposta."
}
```

## Validação de Dados

A API utiliza **Spring Validation** para validar os dados recebidos nas requisições.

Exemplos de validações utilizadas:

* Campos obrigatórios com `@NotNull` e `@NotBlank`;
* Tamanho máximo de textos com `@Size`;
* Validação de e-mail com `@Email`;
* Valores numéricos mínimos e máximos com `@DecimalMin`, `@DecimalMax`, `@Min` e `@Max`.

Quando uma requisição inválida é enviada, a API retorna erro `400 Bad Request` com mensagem padronizada.

## Tratamento de Exceções

O projeto possui tratamento global de exceções por meio da classe `GlobalExceptionHandler`.

Exceções implementadas:

| Exceção                           | Código HTTP | Descrição                |
| --------------------------------- | ----------- | ------------------------ |
| `ResourceNotFoundException`       | 404         | Recurso não encontrado   |
| `BusinessException`               | 400         | Regra de negócio violada |
| `MethodArgumentNotValidException` | 400         | Erro de validação        |
| `Exception`                       | 500         | Erro interno inesperado  |

A estrutura de erro é padronizada por meio da classe `ErrorResponse`.

## HATEOAS

Os DTOs de resposta utilizam `RepresentationModel`, permitindo adicionar links relacionados aos recursos retornados.

Exemplo de retorno com HATEOAS:

```json
{
  "id": 1,
  "titulo": "Foco de queimada próximo à área residencial",
  "tipoOcorrencia": "QUEIMADA",
  "statusOcorrencia": "REGISTRADA",
  "_links": {
    "self": {
      "href": "http://localhost:8080/api/ocorrencias/1"
    }
  }
}
```

## Swagger / OpenAPI

A documentação da API foi configurada com **Swagger/OpenAPI** usando a biblioteca `springdoc-openapi`.

Com a aplicação em execução, acesse:

```txt
http://localhost:8080/swagger-ui/index.html
```

ou:

```txt
http://localhost:8080/swagger-ui.html
```

Endpoint JSON da documentação:

```txt
http://localhost:8080/v3/api-docs
```

## Banco de Dados H2

O projeto utiliza banco de dados em memória **H2** para facilitar os testes durante o desenvolvimento.

Console H2:

```txt
http://localhost:8080/h2-console
```

Configuração de conexão:

```txt
JDBC URL: jdbc:h2:mem:orbitguarddb
User: RM563734
Password: senha configurada no application.properties
```

## Como Executar o Projeto

### Pré-requisitos

Antes de executar o projeto, tenha instalado:

* Java 17
* Maven
* IntelliJ IDEA ou outra IDE Java
* Postman

### Passo a Passo

Clone o repositório:

```bash
git clone COLE_AQUI_O_LINK_DO_REPOSITORIO
```

Acesse a pasta do projeto:

```bash
cd orbitguard
```

Execute o projeto com Maven:

```bash
mvn spring-boot:run
```

Ou execute diretamente pela classe principal:

```txt
OrbitguardApplication.java
```

A aplicação será iniciada em:

```txt
http://localhost:8080
```

## Configuração do Maven

Principais dependências utilizadas no projeto:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>

<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>

<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-validation</artifactId>
</dependency>

<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-hateoas</artifactId>
</dependency>

<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-security</artifactId>
</dependency>

<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>2.8.17</version>
</dependency>
```

## Segurança

O projeto possui dependência do **Spring Security** configurada.

Durante a fase atual de desenvolvimento, os endpoints estão liberados para facilitar os testes via Postman, Swagger e H2 Console.

A aplicação está preparada para evoluir para autenticação/autorização com JWT, podendo proteger endpoints sensíveis e permitir login por usuário.

## Testes com Postman

Os testes da API foram realizados utilizando o **Postman**.

A collection foi organizada por módulos:

```txt
RegiaoMonitorada
Usuario
SensorIoT
LeituraSensor
AlertaRisco
Abrigo
RecursoAbrigo
Ocorrencia
HistoricoRisco
```

Cada módulo possui testes para operações como:

```txt
POST - Cadastrar
GET - Listar
GET - Buscar por ID
GET - Buscar por filtros
PUT - Atualizar
DELETE - Remover
```

## Fluxo Básico de Teste

Para testar a API corretamente, recomenda-se seguir esta ordem:

```txt
1. Cadastrar uma região monitorada
2. Cadastrar um usuário
3. Cadastrar um sensor IoT vinculado à região
4. Cadastrar uma leitura do sensor
5. Cadastrar um alerta de risco para a região
6. Cadastrar um abrigo vinculado à região
7. Cadastrar recursos para o abrigo
8. Cadastrar uma ocorrência
9. Cadastrar um histórico de risco
10. Consultar os dados pelo Swagger ou Postman
```

## Regras de Negócio

Algumas regras aplicadas no projeto:

* Uma região monitorada pode ter vários sensores;
* Um sensor pertence a uma única região;
* Uma leitura pertence a um único sensor;
* Uma região pode possuir vários alertas;
* Um abrigo pertence a uma região monitorada;
* Um abrigo pode possuir vários recursos;
* Uma ocorrência deve estar associada a um usuário e a uma região;
* Uma ocorrência pode estar associada opcionalmente a um alerta de risco;
* Um histórico de risco pertence a uma região;
* Um histórico de risco pode estar associado a uma fonte espacial;
* Não pode haver dois históricos de risco para a mesma região na mesma data e hora de cálculo.

## Tipos de Risco

O sistema utiliza enumeração para os tipos de risco:

```txt
ENCHENTE
QUEIMADA
CALOR_EXTREMO
DESLIZAMENTO
SECA
```

## Níveis de Risco

O sistema utiliza enumeração para os níveis de risco:

```txt
BAIXO
MODERADO
ALTO
CRITICO
```

## Status de Ocorrência

```txt
REGISTRADA
EM_ATENDIMENTO
RESOLVIDA
CANCELADA
```

## Status de Alerta

```txt
ABERTO
EM_ANALISE
RESOLVIDO
CANCELADO
```

## Possíveis Fontes Espaciais

O OrbitGuard foi pensado para utilizar dados de fontes espaciais e climáticas, como:

| Fonte          | Uso no Projeto                                                            |
| -------------- | ------------------------------------------------------------------------- |
| NASA POWER     | Dados climáticos globais, como temperatura, umidade, precipitação e vento |
| NASA FIRMS     | Dados de focos de incêndio e queimadas                                    |
| NASA Earthdata | Dados de observação da Terra                                              |
| ESA            | Dados espaciais e ambientais da Agência Espacial Europeia                 |

## Proposta de Evolução

Futuramente, o projeto pode evoluir com:

* Integração real com API da NASA POWER;
* Integração com NASA FIRMS para focos de incêndio;
* Dashboard web ou mobile;
* Autenticação JWT completa;
* Deploy em nuvem;
* Integração com sensores IoT reais;
* Cálculo automático de score de risco;
* Geração automática de alertas;
* Notificações para usuários;
* Relatórios gerenciais.

## Requisitos Atendidos da Disciplina Java Advanced

| Requisito                          | Status                  |
| ---------------------------------- | ----------------------- |
| API REST com Java e Spring Boot    | Implementado            |
| Organização em camadas             | Implementado            |
| Endpoints com verbos HTTP corretos | Implementado            |
| HTTP Status Code                   | Implementado            |
| Spring Data JPA                    | Implementado            |
| JpaRepository                      | Implementado            |
| CRUD completo                      | Implementado            |
| DTOs e Java Records                | Implementado            |
| Validação com Spring Validation    | Implementado            |
| Tratamento de exceções             | Implementado            |
| HATEOAS                            | Implementado            |
| Lombok                             | Implementado            |
| Spring Boot DevTools               | Implementado            |
| Modelagem com múltiplas tabelas    | Implementado            |
| Chave composta                     | Implementado            |
| Embedded                           | Implementado            |
| Swagger/OpenAPI                    | Implementado            |
| Spring Security                    | Configurado             |
| JWT                                | Planejado como evolução |
| Deploy público                     | Pendente                |
| README completo                    | Implementado            |

## Links do Projeto

| Item                  | Link                                                                         |
|-----------------------|------------------------------------------------------------------------------|
| Repositório GitHub    | https://github.com/EnzoMMaciel10/orbitguard                                  |
| Swagger Local         | http://localhost:8080/swagger-ui/index.html                                  |
| H2 Console            | http://localhost:8080/h2-console                                             |
| Vídeo de Apresentação | COLE_AQUI_O_LINK_DO_VIDEO                                                    |
| Vídeo Pitch           | COLE_AQUI_O_LINK_DO_PITCH                                                    |
| Deploy Público        | https://orbitguard-production.up.railway.app                                 |
| Swagger Público       | https://orbitguard-production.up.railway.app/swagger-ui/index.html            |

## Integrantes

| Nome                      | RM     | Turma  |
|---------------------------|--------|--------|
| Enzo Monteiro Maciel      | 563734 | 2TDSPO |
| Matheus de Almeida SOusa  | 563557 | 2TDSPO |
| Gabriel Cabral Mendes Mariano | 563230 | 2TDSPO |


## Licença

Projeto acadêmico desenvolvido exclusivamente para fins educacionais.
