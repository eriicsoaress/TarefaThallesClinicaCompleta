public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("==========================================");
        System.out.println("    SISTEMA DE ATENDIMENTO CLÍNICA");
        System.out.println("         COM SISTEMA DE PRIORIDADES");
        System.out.println("==========================================");
        
        FilaPrioritaria filaEspera = new FilaPrioritaria();
        ListaDeAtendidos listaAtendidos = new ListaDeAtendidos();
        
        System.out.println("\n🏥 Iniciando simulação do atendimento da clínica com prioridades...\n");
        
        System.out.println("📋 ETAPA 1: Adicionando pacientes com diferentes prioridades");
        System.out.println("==========================================================");
        
        Paciente paciente1 = new Paciente("Ana Silva", 25, "Consulta de rotina");
        Paciente paciente2 = new Paciente("João Santos", 45, "Dor de cabeça");
        Paciente paciente3 = new Paciente("Maria Oliveira", 30, "Exame de sangue");
        Paciente paciente4 = new Paciente("Pedro Costa", 70, "Pressão alta");
        Paciente paciente5 = new Paciente("Lucia Ferreira", 35, "Gripe");
        Paciente paciente6 = new Paciente("Carlos Mendes", 50, "Emergência cardíaca");
        Paciente paciente7 = new Paciente("Rosa Almeida", 80, "Dor no peito");
        
        filaEspera.enqueue(paciente1);
        filaEspera.enqueue(paciente2);
        filaEspera.enqueue(paciente3);
        filaEspera.enqueue(paciente4);
        filaEspera.enqueue(paciente5);
        filaEspera.enqueue(paciente6);
        filaEspera.enqueue(paciente7);
        
        filaEspera.exibirFila();
        filaEspera.exibirEstatisticasPrioridade();
        
        System.out.println("🩺 ETAPA 2: Atendendo pacientes por prioridade");
        System.out.println("==============================================");
        
        int atendimentos = Math.min(5, filaEspera.size());
        for (int i = 1; i <= atendimentos; i++) {
            System.out.println("\n--- Atendimento " + i + " ---");
            
            Paciente pacienteAtendido = filaEspera.dequeue();
            
            listaAtendidos.adicionarAtendido(pacienteAtendido);
            
            System.out.println("✅ Consulta realizada com sucesso!");
            
            if (i < atendimentos) {
                System.out.println("Próximo na fila: " + filaEspera.peek().getNome() + " (" + filaEspera.peek().getPrioridade().getDescricao() + ")");
            }
        }
        
        System.out.println("\n👀 ETAPA 3: Consultando próximo paciente");
        System.out.println("========================================");
        
        try {
            Paciente proximoPaciente = filaEspera.peek();
            System.out.println("Próximo paciente a ser atendido:");
            System.out.println("👤 " + proximoPaciente);
        } catch (IllegalStateException e) {
            System.out.println("❌ " + e.getMessage());
        }
        
        System.out.println("\n📊 ETAPA 4: Lista de pacientes atendidos");
        System.out.println("========================================");
        
        listaAtendidos.exibirAtendidos();
        
        System.out.println("🔍 DEMONSTRAÇÃO: Pesquisando pacientes atendidos");
        System.out.println("================================================");
        
        String nomePesquisa = "Carlos Mendes";
        if (listaAtendidos.pesquisarPaciente(nomePesquisa)) {
            System.out.println("✅ Paciente '" + nomePesquisa + "' foi atendido hoje.");
            listaAtendidos.exibirPaciente(nomePesquisa);
        } else {
            System.out.println("❌ Paciente '" + nomePesquisa + "' não foi atendido ainda.");
        }
        
        nomePesquisa = "Lucia Ferreira";
        if (listaAtendidos.pesquisarPaciente(nomePesquisa)) {
            System.out.println("✅ Paciente '" + nomePesquisa + "' foi atendido hoje.");
        } else {
            System.out.println("❌ Paciente '" + nomePesquisa + "' ainda está aguardando atendimento.");
        }
        
        System.out.println("📈 ESTADO FINAL DO SISTEMA");
        System.out.println("==========================");
        
        filaEspera.exibirFila();
        filaEspera.exibirEstatisticasPrioridade();
        listaAtendidos.exibirEstatisticas();
        
        System.out.println("📋 RELATÓRIO DETALHADO");
        System.out.println("=====================");
        listaAtendidos.exibirRelatorioDetalhado();
        
        System.out.println("📊 RELATÓRIO DIÁRIO FINAL");
        System.out.println("=========================");
        listaAtendidos.exibirRelatorioDiario();
        
        System.out.println("💾 EXPORTANDO RELATÓRIOS");
        System.out.println("========================");
        listaAtendidos.exportarRelatorioDiario();
        listaAtendidos.exportarRelatorioCompleto();
        
        System.out.println("🎉 Simulação concluída com sucesso!");
        System.out.println("==========================================");
    }
}