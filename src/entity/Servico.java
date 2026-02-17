package entity;

public class Servico {
    
    private int servicoId;
    private String nome;
    private String descricao;
    private double preco;
    private String tempoEstimado;
    
    public Servico() {}
    
    public Servico(String nome, String descricao, double preco, String tempoEstimado) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.tempoEstimado = tempoEstimado;
    }
    
    // Getters e Setters
    public int getServicoId() { return servicoId; }
    public void setServicoId(int servicoId) { this.servicoId = servicoId; }
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    
    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }
    
    public String getTempoEstimado() { return tempoEstimado; }
    public void setTempoEstimado(String tempoEstimado) { this.tempoEstimado = tempoEstimado; }
    
    @Override
    public String toString() {
        return "Servico{" +
                "id=" + servicoId +
                ", nome='" + nome + '\'' +
                ", preco=R$" + preco +
                ", tempo='" + tempoEstimado + '\'' +
                '}';
    }
}