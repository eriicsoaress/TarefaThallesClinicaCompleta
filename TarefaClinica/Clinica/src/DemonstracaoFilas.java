public class DemonstracaoFilas {
    public static void main(String[] args) throws Exception {
        System.out.println("==========================================");
        System.out.println("    DEMONSTRAÇÃO DE IMPLEMENTAÇÕES");
        System.out.println("         DE FILA EM JAVA");
        System.out.println("==========================================");
        
        System.out.println("\n🎯 Objetivo: Comparar 3 implementações de fila:");
        System.out.println("1. FilaPrioritaria (ArrayList com ordenação)");
        System.out.println("2. FilaCircular (Array circular otimizado)");
        System.out.println("3. FilaEncadeada (Lista encadeada)");
        
        System.out.println("\n🏥 Criando pacientes para teste...");
        
        Paciente[] pacientes = {
            new Paciente("Ana Silva", 25, "Consulta de rotina"),
            new Paciente("João Santos", 45, "Dor de cabeça"),
            new Paciente("Maria Oliveira", 30, "Exame de sangue"),
            new Paciente("Pedro Costa", 70, "Pressão alta"),
            new Paciente("Lucia Ferreira", 35, "Gripe"),
            new Paciente("Carlos Mendes", 50, "Emergência cardíaca"),
            new Paciente("Rosa Almeida", 80, "Dor no peito")
        };
        
        System.out.println("✅ " + pacientes.length + " pacientes criados com sucesso!");
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("📊 TESTE 1: FILA PRIORITÁRIA (ArrayList)");
        System.out.println("=".repeat(50));
        testarFilaPrioritaria(pacientes);
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("🔄 TESTE 2: FILA CIRCULAR (Array Circular)");
        System.out.println("=".repeat(50));
        testarFilaCircular(pacientes);
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("🔗 TESTE 3: FILA ENCADEADA (Linked List)");
        System.out.println("=".repeat(50));
        testarFilaEncadeada(pacientes);
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("📈 COMPARAÇÃO FINAL DAS IMPLEMENTAÇÕES");
        System.out.println("=".repeat(50));
        compararImplementacoes();
        
        System.out.println("🎉 Demonstração concluída com sucesso!");
        System.out.println("==========================================");
    }
    
    private static void testarFilaPrioritaria(Paciente[] pacientes) {
        System.out.println("🔄 Criando FilaPrioritaria...");
        FilaPrioritaria filaPrioritaria = new FilaPrioritaria();
        
        System.out.println("\n📥 Adicionando pacientes (com prioridades automáticas):");
        for (Paciente paciente : pacientes) {
            filaPrioritaria.enqueue(paciente);
        }
        
        filaPrioritaria.exibirFila();
        filaPrioritaria.exibirEstatisticasPrioridade();
        
        System.out.println("🩺 Atendendo 3 pacientes (por prioridade):");
        for (int i = 0; i < 3; i++) {
            try {
                Paciente atendido = filaPrioritaria.dequeue();
                System.out.println("✅ Atendido: " + atendido.getNome() + " (" + atendido.getPrioridade().getDescricao() + ")");
            } catch (Exception e) {
                System.out.println("❌ Erro: " + e.getMessage());
            }
        }
        
        System.out.println("\n📊 Estado final da FilaPrioritaria:");
        filaPrioritaria.exibirFila();
    }
    
    private static void testarFilaCircular(Paciente[] pacientes) {
        System.out.println("🔄 Criando FilaCircular (capacidade: 5)...");
        FilaCircular filaCircular = new FilaCircular(5);
        
        System.out.println("\n📥 Adicionando pacientes (limitado pela capacidade):");
        for (int i = 0; i < Math.min(5, pacientes.length); i++) {
            try {
                filaCircular.enqueue(pacientes[i]);
            } catch (Exception e) {
                System.out.println("❌ Erro ao adicionar " + pacientes[i].getNome() + ": " + e.getMessage());
            }
        }
        
        filaCircular.exibirFila();
        filaCircular.exibirArrayCompleto();
        filaCircular.exibirEstatisticas();
        
        System.out.println("🩺 Atendendo 2 pacientes:");
        for (int i = 0; i < 2; i++) {
            try {
                Paciente atendido = filaCircular.dequeue();
                System.out.println("✅ Atendido: " + atendido.getNome());
            } catch (Exception e) {
                System.out.println("❌ Erro: " + e.getMessage());
            }
        }
        
        System.out.println("\n📥 Adicionando mais pacientes (aproveitando espaço liberado):");
        try {
            filaCircular.enqueue(pacientes[5]);
            filaCircular.enqueue(pacientes[6]);
        } catch (Exception e) {
            System.out.println("❌ Erro: " + e.getMessage());
        }
        
        System.out.println("\n📊 Estado final da FilaCircular:");
        filaCircular.exibirFila();
        filaCircular.exibirArrayCompleto();
    }
    
    private static void testarFilaEncadeada(Paciente[] pacientes) {
        System.out.println("🔄 Criando FilaEncadeada...");
        FilaEncadeada filaEncadeada = new FilaEncadeada();
        
        System.out.println("\n📥 Adicionando todos os pacientes:");
        for (Paciente paciente : pacientes) {
            filaEncadeada.enqueue(paciente);
        }
        
        filaEncadeada.exibirFila();
        filaEncadeada.exibirEstrutura();
        filaEncadeada.exibirEstatisticas();
        
        System.out.println("🩺 Atendendo 4 pacientes:");
        for (int i = 0; i < 4; i++) {
            try {
                Paciente atendido = filaEncadeada.dequeue();
                System.out.println("✅ Atendido: " + atendido.getNome());
            } catch (Exception e) {
                System.out.println("❌ Erro: " + e.getMessage());
            }
        }
        
        System.out.println("\n🔍 Testando operações especiais da FilaEncadeada:");
        System.out.println("Pesquisando se contém 'Maria Oliveira': " + 
                          filaEncadeada.contem(new Paciente("Maria Oliveira", 30, "Exame de sangue")));
        
        System.out.println("Removendo 'Lucia Ferreira' da fila:");
        filaEncadeada.removerPaciente("Lucia Ferreira");
        
        System.out.println("\n📊 Estado final da FilaEncadeada:");
        filaEncadeada.exibirFila();
        filaEncadeada.exibirEstrutura();
    }
    
    private static void compararImplementacoes() {
        System.out.println("📊 COMPARAÇÃO DAS IMPLEMENTAÇÕES DE FILA:");
        System.out.println();
        
        System.out.println("🔄 FILA PRIORITÁRIA (ArrayList):");
        System.out.println("✅ Vantagens:");
        System.out.println("  • Ordenação automática por prioridade");
        System.out.println("  • Acesso rápido a elementos");
        System.out.println("  • Redimensionamento automático");
        System.out.println("❌ Desvantagens:");
        System.out.println("  • Inserção O(n) devido à ordenação");
        System.out.println("  • Maior uso de memória");
        System.out.println("  • Deslocamento de elementos");
        
        System.out.println("\n🔄 FILA CIRCULAR (Array Circular):");
        System.out.println("✅ Vantagens:");
        System.out.println("  • Aproveitamento máximo do espaço");
        System.out.println("  • Operações O(1)");
        System.out.println("  • Sem deslocamento de elementos");
        System.out.println("  • Controle preciso de capacidade");
        System.out.println("❌ Desvantagens:");
        System.out.println("  • Capacidade fixa");
        System.out.println("  • Pode ficar cheia");
        System.out.println("  • Não ordena por prioridade");
        
        System.out.println("\n🔗 FILA ENCADEADA (Linked List):");
        System.out.println("✅ Vantagens:");
        System.out.println("  • Crescimento dinâmico");
        System.out.println("  • Operações O(1)");
        System.out.println("  • Sem desperdício de memória");
        System.out.println("  • Flexibilidade total");
        System.out.println("❌ Desvantagens:");
        System.out.println("  • Maior overhead por nó");
        System.out.println("  • Acesso sequencial");
        System.out.println("  • Não ordena por prioridade");
        
        System.out.println("\n🎯 RECOMENDAÇÕES DE USO:");
        System.out.println("• FilaPrioritaria: Quando prioridade é importante");
        System.out.println("• FilaCircular: Quando capacidade é conhecida e limitada");
        System.out.println("• FilaEncadeada: Quando flexibilidade e crescimento são prioritários");
    }
}
