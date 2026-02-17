package entity;

public class Peca {
    
    private int pecaId;
    private String nome;
    private String descricao;
    private double preco;
    private int quantidadeEstoque;
    
    public Peca() {}
    
    public Peca(String nome, String descricao, double preco, int quantidadeEstoque) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
    }
    
    // Getters e Setters
    public int getPecaId() { return pecaId; }
    public void setPecaId(int pecaId) { this.pecaId = pecaId; }
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    
    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }
    
    public int getQuantidadeEstoque() { return quantidadeEstoque; }
    public void setQuantidadeEstoque(int quantidadeEstoque) { this.quantidadeEstoque = quantidadeEstoque; }
    
    @Override
    public String toString() {
        return "Peca{" +
                "id=" + pecaId +
                ", nome='" + nome + '\'' +
                ", preco=R$" + preco +
                ", estoque=" + quantidadeEstoque +
                '}';
    }
}