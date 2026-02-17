package entity;

public class OrdemPeca {
    
    private OrdemServico ordem;
    private Peca peca;
    private int quantidade;
    
    public OrdemPeca() {}
    
    public OrdemPeca(OrdemServico ordem, Peca peca, int quantidade) {
        this.ordem = ordem;
        this.peca = peca;
        this.quantidade = quantidade;
    }
    
    // Getters e Setters
    public OrdemServico getOrdem() { return ordem; }
    public void setOrdem(OrdemServico ordem) { this.ordem = ordem; }
    
    public Peca getPeca() { return peca; }
    public void setPeca(Peca peca) { this.peca = peca; }
    
    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    
    public double getSubtotal() {
        return peca.getPreco() * quantidade;
    }
}