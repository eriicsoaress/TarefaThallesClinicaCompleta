public class FilaDePacientes {
    private Paciente[] fila;
    private int inicio;
    private int fim;
    private int tamanho;
    private static final int CAPACIDADE_INICIAL = 10;
    
    public FilaDePacientes() {
        this.fila = new Paciente[CAPACIDADE_INICIAL];
        this.inicio = 0;
        this.fim = -1;
        this.tamanho = 0;
    }
    
    public void enqueue(Paciente paciente) {
        if (paciente == null) {
            throw new IllegalArgumentException("Paciente não pode ser nulo");
        }
        
        if (tamanho == fila.length) {
            redimensionar();
        }
        
        fim = (fim + 1) % fila.length;
        fila[fim] = paciente;
        tamanho++;
        
        System.out.println("Paciente " + paciente.getNome() + " adicionado à fila de espera.");
    }
    
    public Paciente dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Fila está vazia. Não há pacientes para atender.");
        }
        
        Paciente pacienteAtendido = fila[inicio];
        fila[inicio] = null;
        inicio = (inicio + 1) % fila.length;
        tamanho--;
        
        System.out.println("Paciente " + pacienteAtendido.getNome() + " foi chamado para atendimento.");
        return pacienteAtendido;
    }
    
    public Paciente peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Fila está vazia. Não há pacientes na fila.");
        }
        
        return fila[inicio];
    }
    
    public boolean isEmpty() {
        return tamanho == 0;
    }
    
    public int size() {
        return tamanho;
    }
    
    public void exibirFila() {
        if (isEmpty()) {
            System.out.println("Fila de espera está vazia.");
            return;
        }
        
        System.out.println("\n=== FILA DE ESPERA ===");
        System.out.println("Total de pacientes aguardando: " + tamanho);
        System.out.println("Ordem de atendimento:");
        
        int posicao = 1;
        for (int i = 0; i < tamanho; i++) {
            int indice = (inicio + i) % fila.length;
            System.out.println(posicao + ". " + fila[indice]);
            posicao++;
        }
        System.out.println("======================\n");
    }
    
    private void redimensionar() {
        Paciente[] novaFila = new Paciente[fila.length * 2];
        
        for (int i = 0; i < tamanho; i++) {
            int indice = (inicio + i) % fila.length;
            novaFila[i] = fila[indice];
        }
        
        fila = novaFila;
        inicio = 0;
        fim = tamanho - 1;
        
        System.out.println("Fila redimensionada para " + fila.length + " posições.");
    }
    
    public void limpar() {
        for (int i = 0; i < fila.length; i++) {
            fila[i] = null;
        }
        inicio = 0;
        fim = -1;
        tamanho = 0;
        System.out.println("Fila de espera foi limpa.");
    }
}