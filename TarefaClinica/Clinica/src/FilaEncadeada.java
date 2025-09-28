public class FilaEncadeada {
    private No inicio;
    private No fim;
    private int tamanho;
    
    public FilaEncadeada() {
        this.inicio = null;
        this.fim = null;
        this.tamanho = 0;
    }
    
    public void enqueue(Paciente paciente) {
        if (paciente == null) {
            throw new IllegalArgumentException("Paciente não pode ser nulo");
        }
        
        No novoNo = new No(paciente);
        
        if (isEmpty()) {
            inicio = novoNo;
            fim = novoNo;
        } else {
            fim.setProximo(novoNo);
            fim = novoNo;
        }
        
        tamanho++;
        System.out.println("Paciente " + paciente.getNome() + " adicionado à fila encadeada.");
    }
    
    public Paciente dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Fila encadeada está vazia. Não há pacientes para atender.");
        }
        
        Paciente pacienteAtendido = inicio.getPaciente();
        inicio = inicio.getProximo();
        
        if (inicio == null) {
            fim = null;
        }
        
        tamanho--;
        System.out.println("Paciente " + pacienteAtendido.getNome() + " foi chamado para atendimento.");
        return pacienteAtendido;
    }
    
    public Paciente peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Fila encadeada está vazia. Não há pacientes na fila.");
        }
        
        return inicio.getPaciente();
    }
    
    public boolean isEmpty() {
        return tamanho == 0;
    }
    
    public int size() {
        return tamanho;
    }
    
    public void exibirFila() {
        if (isEmpty()) {
            System.out.println("Fila encadeada está vazia.");
            return;
        }
        
        System.out.println("\n=== FILA ENCADEADA ===");
        System.out.println("Total de pacientes: " + tamanho);
        System.out.println("Ordem de atendimento:");
        
        No atual = inicio;
        int posicao = 1;
        while (atual != null) {
            System.out.println(posicao + ". " + atual);
            atual = atual.getProximo();
            posicao++;
        }
        System.out.println("=====================\n");
    }
    
    public void exibirEstrutura() {
        System.out.println("\n=== ESTRUTURA DA FILA ENCADEADA ===");
        System.out.println("Tamanho: " + tamanho);
        
        if (isEmpty()) {
            System.out.println("Fila vazia - sem nós");
            return;
        }
        
        System.out.println("Início: " + (inicio != null ? inicio.getPaciente().getNome() : "NULL"));
        System.out.println("Fim: " + (fim != null ? fim.getPaciente().getNome() : "NULL"));
        
        System.out.println("\nCadeia de nós:");
        No atual = inicio;
        int indice = 0;
        while (atual != null) {
            System.out.println("Nó " + indice + ": " + atual.getPaciente().getNome() + 
                           " -> " + (atual.getProximo() != null ? atual.getProximo().getPaciente().getNome() : "NULL"));
            atual = atual.getProximo();
            indice++;
        }
        System.out.println("===================================\n");
    }
    
    public void exibirEstatisticas() {
        System.out.println("\n=== ESTATÍSTICAS DA FILA ENCADEADA ===");
        System.out.println("Total de pacientes: " + tamanho);
        System.out.println("Nós na memória: " + tamanho);
        System.out.println("Memória estimada: " + (tamanho * 2) + " bytes (aprox.)");
        
        if (!isEmpty()) {
            double idadeMedia = 0;
            int contador = 0;
            No atual = inicio;
            while (atual != null) {
                idadeMedia += atual.getPaciente().getIdade();
                contador++;
                atual = atual.getProximo();
            }
            if (contador > 0) {
                idadeMedia /= contador;
                System.out.println("Idade média na fila: " + String.format("%.1f", idadeMedia) + " anos");
            }
            
            System.out.println("\nVantagens da Fila Encadeada:");
            System.out.println("- Sem limite de tamanho (cresce dinamicamente)");
            System.out.println("- Não desperdiça espaço de memória");
            System.out.println("- Inserção e remoção O(1)");
            System.out.println("- Não precisa redimensionar array");
        }
        System.out.println("=====================================\n");
    }
    
    public void limpar() {
        while (!isEmpty()) {
            dequeue();
        }
        System.out.println("Fila encadeada foi limpa.");
    }
    
    public boolean contem(Paciente paciente) {
        No atual = inicio;
        while (atual != null) {
            if (atual.getPaciente().equals(paciente)) {
                return true;
            }
            atual = atual.getProximo();
        }
        return false;
    }
    
    public void removerPaciente(String nomePaciente) {
        if (isEmpty()) {
            System.out.println("Fila encadeada está vazia.");
            return;
        }
        
        if (inicio.getPaciente().getNome().equals(nomePaciente)) {
            dequeue();
            System.out.println("Paciente " + nomePaciente + " removido do início da fila.");
            return;
        }
        
        No atual = inicio;
        while (atual.getProximo() != null) {
            if (atual.getProximo().getPaciente().getNome().equals(nomePaciente)) {
                No noRemover = atual.getProximo();
                atual.setProximo(noRemover.getProximo());
                
                if (noRemover == fim) {
                    fim = atual;
                }
                
                tamanho--;
                System.out.println("Paciente " + nomePaciente + " removido da fila.");
                return;
            }
            atual = atual.getProximo();
        }
        
        System.out.println("Paciente " + nomePaciente + " não encontrado na fila.");
    }
}
