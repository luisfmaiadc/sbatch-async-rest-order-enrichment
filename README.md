<h1 align="center">sbatch-async-rest-order-enrichment</h1>

<p align="center" style="margin-bottom: 20;">
  <img src="https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 21" />
  <img src="https://img.shields.io/badge/spring-%236DB33F.svg?style=for-the-badge&logo=spring&logoColor=white" alt="Spring Boot 3" />
  <img src="https://img.shields.io/badge/Spring%20Batch-6DB33F?style=for-the-badge&logo=spring&logoColor=white" alt="Spring Batch" />
  <img src="https://img.shields.io/badge/mysql-%2300f.svg?style=for-the-badge&logo=mysql&logoColor=white" alt="MySQL" />
  <img src="https://img.shields.io/badge/jdbi-003545?style=for-the-badge&logo=databricks&logoColor=white" alt="JDBI" />
  <img src="https://img.shields.io/badge/apache%20maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven" />
</p>

<p align="center">
O <b>sbatch-async-rest-order-enrichment</b> é uma aplicação de processamento em lote desenvolvida com <b>Java 21</b>, <b>Spring Boot 3</b> e <b>Spring Batch</b>, responsável por <b>enriquecer pedidos via chamadas REST externas</b>, utilizando <b>processamento assíncrono</b>.
</p>

---

<h2>📌 Visão Geral</h2>

<p align="justify">
O projeto simula um pipeline de <b>enriquecimento de pedidos</b> em um cenário realista de integração externa, onde cada item precisa realizar uma chamada HTTP para uma <b>API de Análise de Risco</b>.
</p>

<p align="justify">
Para reproduzir um contexto próximo ao mundo real, a API Fake introduz uma <b>latência artificial de aproximadamente 25ms por requisição</b>, representando integrações comuns.
</p>

<p align="justify">
O principal foco técnico do projeto é demonstrar como o <b>processamento assíncrono no Spring Batch</b> pode <b>reduzir drasticamente o tempo total de execução</b> em workloads <b>I/O-bound</b>, maximizando throughput e eficiência.
</p>

---

<h2>🚀 Tecnologias Utilizadas</h2>

* **Java 21**
* **Spring Boot 3**
* **Spring Batch**
* **JDBI 3**
* **MySQL**
* **RestTemplate**
* **Apache Maven**

---

<h2>⚙️ Fluxo de Processamento (ETL)</h2>

O Job é estruturado em um único Step responsável por ler pedidos pendentes, enriquecê-los via REST e persistir os dados processados.

<h3>🔹 Leitura — Pedidos Pendentes</h3>

1. **Reader (`ItemReader + JDBI`)**  
   Realiza leitura paginada no banco de dados utilizando:
    * `@UseClasspathSqlLocator`
    * Paginação baseada em `chunkSize`
    * `Iterator` como buffer interno para reduzir consumo de memória

2. **SQL externo**
    * Consulta definida fora do código Java
    * Melhor organização e separação de responsabilidades

<h3>🔹 Processamento — Enriquecimento Assíncrono</h3>

1. **Processor (`AsyncItemProcessor`)**
* Executa chamadas REST em paralelo
* Evita bloqueio do pipeline por latência externa
* Processa múltiplos pedidos simultaneamente via pool de threads

2. **Chamada REST**
* GET /risk-analysis/{customerId}

3. **Regras aplicadas**
* Consulta pontuação de risco
* Atualiza entidade `Pedido`

<h3>🔹 Escrita — Persistência em Lote</h3>

1. **Writer (`AsyncItemWriter`)**
* Recebe `Future<Pedido>`
* Resolve os resultados assíncronos
* Persiste em lote via JDBI

2. **Persistência otimizada**
* Batch inserts
* Redução de round-trips ao banco
* Escrita eficiente para grandes volumes

---

<h2>🧵 API Fake — Simulação de Serviço Externo</h2>

A aplicação inclui um endpoint REST interno para simular um serviço real de análise de risco:

```java
@GetMapping("/risk-analysis/{customerId}")
public RiscoResponse analisarRisco(@PathVariable Integer customerId) throws InterruptedException {
 Thread.sleep(25);
 double pontuacao = new Random().nextDouble(10);
 return new RiscoResponse(pontuacao, pontuacao < 5.0);
}
```

<p align="justify"> Essa API permite testar o impacto de latência externa em processamento em lote e justificar o uso de paralelismo assíncrono. </p>

---

<h2>📊 Benchmark de Performance</h2>

Teste realizado com aproximadamente <b>15.000 registros</b>.

| Estratégia                             | Tempo Total    |
| -------------------------------------- | -------------- |
| Processamento síncrono (single-thread) | **6m40s906ms** |
| AsyncItemProcessor + Thread Pool       | **42s293ms**   |

<p align="justify"> 🚀 O uso de processamento assíncrono resultou em uma <b>redução superior a 9x no tempo total de execução</b>, evidenciando o ganho real em cenários com dependências externas. </p>

---

<h2>🏗️ Estrutura do Projeto</h2>

```bash
sbatch-async-rest-order-enrichment
│-- src/main/java/com/portfolio/luisfmdc/sbatch_async_rest_order_enrichment
│   ├── config/               # Configurações do Job, Step e Beans
│     ├── job/                # Definição do Job Spring Batch
│     ├── step/               # Step de enriquecimento
│     ├── reader/             # Reader paginado com JDBI
│     ├── processor/          # AsyncItemProcessor + REST enrichment
│     └── writer/             # AsyncItemWriter + persistência batch
│   ├── domain/               # Modelos de domínio (Pedido, RiscoResponse)
│   ├── repository/           # Repositórios JDBI
│   └── api/                  # API Fake de risco
│-- src/main/resources
│   ├── com/portfolio/luisfmdc/sbatch_async_rest_order_enrichment/repository/impl/PedidoRepositoryImpl/ # SQLs externos JDBI
│   ├── database/             # SQLs base
│     ├── create-database-and-table.sql
│     └── populate-order-table.sql
│   └── application.yaml
```

---

<h2>🛠️ Configuração e Execução</h2>

<h3>📌 Pré-requisitos</h3>

- Java 21
- Apache Maven
- MySQL Server rodando na porta 3306

<h3>🗄️ Configuração do Banco de Dados</h3>

<h4>🔐 Configuração de Credenciais via Variáveis de Ambiente</h4>

Antes de executar a aplicação, defina as variáveis de ambiente utilizadas para autenticação nos bancos de dados:
`APP_DATASOURCE_USERNAME`, `APP_DATASOURCE_PASSWORD`, `SPRING_DATASOURCE_USERNAME` e `SPRING_DATASOURCE_PASSWORD`.

<p align="justify">
Caso não sejam definidas, valores padrão (<code>root</code>) serão aplicados automaticamente para facilitar a execução local.
</p>

<h4>💾 Execute os scripts da pasta <code>database</code></h4>

- create-database-and-table.sql
- populate-order-table.sql


<h3>🚀 Executando o Job</h3>

```bash
git clone https://github.com/luisfmaiadc/sbatch-async-rest-order-enrichment.git
cd sbatch-async-rest-order-enrichment

mvn clean install
mvn spring-boot:run
```

---

<h2>📚 Aprendizados</h2>

<ul> 
  <li><b>Processamento assíncrono com Spring Batch:</b> Uso de <code>AsyncItemProcessor</code> e <code>AsyncItemWriter</code>.</li> 
  <li><b>Integração REST em Batch:</b> Enriquecimento de dados via chamadas HTTP externas.</li> 
  <li><b>Otimização para workloads I/O-bound:</b> Redução significativa do tempo total de execução.</li> 
  <li><b>Leitura paginada com JDBI:</b> SQL externo e uso de <code>Iterator</code> como buffer.</li> 
  <li><b>Thread Pool tuning:</b> Configuração baseada em hardware real.</li> <li><b>Análise prática de performance:</b> Comparação entre execução síncrona e assíncrona.</li> 
</ul>

---

<h2>🎯 Objetivo do Projeto</h2>

Este projeto foi desenvolvido com foco em consolidar conhecimentos avançados em Spring Batch, especialmente:

- Processamento assíncrono em Jobs
- Integração externa em pipelines ETL
- Arquitetura orientada a throughput
- Performance tuning para Batch

<hr/> 

<p align="center">Desenvolvido por <b>Luis Felipe Maia da Costa</b></p>