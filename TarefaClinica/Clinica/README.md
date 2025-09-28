# Sistema de Atendimento da Clínica Universitária

Este projeto implementa um sistema de gerenciamento de fila de pacientes para uma clínica universitária, demonstrando o uso prático das estruturas de dados **Fila (Queue)** e **Lista (List)** em Java.

## 📋 Objetivos

- Praticar conceitos de Fila (Queue) e Lista (List)
- Implementar operações de inserção, remoção e consulta
- Simular o fluxo de atendimento de uma clínica universitária

## 🏗️ Estrutura do Projeto

### Classes Implementadas

1. **`Paciente.java`** - Representa um paciente da clínica
   - Atributos: nome, idade, motivo da consulta
   - Métodos: getters, setters, toString, equals, hashCode

2. **`FilaDePacientes.java`** - Implementa uma fila FIFO (First In, First Out)
   - Operações principais:
     - `enqueue()` - Adiciona paciente ao final da fila
     - `dequeue()` - Remove paciente do início da fila
     - `peek()` - Consulta próximo paciente sem removê-lo
   - Funcionalidades extras:
     - Redimensionamento automático do array
     - Exibição da fila de espera
     - Controle de tamanho e estado vazio

3. **`ListaDeAtendidos.java`** - Gerencia pacientes já atendidos
   - Operações principais:
     - `adicionarAtendido()` - Adiciona paciente à lista
     - `exibirAtendidos()` - Lista todos os pacientes atendidos
     - `pesquisarPaciente()` - Busca se paciente foi atendido
   - Funcionalidades extras:
     - Estatísticas de atendimento
     - Pesquisa detalhada de pacientes
     - Cálculo de idade média

4. **`App.java`** - Programa principal que simula o fluxo da clínica

## 🚀 Como Executar

### Pré-requisitos
- Java JDK 8 ou superior instalado

### Compilação e Execução
```bash
# Navegar para o diretório do projeto
cd Clinica

# Compilar todas as classes
javac src/*.java

# Executar o programa
java -cp src App
```

## 📊 Funcionalidades Demonstradas

### Simulação Completa
O programa principal executa uma simulação completa que inclui:

1. **Inserção de 5 pacientes** na fila de espera
2. **Atendimento de 3 pacientes** (movidos da fila para lista de atendidos)
3. **Consulta do próximo paciente** a ser atendido
4. **Exibição da lista completa** de pacientes atendidos
5. **Pesquisa de pacientes** específicos
6. **Estatísticas de atendimento** com idade média e motivos mais comuns

## 🎯 Conceitos Demonstrados

### Estrutura de Dados - Fila (Queue)
- **FIFO (First In, First Out)**: Primeiro a entrar, primeiro a sair
- **Operações fundamentais**:
  - Enqueue: Adicionar elemento ao final
  - Dequeue: Remover elemento do início
  - Peek: Consultar elemento do início sem remover

### Estrutura de Dados - Lista (List)
- **Armazenamento sequencial** de elementos
- **Operações de busca** e **inserção**
- **Travessia** e **exibição** de elementos

### Implementação Técnica
- **Array circular** para eficiência na fila
- **Redimensionamento automático** quando necessário
- **Tratamento de exceções** para casos especiais
- **Validação de entrada** e **mensagens informativas**

## 🔧 Extensões Possíveis

- Interface gráfica para visualização
- Persistência de dados em arquivo
- Sistema de prioridades para pacientes
- Relatórios de atendimento por período
- Integração com banco de dados

## 📚 Aprendizados

Este projeto demonstra na prática:
- Implementação de estruturas de dados fundamentais
- Princípios de programação orientada a objetos
- Tratamento de exceções e validação de dados
- Organização de código em classes especializadas
- Simulação de sistemas reais com estruturas de dados
