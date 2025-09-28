import java.util.ArrayList;
import java.util.List;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ListaDeAtendidos {
    private List<Paciente> pacientesAtendidos;
    
    public ListaDeAtendidos() {
        this.pacientesAtendidos = new ArrayList<>();
    }
    
    public void adicionarAtendido(Paciente paciente) {
        if (paciente == null) {
            throw new IllegalArgumentException("Paciente não pode ser nulo");
        }
        
        pacientesAtendidos.add(paciente);
        System.out.println("Paciente " + paciente.getNome() + " foi adicionado à lista de atendidos.");
    }
    
    public void exibirAtendidos() {
        if (pacientesAtendidos.isEmpty()) {
            System.out.println("\n=== LISTA DE ATENDIDOS ===");
            System.out.println("Nenhum paciente foi atendido ainda.");
            System.out.println("==========================\n");
            return;
        }
        
        System.out.println("\n=== LISTA DE PACIENTES ATENDIDOS ===");
        System.out.println("Total de pacientes atendidos: " + pacientesAtendidos.size());
        System.out.println("Ordem de atendimento:");
        
        for (int i = 0; i < pacientesAtendidos.size(); i++) {
            System.out.println((i + 1) + ". " + pacientesAtendidos.get(i));
        }
        System.out.println("=====================================\n");
    }
    
    public boolean pesquisarPaciente(String nomePaciente) {
        if (nomePaciente == null || nomePaciente.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do paciente não pode ser nulo ou vazio");
        }
        
        for (Paciente paciente : pacientesAtendidos) {
            if (paciente.getNome().equalsIgnoreCase(nomePaciente.trim())) {
                return true;
            }
        }
        return false;
    }
    
    public Paciente buscarPaciente(String nomePaciente) {
        if (nomePaciente == null || nomePaciente.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do paciente não pode ser nulo ou vazio");
        }
        
        for (Paciente paciente : pacientesAtendidos) {
            if (paciente.getNome().equalsIgnoreCase(nomePaciente.trim())) {
                return paciente;
            }
        }
        return null;
    }
    
    public void exibirPaciente(String nomePaciente) {
        Paciente paciente = buscarPaciente(nomePaciente);
        
        if (paciente != null) {
            System.out.println("\n=== INFORMAÇÕES DO PACIENTE ===");
            System.out.println("Nome: " + paciente.getNome());
            System.out.println("Idade: " + paciente.getIdade());
            System.out.println("Motivo da consulta: " + paciente.getMotivoConsulta());
            System.out.println("Status: ATENDIDO");
            System.out.println("===============================\n");
        } else {
            System.out.println("\nPaciente '" + nomePaciente + "' não foi encontrado na lista de atendidos.\n");
        }
    }
    
    public int getQuantidadeAtendidos() {
        return pacientesAtendidos.size();
    }
    
    public boolean isEmpty() {
        return pacientesAtendidos.isEmpty();
    }
    
    public List<Paciente> getPacientesAtendidos() {
        return new ArrayList<>(pacientesAtendidos);
    }
    
    public void limpar() {
        pacientesAtendidos.clear();
        System.out.println("Lista de pacientes atendidos foi limpa.");
    }
    
    public void exibirEstatisticas() {
        System.out.println("\n=== ESTATÍSTICAS DE ATENDIMENTO ===");
        System.out.println("Total de pacientes atendidos hoje: " + getQuantidadeAtendidos());
        
        if (!isEmpty()) {
            double idadeMedia = pacientesAtendidos.stream()
                    .mapToInt(Paciente::getIdade)
                    .average()
                    .orElse(0.0);
            
            int idadeMinima = pacientesAtendidos.stream()
                    .mapToInt(Paciente::getIdade)
                    .min()
                    .orElse(0);
            
            int idadeMaxima = pacientesAtendidos.stream()
                    .mapToInt(Paciente::getIdade)
                    .max()
                    .orElse(0);
            
            System.out.println("Idade média dos pacientes: " + String.format("%.1f", idadeMedia) + " anos");
            System.out.println("Faixa etária: " + idadeMinima + " - " + idadeMaxima + " anos");
            
            long normais = pacientesAtendidos.stream().filter(p -> p.getPrioridade() == Prioridade.NORMAL).count();
            long idosos = pacientesAtendidos.stream().filter(p -> p.getPrioridade() == Prioridade.IDOSO).count();
            long urgentes = pacientesAtendidos.stream().filter(p -> p.getPrioridade() == Prioridade.URGENTE).count();
            
            System.out.println("\nDistribuição por prioridade:");
            System.out.println("- Pacientes normais: " + normais + " (" + String.format("%.1f", (normais * 100.0 / getQuantidadeAtendidos())) + "%)");
            System.out.println("- Pacientes idosos (65+): " + idosos + " (" + String.format("%.1f", (idosos * 100.0 / getQuantidadeAtendidos())) + "%)");
            System.out.println("- Pacientes urgentes: " + urgentes + " (" + String.format("%.1f", (urgentes * 100.0 / getQuantidadeAtendidos())) + "%)");
            
            System.out.println("\nMotivos de consulta mais frequentes:");
            pacientesAtendidos.stream()
                    .collect(java.util.stream.Collectors.groupingBy(
                            Paciente::getMotivoConsulta,
                            java.util.stream.Collectors.counting()))
                    .entrySet()
                    .stream()
                    .sorted((e1, e2) -> Long.compare(e2.getValue(), e1.getValue()))
                    .forEach(entry -> System.out.println("- " + entry.getKey() + ": " + entry.getValue() + " paciente(s)"));
            
            System.out.println("\nTempo médio de atendimento estimado:");
            System.out.println("- Pacientes normais: 20-30 minutos");
            System.out.println("- Pacientes idosos: 30-45 minutos");
            System.out.println("- Pacientes urgentes: 10-15 minutos");
        }
        System.out.println("===================================\n");
    }
    
    public int contarPacientesAtendidos() {
        return pacientesAtendidos.size();
    }
    
    public double calcularMediaIdade() {
        if (isEmpty()) {
            return 0.0;
        }
        
        return pacientesAtendidos.stream()
                .mapToInt(Paciente::getIdade)
                .average()
                .orElse(0.0);
    }
    
    public Paciente encontrarPacienteMaisIdoso() {
        if (isEmpty()) {
            return null;
        }
        
        return pacientesAtendidos.stream()
                .max((p1, p2) -> Integer.compare(p1.getIdade(), p2.getIdade()))
                .orElse(null);
    }
    
    public void exibirRelatorioDiario() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("           RELATÓRIO DIÁRIO");
        System.out.println("=".repeat(50));
        
        int totalAtendidos = contarPacientesAtendidos();
        double mediaIdade = calcularMediaIdade();
        Paciente maisIdoso = encontrarPacienteMaisIdoso();
        
        System.out.println("📊 RESUMO DO DIA:");
        System.out.println("Total de pacientes atendidos: " + totalAtendidos);
        System.out.println("Média de idade: " + String.format("%.1f", mediaIdade) + " anos");
        
        if (maisIdoso != null) {
            System.out.println("Paciente mais idoso: " + maisIdoso.getNome() + " (" + maisIdoso.getIdade() + " anos)");
        } else {
            System.out.println("Paciente mais idoso: Nenhum paciente atendido");
        }
        
        System.out.println("=".repeat(50));
        System.out.println("Data/Hora: " + java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
        System.out.println("=".repeat(50) + "\n");
    }
    
    public void exportarRelatorioDiario() {
        try {
            String nomeArquivo = gerarNomeArquivo();
            String conteudo = gerarConteudoRelatorio();
            
            FileWriter arquivo = new FileWriter(nomeArquivo);
            arquivo.write(conteudo);
            arquivo.close();
            
            System.out.println("✅ Relatório diário exportado com sucesso!");
            System.out.println("📁 Arquivo salvo como: " + nomeArquivo);
            System.out.println("📍 Localização: " + System.getProperty("user.dir"));
            
        } catch (IOException e) {
            System.out.println("❌ Erro ao exportar relatório: " + e.getMessage());
        }
    }
    
    public void exportarRelatorioCompleto() {
        try {
            String nomeArquivo = gerarNomeArquivoCompleto();
            String conteudo = gerarConteudoRelatorioCompleto();
            
            FileWriter arquivo = new FileWriter(nomeArquivo);
            arquivo.write(conteudo);
            arquivo.close();
            
            System.out.println("✅ Relatório completo exportado com sucesso!");
            System.out.println("📁 Arquivo salvo como: " + nomeArquivo);
            System.out.println("📍 Localização: " + System.getProperty("user.dir"));
            
        } catch (IOException e) {
            System.out.println("❌ Erro ao exportar relatório completo: " + e.getMessage());
        }
    }
    
    private String gerarNomeArquivo() {
        LocalDateTime agora = LocalDateTime.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
        return "relatorio_diario_" + agora.format(formato) + ".txt";
    }
    
    private String gerarNomeArquivoCompleto() {
        LocalDateTime agora = LocalDateTime.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
        return "relatorio_completo_" + agora.format(formato) + ".txt";
    }
    
    private String gerarConteudoRelatorio() {
        StringBuilder conteudo = new StringBuilder();
        
        conteudo.append("=".repeat(50)).append("\n");
        conteudo.append("           RELATÓRIO DIÁRIO\n");
        conteudo.append("=".repeat(50)).append("\n");
        conteudo.append("SISTEMA DE ATENDIMENTO CLÍNICA UNIVERSITÁRIA\n");
        conteudo.append("=".repeat(50)).append("\n\n");
        
        int totalAtendidos = contarPacientesAtendidos();
        double mediaIdade = calcularMediaIdade();
        Paciente maisIdoso = encontrarPacienteMaisIdoso();
        
        conteudo.append("📊 RESUMO DO DIA:\n");
        conteudo.append("Total de pacientes atendidos: ").append(totalAtendidos).append("\n");
        conteudo.append("Média de idade: ").append(String.format("%.1f", mediaIdade)).append(" anos\n");
        
        if (maisIdoso != null) {
            conteudo.append("Paciente mais idoso: ").append(maisIdoso.getNome())
                   .append(" (").append(maisIdoso.getIdade()).append(" anos)\n");
        } else {
            conteudo.append("Paciente mais idoso: Nenhum paciente atendido\n");
        }
        
        conteudo.append("=".repeat(50)).append("\n");
        conteudo.append("Data/Hora: ").append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))).append("\n");
        conteudo.append("=".repeat(50)).append("\n");
        
        return conteudo.toString();
    }
    
    private String gerarConteudoRelatorioCompleto() {
        StringBuilder conteudo = new StringBuilder();
        
        conteudo.append("=".repeat(60)).append("\n");
        conteudo.append("        RELATÓRIO COMPLETO DE ATENDIMENTOS\n");
        conteudo.append("=".repeat(60)).append("\n");
        conteudo.append("SISTEMA DE ATENDIMENTO CLÍNICA UNIVERSITÁRIA\n");
        conteudo.append("=".repeat(60)).append("\n\n");
        
        conteudo.append("Data/Hora: ").append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))).append("\n");
        conteudo.append("Total de atendimentos: ").append(getQuantidadeAtendidos()).append("\n\n");
        
        if (!isEmpty()) {
            conteudo.append("--- RESUMO POR PRIORIDADE ---\n");
            for (Prioridade prioridade : Prioridade.values()) {
                List<Paciente> pacientesPrioridade = pacientesAtendidos.stream()
                        .filter(p -> p.getPrioridade() == prioridade)
                        .collect(java.util.stream.Collectors.toList());
                
                if (!pacientesPrioridade.isEmpty()) {
                    conteudo.append("\n").append(prioridade.getDescricao()).append(":\n");
                    pacientesPrioridade.forEach(p -> conteudo.append("  • ").append(p.getNome())
                           .append(" (").append(p.getIdade()).append(" anos) - ").append(p.getMotivoConsulta()).append("\n"));
                }
            }
            
            conteudo.append("\n--- ANÁLISE ESTATÍSTICA ---\n");
            double idadeMedia = pacientesAtendidos.stream().mapToInt(Paciente::getIdade).average().orElse(0.0);
            conteudo.append("Idade média: ").append(String.format("%.1f", idadeMedia)).append(" anos\n");
            
            long pacientesIdosos = pacientesAtendidos.stream().filter(p -> p.getIdade() >= 65).count();
            conteudo.append("Pacientes idosos (65+): ").append(pacientesIdosos).append(" (")
                   .append(String.format("%.1f", (pacientesIdosos * 100.0 / getQuantidadeAtendidos()))).append("%)\n");
            
            long pacientesCriancas = pacientesAtendidos.stream().filter(p -> p.getIdade() < 18).count();
            conteudo.append("Pacientes menores de 18 anos: ").append(pacientesCriancas).append(" (")
                   .append(String.format("%.1f", (pacientesCriancas * 100.0 / getQuantidadeAtendidos()))).append("%)\n");
            
            conteudo.append("\n--- DISTRIBUIÇÃO POR PRIORIDADE ---\n");
            long normais = pacientesAtendidos.stream().filter(p -> p.getPrioridade() == Prioridade.NORMAL).count();
            long idosos = pacientesAtendidos.stream().filter(p -> p.getPrioridade() == Prioridade.IDOSO).count();
            long urgentes = pacientesAtendidos.stream().filter(p -> p.getPrioridade() == Prioridade.URGENTE).count();
            
            conteudo.append("Pacientes normais: ").append(normais).append(" (")
                   .append(String.format("%.1f", (normais * 100.0 / getQuantidadeAtendidos()))).append("%)\n");
            conteudo.append("Pacientes idosos (65+): ").append(idosos).append(" (")
                   .append(String.format("%.1f", (idosos * 100.0 / getQuantidadeAtendidos()))).append("%)\n");
            conteudo.append("Pacientes urgentes: ").append(urgentes).append(" (")
                   .append(String.format("%.1f", (urgentes * 100.0 / getQuantidadeAtendidos()))).append("%)\n");
        }
        
        conteudo.append("\n").append("=".repeat(60)).append("\n");
        conteudo.append("Relatório gerado automaticamente pelo Sistema de Atendimento\n");
        conteudo.append("=".repeat(60)).append("\n");
        
        return conteudo.toString();
    }
    
    public void exibirRelatorioDetalhado() {
        System.out.println("\n=== RELATÓRIO DETALHADO DE ATENDIMENTOS ===");
        System.out.println("Data/Hora: " + java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
        System.out.println("Total de atendimentos: " + getQuantidadeAtendidos());
        
        if (!isEmpty()) {
            System.out.println("\n--- RESUMO POR PRIORIDADE ---");
            for (Prioridade prioridade : Prioridade.values()) {
                List<Paciente> pacientesPrioridade = pacientesAtendidos.stream()
                        .filter(p -> p.getPrioridade() == prioridade)
                        .collect(java.util.stream.Collectors.toList());
                
                if (!pacientesPrioridade.isEmpty()) {
                    System.out.println("\n" + prioridade.getDescricao() + ":");
                    pacientesPrioridade.forEach(p -> System.out.println("  • " + p.getNome() + " (" + p.getIdade() + " anos) - " + p.getMotivoConsulta()));
                }
            }
            
            System.out.println("\n--- ANÁLISE ESTATÍSTICA ---");
            double idadeMedia = pacientesAtendidos.stream().mapToInt(Paciente::getIdade).average().orElse(0.0);
            System.out.println("Idade média: " + String.format("%.1f", idadeMedia) + " anos");
            
            long pacientesIdosos = pacientesAtendidos.stream().filter(p -> p.getIdade() >= 65).count();
            System.out.println("Pacientes idosos (65+): " + pacientesIdosos + " (" + String.format("%.1f", (pacientesIdosos * 100.0 / getQuantidadeAtendidos())) + "%)");
            
            long pacientesCriancas = pacientesAtendidos.stream().filter(p -> p.getIdade() < 18).count();
            System.out.println("Pacientes menores de 18 anos: " + pacientesCriancas + " (" + String.format("%.1f", (pacientesCriancas * 100.0 / getQuantidadeAtendidos())) + "%)");
        }
        System.out.println("==========================================\n");
    }
}