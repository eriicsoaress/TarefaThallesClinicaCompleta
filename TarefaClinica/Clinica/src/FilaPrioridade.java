import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FilaPrioridade {
    private List<Paciente> fila;
    private int operacoesInserção;
    private int operacoesRemocao;
    
    public FilaPrioridade() {
        this.fila = new ArrayList<>();
        this.operacoesInserção = 0;
        this.operacoesRemocao = 0;
    }
    
    public void enqueue(Paciente paciente) {
        if (paciente == null) {
            throw new IllegalArgumentException("Paciente não pode ser nulo");
        }
        
        fila.add(paciente);
        ordenarPorPrioridade();
        operacoesInserção++;
        
        System.out.println("Paciente " + paciente.getNome() + " adicionado à fila de prioridade.");
        System.out.println("  → Idade: " + paciente.getIdade() + " anos");
        System.out.println("  → Urgente: " + (paciente.isUrgente() ? "SIM" : "NÃO"));
        System.out.println("  → Prioridade: " + paciente.getPrioridade().getDescricao());
    }
    
    public Paciente dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Fila de prioridade está vazia. Não há pacientes para atender.");
        }
        
        Paciente pacienteAtendido = fila.remove(0);
        operacoesRemocao++;
        
        System.out.println("Paciente " + pacienteAtendido.getNome() + " foi chamado para atendimento.");
        System.out.println("  → Idade: " + pacienteAtendido.getIdade() + " anos");
        System.out.println("  → Urgente: " + (pacienteAtendido.isUrgente() ? "SIM" : "NÃO"));
        System.out.println("  → Prioridade: " + pacienteAtendido.getPrioridade().getDescricao());
        
        return pacienteAtendido;
    }
    
    public Paciente peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Fila de prioridade está vazia. Não há pacientes na fila.");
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
            System.out.println("Fila de prioridade está vazia.");
            return;
        }
        
        System.out.println("\n=== FILA DE PRIORIDADE ===");
        System.out.println("Total de pacientes aguardando: " + fila.size());
        System.out.println("Ordem de atendimento (por prioridade):");
        
        for (int i = 0; i < fila.size(); i++) {
            Paciente paciente = fila.get(i);
            String statusUrgente = paciente.isUrgente() ? " [URGENTE]" : "";
            String statusIdoso = paciente.getIdade() >= 60 ? " [60+ ANOS]" : "";
            System.out.println((i + 1) + ". " + paciente + statusUrgente + statusIdoso);
        }
        System.out.println("==========================\n");
    }
    
    private void ordenarPorPrioridade() {
        Collections.sort(fila, (p1, p2) -> {
            int comparacaoPrioridade = Integer.compare(p2.getPrioridade().getValor(), p1.getPrioridade().getValor());
            if (comparacaoPrioridade != 0) {
                return comparacaoPrioridade;
            }
            
            if (p1.isUrgente() && !p2.isUrgente()) {
                return -1;
            }
            if (!p1.isUrgente() && p2.isUrgente()) {
                return 1;
            }
            
            if (p1.getIdade() >= 60 && p2.getIdade() < 60) {
                return -1;
            }
            if (p1.getIdade() < 60 && p2.getIdade() >= 60) {
                return 1;
            }
            
            return p1.getNome().compareTo(p2.getNome());
        });
    }
    
    public void exibirEstatisticas() {
        System.out.println("\n=== ESTATÍSTICAS DA FILA DE PRIORIDADE ===");
        System.out.println("Total de pacientes aguardando: " + fila.size());
        System.out.println("Operações de inserção realizadas: " + operacoesInserção);
        System.out.println("Operações de remoção realizadas: " + operacoesRemocao);
        
        if (!isEmpty()) {
            long pacientesUrgentes = fila.stream().filter(Paciente::isUrgente).count();
            long pacientesIdosos = fila.stream().filter(p -> p.getIdade() >= 60).count();
            long pacientesNormais = fila.stream().filter(p -> !p.isUrgente() && p.getIdade() < 60).count();
            
            System.out.println("\nDistribuição por critérios:");
            System.out.println("- Pacientes urgentes: " + pacientesUrgentes);
            System.out.println("- Pacientes 60+ anos: " + pacientesIdosos);
            System.out.println("- Pacientes normais: " + pacientesNormais);
            
            double idadeMedia = fila.stream().mapToInt(Paciente::getIdade).average().orElse(0.0);
            System.out.println("Idade média na fila: " + String.format("%.1f", idadeMedia) + " anos");
        }
        System.out.println("==========================================\n");
    }
    
    public void exibirAnaliseComplexidade() {
        System.out.println("\n=== ANÁLISE DE COMPLEXIDADE ALGORÍTMICA ===");
        System.out.println("Fila de Prioridade - Implementação com ArrayList");
        System.out.println("================================================");
        System.out.println("Operação de Inserção (enqueue):");
        System.out.println("  • Adicionar ao ArrayList: O(1)");
        System.out.println("  • Ordenar por prioridade: O(n log n)");
        System.out.println("  • COMPLEXIDADE TOTAL: O(n log n)");
        System.out.println();
        System.out.println("Operação de Remoção (dequeue):");
        System.out.println("  • Remover do início: O(n) - deslocamento de elementos");
        System.out.println("  • COMPLEXIDADE TOTAL: O(n)");
        System.out.println();
        System.out.println("Operação de Consulta (peek):");
        System.out.println("  • Acessar primeiro elemento: O(1)");
        System.out.println("  • COMPLEXIDADE TOTAL: O(1)");
        System.out.println();
        System.out.println("ESTATÍSTICAS ATUAIS:");
        System.out.println("  • Inserções realizadas: " + operacoesInserção);
        System.out.println("  • Remoções realizadas: " + operacoesRemocao);
        System.out.println("  • Total de operações: " + (operacoesInserção + operacoesRemocao));
        System.out.println("==============================================\n");
    }
    
    public void limpar() {
        fila.clear();
        operacoesInserção = 0;
        operacoesRemocao = 0;
        System.out.println("Fila de prioridade foi limpa.");
    }
    
    public List<Paciente> getFila() {
        return new ArrayList<>(fila);
    }
    
    public int getOperacoesInsercao() {
        return operacoesInserção;
    }
    
    public int getOperacoesRemocao() {
        return operacoesRemocao;
    }
}
