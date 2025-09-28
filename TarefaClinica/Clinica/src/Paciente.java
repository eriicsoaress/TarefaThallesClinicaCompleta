public class Paciente {
    private String nome;
    private int idade;
    private String motivoConsulta;
    private Prioridade prioridade;
    private boolean urgente;
    
    public Paciente(String nome, int idade, String motivoConsulta) {
        this.nome = nome;
        this.idade = idade;
        this.motivoConsulta = motivoConsulta;
        this.urgente = false;
        this.prioridade = calcularPrioridade(idade, motivoConsulta);
    }
    
    public Paciente(String nome, int idade, String motivoConsulta, Prioridade prioridade) {
        this.nome = nome;
        this.idade = idade;
        this.motivoConsulta = motivoConsulta;
        this.urgente = false;
        this.prioridade = prioridade;
    }
    
    public Paciente(String nome, int idade, String motivoConsulta, boolean urgente) {
        this.nome = nome;
        this.idade = idade;
        this.motivoConsulta = motivoConsulta;
        this.urgente = urgente;
        this.prioridade = calcularPrioridadeComUrgencia(idade, motivoConsulta, urgente);
    }
    
    private Prioridade calcularPrioridade(int idade, String motivoConsulta) {
        if (idade >= 65) {
            return Prioridade.IDOSO;
        }
        
        String motivo = motivoConsulta.toLowerCase();
        if (motivo.contains("urgente") || motivo.contains("emergência") || 
            motivo.contains("dor") || motivo.contains("febre") || 
            motivo.contains("acidente")) {
            return Prioridade.URGENTE;
        }
        
        return Prioridade.NORMAL;
    }
    
    private Prioridade calcularPrioridadeComUrgencia(int idade, String motivoConsulta, boolean urgente) {
        if (urgente || idade >= 60) {
            return Prioridade.URGENTE;
        }
        
        return Prioridade.NORMAL;
    }
    
    public String getNome() {
        return nome;
    }
    
    public int getIdade() {
        return idade;
    }
    
    public String getMotivoConsulta() {
        return motivoConsulta;
    }
    
    public Prioridade getPrioridade() {
        return prioridade;
    }
    
    public boolean isUrgente() {
        return urgente;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public void setIdade(int idade) {
        this.idade = idade;
        this.prioridade = calcularPrioridade(idade, this.motivoConsulta);
    }
    
    public void setMotivoConsulta(String motivoConsulta) {
        this.motivoConsulta = motivoConsulta;
        this.prioridade = calcularPrioridade(this.idade, motivoConsulta);
    }
    
    public void setPrioridade(Prioridade prioridade) {
        this.prioridade = prioridade;
    }
    
    public void setUrgente(boolean urgente) {
        this.urgente = urgente;
        this.prioridade = calcularPrioridadeComUrgencia(this.idade, this.motivoConsulta, urgente);
    }
    
    @Override
    public String toString() {
        String statusUrgente = urgente ? " [URGENTE]" : "";
        return "Paciente: " + nome + " (Idade: " + idade + ", Motivo: " + motivoConsulta + ", Prioridade: " + prioridade.getDescricao() + ")" + statusUrgente;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Paciente paciente = (Paciente) obj;
        return nome != null ? nome.equals(paciente.nome) : paciente.nome == null;
    }
    
    @Override
    public int hashCode() {
        return nome != null ? nome.hashCode() : 0;
    }
}