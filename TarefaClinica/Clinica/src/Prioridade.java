public enum Prioridade {
    NORMAL(1),
    IDOSO(2),
    URGENTE(3);
    
    private final int valor;
    
    Prioridade(int valor) {
        this.valor = valor;
    }
    
    public int getValor() {
        return valor;
    }
    
    public String getDescricao() {
        switch (this) {
            case NORMAL:
                return "Normal";
            case IDOSO:
                return "Idoso (65+ anos)";
            case URGENTE:
                return "Urgente";
            default:
                return "Desconhecida";
        }
    }
}
