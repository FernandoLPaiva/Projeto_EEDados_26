# Sistema de Gerenciamento de Processos de uma Central de Atendimento com Prioridade

## Integrantes do Grupo

| Nome                    | RA            |
| ------------------------| ------------- |
| Fernando Leite Paiva    | 1430482323047 |


---

## Descrição do Problema

Imagine uma central de atendimento (hospital, prefeitura, banco ou suporte técnico) que precisa organizar digitalmente seus atendimentos.

Cada atendimento é tratado como um processo:

* Número do protocolo
* Nome do solicitante
* Tipo de serviço
* Nível de prioridade
* Data e hora de abertura

---

## Objetivo

Desenvolver um sistema em Java capaz de gerenciar atendimentos utilizando estruturas de dados, simulando um cenário real de mercado para analistas de sistemas.

---

## Funcionalidades

O sistema deve ser capaz de:

* Armazenar os processos abertos em um repositório dinâmico (VetorDinamico).
* Organizar os processos em uma pilha de atendimento padrão (LIFO).
* Oferecer um mecanismo de desfazer a última ação (undo) usando uma segunda pilha auxiliar.
* Priorizar atendimentos urgentes com uma pilha segmentada por nível de prioridade.

---

## Tecnologias Utilizadas

* Java

---

## Estrutura do Projeto

```
/src
  ├── VetorDinamico.java
  ├── Pilha.java
  ├── Processo.java
  ├── Main.java
```

---

## Observações

Este projeto foi desenvolvido como atividade acadêmica para aplicação prática de estruturas de dados em um cenário realista de sistemas de atendimento.
