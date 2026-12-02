 <h1 align="center" style="color:red;">
    🏋️‍♂️ Academia 🏋️‍♀️
</h1>
<p align="center">
  <img src="https://svg-banners.vercel.app/api?type=origin&text1=Academia%20API&text2=Java%20%7C%20Spring%20Boot%20%7C%20Railway&width=900&height=250" />
</p>




## Projeto desenvolvido para conclusão do Santander Dev Week com parceria DIO.me 
Este sistema foi construído em Java, utilizando Spring Boot, Maven como gerenciador de dependências e H2 Database durante o desenvolvimento.

Trata-se de uma API Restful que permite aos alunos de uma academia consultar:

> Em quais categorias estão matriculados

> Os dias e horários das aulas

> O professor responsável por cada categoria

O objetivo é demonstrar domínio em backend Java, modelagem de dados, boas práticas de API e documentação.

## 🚀 Tecnologias utilizadas

![Java](https://img.shields.io/badge/Java-17-ff8c00?style=plastic&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.0-00ff7f?style=plastic&logo=springboot)
![Copilot](https://img.shields.io/badge/Copilot-AI_Assistant-00ffff?style=plastic&logo=microsoft)
![Maven](https://img.shields.io/badge/Maven-3.8.6-ff1493?style=plastic&logo=apachemaven)
![MySQL](https://img.shields.io/badge/Postgres-9.0-1e90ff?style=plastic&logo=mysql)
![Railway](https://img.shields.io/badge/Railway-Deploy-9400d3?style=plastic&logo=railway)

```mermaid
%%{init: {
  "theme": "base",
  "themeVariables": {
    "background": "#FFFFFF",
    "primaryColor": "#F8F9FA",
    "primaryTextColor": "#111111",
    "primaryBorderColor": "#2D3748",
    "lineColor": "#000000",
    "secondaryColor": "#E9ECEF",
    "tertiaryColor": "#DEE2E6",
    "fontSize": "16px"
  }
}}%%

classDiagram

class Pessoa {
 <<Abstract>>
 - String cpf
 - String nome
 - String email
 - Perfil perfil
 - String endereco
 - String telefone
}

class Aluno {
 - Integer id
 - String senha
}

class Funcionario {
 - Integer id
 - String senha
 - String profissao
 - String categoria
}

class Matricula {
 - Integer id
 - Plano plano
 - LocalDate dataMatricula
 - LocalDate dataExpiracao
 - StatusMatricula status
}

class Pagamento {
 - UUID id
 - LocalDate dataVencimento
 - LocalDate dataPagamento
 - StatusPagamento status
}

class Aula {
 - Integer id
 - String nome
 - Turno turno
}

class Turma {
 - Integer id
 - String nome
 - Integer capacidadeMaxima
 - Integer vagasDisponiveis
}

class Itinerario {
 - String codigo
 - DiaSemana diaSemana
 - LocalTime horarioInicio
 - LocalTime horarioFim
}

class InscricaoTurma {
 - Long id
 - LocalDate dataInscricao
 - StatusInscricao status
}

class AulaFuncionario {
 - Long id
 - LocalDate dataInicio
 - LocalDate dataFim
 - Boolean responsavel
}

class Perfil {
 <<Enumeration>>
 ROLE_USER
 ROLE_ADMIN
 ROLE_FUNCIONARIO
}

class Plano {
 <<Enumeration>>
 MENSAL
 SEMESTRAL
 ANUAL
}

class Turno {
 <<Enumeration>>
 DIA
 NOITE
}

class DiaSemana {
 <<Enumeration>>
 SEGUNDA
 TERCA
 QUARTA
 QUINTA
 SEXTA
}

class StatusPagamento {
 <<Enumeration>>
 PAGO
 PENDENTE
 ATRASADO
}

class StatusMatricula {
 <<Enumeration>>
 ATIVA
 SUSPENSA
 CANCELADA
 VENCIDA
}

class StatusInscricao {
 <<Enumeration>>
 ATIVA
 TRANCADA
 CANCELADA
 CONCLUIDA
}

Pessoa <|-- Aluno
Pessoa <|-- Funcionario

Aluno "1" --> "N" Matricula : possui

Matricula "1" --> "N" Pagamento : gera

Matricula "1" --> "N" InscricaoTurma : realiza
Turma "1" --> "N" InscricaoTurma : recebe

Turma "N" --> "1" Aula : pertence

Turma "1" --> "N" Itinerario : possui

Aula "1" --> "N" AulaFuncionario : possui
Funcionario "1" --> "N" AulaFuncionario : ministra

Pessoa --> Perfil
Matricula --> Plano
Matricula --> StatusMatricula
Pagamento --> StatusPagamento
Aula --> Turno
Itinerario --> DiaSemana
InscricaoTurma --> StatusInscricao

class Pessoa fill:#F8F9FA,stroke:#000000,stroke-width:2px,color:#000000
class Aluno fill:#F8F9FA,stroke:#000000,stroke-width:2px,color:#000000
class Funcionario fill:#F8F9FA,stroke:#000000,stroke-width:2px,color:#000000
class Matricula fill:#F8F9FA,stroke:#000000,stroke-width:2px,color:#000000
class Pagamento fill:#F8F9FA,stroke:#000000,stroke-width:2px,color:#000000
class Aula fill:#F8F9FA,stroke:#000000,stroke-width:2px,color:#000000
class Turma fill:#F8F9FA,stroke:#000000,stroke-width:2px,color:#000000
class Itinerario fill:#F8F9FA,stroke:#000000,stroke-width:2px,color:#000000
class InscricaoTurma fill:#F8F9FA,stroke:#000000,stroke-width:2px,color:#000000
class AulaFuncionario fill:#F8F9FA,stroke:#000000,stroke-width:2px,color:#000000

class Perfil fill:#D6EAF8,stroke:#000000,color:#000000
class Plano fill:#D6EAF8,stroke:#000000,color:#000000
class Turno fill:#D6EAF8,stroke:#000000,color:#000000
class DiaSemana fill:#D6EAF8,stroke:#000000,color:#000000
class StatusPagamento fill:#D6EAF8,stroke:#000000,color:#000000
class StatusMatricula fill:#D6EAF8,stroke:#000000,color:#000000
class StatusInscricao fill:#D6EAF8,stroke:#000000,color:#000000

```
