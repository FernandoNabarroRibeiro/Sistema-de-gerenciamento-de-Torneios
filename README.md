# Gerenciador de Campeonatos

Sistema de gerenciamento de campeonatos esportivos desenvolvido em **Java**, utilizando Programação Orientada a Objetos (POO).

O projeto permite cadastrar equipes, organizar campeonatos, registrar partidas e resultados, além de gerar classificações com estatísticas de desempenho das equipes.

## Objetivo

Foi desenvolvido como projeto prático de estudos, com o objetivo de aplicar conceitos de Java e Programação Orientada a Objetos na construção de um sistema funcional executado pelo terminal.

## Funcionalidades

- **Cadastro de equipes:** criação e gerenciamento de equipes.
- **Cadastro de campeonatos:** criação de campeonatos com diferentes modalidades esportivas.
- **Associação de equipes:** permite adicionar equipes aos campeonatos.
- **Registro de partidas:** seleção de duas equipes participantes de um campeonato para criar uma partida.
- **Registro de resultados:** lançamento dos gols de cada equipe.
- **Classificação automática:** cálculo das estatísticas e pontuação das equipes.
- **Separação por campeonato:** cada campeonato possui suas próprias partidas e classificação.

## Sistema de pontuação

O sistema utiliza a seguinte regra:

| Resultado | Pontos |
|---|---:|
| Vitória | 3 |
| Empate | 1 |
| Derrota | 0 |

A classificação também apresenta:
- Vitórias;
- Empates;
- Derrotas;
- Gols marcados;
- Gols sofridos;
- Saldo de gols.

## Conceitos aplicados

Durante o desenvolvimento foram utilizados conceitos importantes da Programação Orientada a Objetos:

- Classes e objetos;
- Encapsulamento;
- Construtores;
- Métodos e atributos;
- Associação entre classes;
- Enumerações
- Collections (`List` e `ArrayList`);
- Validação de dados;
- Tratamento de exceções;
- Separação de responsabilidades em classes de serviço.

## Estrutura do projeto

```text
Arena/
├── src/
│   ├── Enumerações/
│   │   └── Modalidade.java
│   │
│   ├── Modelos/
│   │   ├── Campeonato.java
│   │   ├── Equipe.java
│   │   ├── Jogador.java
│   │   ├── Partida.java
│   │   └── EstatisticaEquipe.java
│   │
│   ├── Serviços/
│   │   └── ClassificacaoService.java
│   │
│   └── Saida/
│       ├── Main.java
│       └── Menu.java
│
└── README.md
```

## Tecnologias utilizadas

- Java
- IntelliJ IDEA
- Git e GitHub

## Como executar

1. Clone este repositório:

```bash
git clone URL_DO_REPOSITORIO
```

2. Abra o projeto no IntelliJ IDEA.
3. Verifique se o JDK está configurado.
4. Execute a classe `Main`.
5. Utilize o menu exibido no terminal para interagir com o sistema.

## Sobre o desenvolvimento

Este projeto representa uma etapa prática dos meus estudos em Java, permitindo colocar em prática conceitos de orientação a objetos, organização de código e desenvolvimento de sistemas.

O sistema foi desenvolvido com foco no aprendizado e na construção de uma base sólida para projetos futuros na área de desenvolvimento de software.

---

**Projeto desenvolvido para fins de estudo e portfólio.**