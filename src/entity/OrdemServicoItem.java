package entity;

public class OrdemServicoItem {
    
    private OrdemServico ordem;
    private Servico servico;
    
    public OrdemServicoItem() {}
    
    public OrdemServicoItem(OrdemServico ordem, Servico servico) {
        this.ordem = ordem;
        this.servico = servico;
    }
    
    // Getters e Setters
    public OrdemServico getOrdem() { return ordem; }
    public void setOrdem(OrdemServico ordem) { this.ordem = ordem; }
    
    public Servico getServico() { return servico; }
    public void setServico(Servico servico) { this.servico = servico; }
}