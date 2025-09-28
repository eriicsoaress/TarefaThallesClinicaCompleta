public class SimulacaoFilaPrioridade {
    public static void main(String[] args) throws Exception {
        System.out.println("==========================================");
        System.out.println("    SIMULAÇÃO FILA DE PRIORIDADE");
        System.out.println("   Análise de Complexidade Algorítmica");
        System.out.println("==========================================");
        
        FilaPrioridade filaPrioridade = new FilaPrioridade();
        ListaDeAtendidos listaAtendidos = new ListaDeAtendidos();
        
        System.out.println("\n🎯 OBJETIVO: Analisar complexidade de Fila de Prioridade");
        System.out.println("📋 REGRAS:");
        System.out.println("  • Pacientes 60+ anos têm prioridade");
        System.out.println("  • Casos urgentes (campo booleano) têm prioridade");
        System.out.println("  • Simulação com 10 pacientes variados");
        
        System.out.println("\n🏥 ETAPA 1: Criando 10 pacientes com diferentes características");
        System.out.println("=============================================================");
        
        Paciente[] pacientes = criarPacientesVariados();
        
        System.out.println("\n📥 ETAPA 2: Adicionando pacientes à fila de prioridade");
        System.out.println("=====================================================");
        
        for (Paciente paciente : pacientes) {
            filaPrioridade.enqueue(paciente);
            System.out.println("  → Posição na fila: " + (filaPrioridade.size()));
        }
        
        filaPrioridade.exibirFila();
        filaPrioridade.exibirEstatisticas();
        
        System.out.println("🩺 ETAPA 3: Atendendo pacientes por ordem de prioridade");
        System.out.println("======================================================");
        
        int totalAtendimentos = Math.min(7, filaPrioridade.size());
        for (int i = 1; i <= totalAtendimentos; i++) {
            System.out.println("\n--- Atendimento " + i + " ---");
            
            Paciente pacienteAtendido = filaPrioridade.dequeue();
            listaAtendidos.adicionarAtendido(pacienteAtendido);
            
            System.out.println("✅ Consulta realizada com sucesso!");
            
            if (i < totalAtendimentos && !filaPrioridade.isEmpty()) {
                Paciente proximo = filaPrioridade.peek();
                System.out.println("Próximo na fila: " + proximo.getNome() + 
                                 " (Idade: " + proximo.getIdade() + 
                                 ", Urgente: " + (proximo.isUrgente() ? "SIM" : "NÃO") + ")");
            }
        }
        
        System.out.println("\n📊 ETAPA 4: Análise de Complexidade Algorítmica");
        System.out.println("===============================================");
        filaPrioridade.exibirAnaliseComplexidade();
        
        System.out.println("📈 ETAPA 5: Relatório Final");
        System.out.println("===========================");
        
        System.out.println("\nEstado final da fila:");
        filaPrioridade.exibirFila();
        
        System.out.println("Pacientes atendidos:");
        listaAtendidos.exibirAtendidos();
        
        System.out.println("📋 RELATÓRIO DIÁRIO");
        System.out.println("===================");
        listaAtendidos.exibirRelatorioDiario();
        
        System.out.println("🎉 Simulação concluída com sucesso!");
        System.out.println("==========================================");
    }
    
    private static Paciente[] criarPacientesVariados() {
        System.out.println("Criando pacientes com diferentes idades e urgências...");
        
        Paciente[] pacientes = {
            new Paciente("Ana Silva", 25, "Consulta de rotina", false),
            new Paciente("João Santos", 45, "Dor de cabeça", true),
            new Paciente("Maria Oliveira", 30, "Exame de sangue", false),
            new Paciente("Pedro Costa", 70, "Pressão alta", false),
            new Paciente("Lucia Ferreira", 35, "Gripe", false),
            new Paciente("Carlos Mendes", 50, "Emergência cardíaca", true),
            new Paciente("Rosa Almeida", 80, "Dor no peito", false),
            new Paciente("Antonio Lima", 65, "Consulta de rotina", false),
            new Paciente("Fernanda Costa", 28, "Fratura no braço", true),
            new Paciente("Roberto Silva", 55, "Check-up anual", false)
        };
        
        System.out.println("✅ 10 pacientes criados com sucesso!");
        System.out.println("\nCaracterísticas dos pacientes:");
        for (int i = 0; i < pacientes.length; i++) {
            Paciente p = pacientes[i];
            System.out.println((i + 1) + ". " + p.getNome() + 
                             " (Idade: " + p.getIdade() + 
                             ", Urgente: " + (p.isUrgente() ? "SIM" : "NÃO") + 
                             ", Prioridade: " + p.getPrioridade().getDescricao() + ")");
        }
        
        return pacientes;
    }
}
