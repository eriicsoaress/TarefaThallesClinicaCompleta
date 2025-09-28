import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FilaPrioritaria {
    private List<Paciente> fila;
    
    public FilaPrioritaria() {
        this.fila = new ArrayList<>();
    }
    
    public void enqueue(Paciente paciente) {
        if (paciente == null) {
            throw new IllegalArgumentException("Paciente não pode ser nulo");
        }
        
        fila.add(paciente);
        ordenarPorPrioridade();
        
        System.out.println("Paciente " + paciente.getNome() + " (" + paciente.getPrioridade().getDescricao() + ") adicionado à fila de espera.");
    }
    
    public Paciente dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Fila está vazia. Não há pacientes para atender.");
        }
        
        Paciente pacienteAtendido = fila.remove(0);
        System.out.println("Paciente " + pacienteAtendido.getNome() + " (" + pacienteAtendido.getPrioridade().getDescricao() + ") foi chamado para atendimento.");
        return pacienteAtendido;
    }
    
    public Paciente peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Fila está vazia. Não há pacientes na fila.");
        }
        
        return fila.get(0);
    }
    
    public boolean isEmpty() {
        return fila.isEmpty();
    }
    
    public int size() {
        return fila.size();
    }
    
    public void exibirFila() {
        if (isEmpty()) {
            System.out.println("Fila de espera está vazia.");
            return;
        }
        
        System.out.println("\n=== FILA DE ESPERA (COM PRIORIDADES) ===");
        System.out.println("Total de pacientes aguardando: " + fila.size());
        System.out.println("Ordem de atendimento (por prioridade):");
        
        for (int i = 0; i < fila.size(); i++) {
            Paciente paciente = fila.get(i);
            System.out.println((i + 1) + ". " + paciente);
        }
        System.out.println("==========================================\n");
    }
    
    private void ordenarPorPrioridade() {
        Collections.sort(fila, (p1, p2) -> {
            int comparacaoPrioridade = Integer.compare(p2.getPrioridade().getValor(), p1.getPrioridade().getValor());
            if (comparacaoPrioridade != 0) {
                return comparacaoPrioridade;
            }
            return p1.getNome().compareTo(p2.getNome());
        });
    }
    
    public void exibirEstatisticasPrioridade() {
        if (isEmpty()) {
            System.out.println("Fila de espera está vazia.");
            return;
        }
        
        System.out.println("\n=== ESTATÍSTICAS DA FILA DE ESPERA ===");
        System.out.println("Total de pacientes aguardando: " + fila.size());
        
        long normais = fila.stream().filter(p -> p.getPrioridade() == Prioridade.NORMAL).count();
        long idosos = fila.stream().filter(p -> p.getPrioridade() == Prioridade.IDOSO).count();
        long urgentes = fila.stream().filter(p -> p.getPrioridade() == Prioridade.URGENTE).count();
        
        System.out.println("Distribuição por prioridade:");
        System.out.println("- Pacientes normais: " + normais);
        System.out.println("- Pacientes idosos (65+): " + idosos);
        System.out.println("- Pacientes urgentes: " + urgentes);
        
        double idadeMedia = fila.stream().mapToInt(Paciente::getIdade).average().orElse(0.0);
        System.out.println("Idade média na fila: " + String.format("%.1f", idadeMedia) + " anos");
        System.out.println("=====================================\n");
    }
    
    public void limpar() {
        fila.clear();
        System.out.println("Fila de espera foi limpa.");
    }
    
    public List<Paciente> getFila() {
        return new ArrayList<>(fila);
    }
}

