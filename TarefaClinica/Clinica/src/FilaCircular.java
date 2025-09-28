public class FilaCircular {
    private Paciente[] fila;
    private int inicio;
    private int fim;
    private int tamanho;
    private int capacidade;
    
    public FilaCircular(int capacidade) {
        this.capacidade = capacidade;
        this.fila = new Paciente[capacidade];
        this.inicio = 0;
        this.fim = -1;
        this.tamanho = 0;
    }
    
    public FilaCircular() {
        this(10);
    }
    
    public void enqueue(Paciente paciente) {
        if (paciente == null) {
            throw new IllegalArgumentException("Paciente não pode ser nulo");
        }
        
        if (isFull()) {
            throw new IllegalStateException("Fila circular está cheia. Capacidade: " + capacidade);
        }
        
        fim = (fim + 1) % capacidade;
        fila[fim] = paciente;
        tamanho++;
        
        System.out.println("Paciente " + paciente.getNome() + " adicionado à fila circular.");
    }
    
    public Paciente dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Fila circular está vazia. Não há pacientes para atender.");
        }
        
        Paciente pacienteAtendido = fila[inicio];
        fila[inicio] = null;
        inicio = (inicio + 1) % capacidade;
        tamanho--;
        
        System.out.println("Paciente " + pacienteAtendido.getNome() + " foi chamado para atendimento.");
        return pacienteAtendido;
    }
    
    public Paciente peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Fila circular está vazia. Não há pacientes na fila.");
        }
        
        return fila[inicio];
    }
    
    public boolean isEmpty() {
        return tamanho == 0;
    }
    
    public boolean isFull() {
        return tamanho == capacidade;
    }
    
    public int size() {
        return tamanho;
    }
    
    public int getCapacidade() {
        return capacidade;
    }
    
    public void exibirFila() {
        if (isEmpty()) {
            System.out.println("Fila circular está vazia.");
            return;
        }
        
        System.out.println("\n=== FILA CIRCULAR ===");
        System.out.println("Capacidade: " + capacidade + " | Ocupados: " + tamanho + " | Livres: " + (capacidade - tamanho));
        System.out.println("Início: " + inicio + " | Fim: " + fim);
        System.out.println("Ordem de atendimento:");
        
        int posicao = 1;
        for (int i = 0; i < tamanho; i++) {
            int indice = (inicio + i) % capacidade;
            System.out.println(posicao + ". " + fila[indice]);
            posicao++;
        }
        System.out.println("====================\n");
    }
    
    public void exibirArrayCompleto() {
        System.out.println("\n=== ARRAY INTERNO DA FILA CIRCULAR ===");
        System.out.println("Capacidade: " + capacidade + " | Tamanho: " + tamanho);
        System.out.println("Início: " + inicio + " | Fim: " + fim);
        
        for (int i = 0; i < capacidade; i++) {
            String status = "";
            if (i == inicio && i == fim) {
                status = " [INÍCIO/FIM]";
            } else if (i == inicio) {
                status = " [INÍCIO]";
            } else if (i == fim) {
                status = " [FIM]";
            }
            
            if (fila[i] != null) {
                System.out.println("[" + i + "] " + fila[i] + status);
            } else {
                System.out.println("[" + i + "] VAZIO" + status);
            }
        }
        System.out.println("=====================================\n");
    }
    
    public void exibirEstatisticas() {
        System.out.println("\n=== ESTATÍSTICAS DA FILA CIRCULAR ===");
        System.out.println("Capacidade total: " + capacidade);
        System.out.println("Pacientes na fila: " + tamanho);
        System.out.println("Posições livres: " + (capacidade - tamanho));
        System.out.println("Taxa de ocupação: " + String.format("%.1f", (tamanho * 100.0 / capacidade)) + "%");
        System.out.println("Início: " + inicio + " | Fim: " + fim);
        
        if (!isEmpty()) {
            double idadeMedia = 0;
            int contador = 0;
            for (int i = 0; i < tamanho; i++) {
                int indice = (inicio + i) % capacidade;
                idadeMedia += fila[indice].getIdade();
                contador++;
            }
            if (contador > 0) {
                idadeMedia /= contador;
                System.out.println("Idade média na fila: " + String.format("%.1f", idadeMedia) + " anos");
            }
        }
        System.out.println("=====================================\n");
    }
    
    public void limpar() {
        for (int i = 0; i < capacidade; i++) {
            fila[i] = null;
        }
        inicio = 0;
        fim = -1;
        tamanho = 0;
        System.out.println("Fila circular foi limpa.");
    }
    
    public void redimensionar(int novaCapacidade) {
        if (novaCapacidade < tamanho) {
            throw new IllegalArgumentException("Nova capacidade deve ser maior ou igual ao tamanho atual");
        }
        
        Paciente[] novaFila = new Paciente[novaCapacidade];
        
        for (int i = 0; i < tamanho; i++) {
            int indiceOriginal = (inicio + i) % capacidade;
            novaFila[i] = fila[indiceOriginal];
        }
        
        fila = novaFila;
        capacidade = novaCapacidade;
        inicio = 0;
        fim = tamanho - 1;
        
        System.out.println("Fila circular redimensionada para " + capacidade + " posições.");
    }
}
