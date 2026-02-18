package entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrdemServico {
    
    private int ordemId;
    private LocalDate dataAbertura;
    private String status;
    private double valorTotal;
    private Veiculo veiculo_id;
    private Mecanico mecanico_id;
    
    // Listas para os itens da ordem
    private List<OrdemPeca> pecas = new ArrayList<>();
    private List<OrdemServicoItem> servicos = new ArrayList<>();
    
    public OrdemServico() {
        this.dataAbertura = LocalDate.now();
        this.valorTotal = 0.0;
    }
    
    public OrdemServico(String status, Veiculo veiculo, Mecanico mecanico) {
        this();
        this.status = status;
        this.veiculo_id = veiculo;
        this.mecanico_id = mecanico;
    }
    
    // Métodos para calcular valor total
    public void calcularValorTotal() {
        double total = 0.0;
        
        for (OrdemPeca op : pecas) {
            total += op.getPeca().getPreco() * op.getQuantidade();
        }
        
        for (OrdemServicoItem osi : servicos) {
            total += osi.getServico().getPreco();
        }
        
        this.valorTotal = total;
    }
    
    // Getters e Setters
    public int getOrdemId() { return ordemId; }
    public void setOrdemId(int ordemId) { this.ordemId = ordemId; }
    
    public LocalDate getDataAbertura() { return dataAbertura; }
    public void setDataAbertura(LocalDate dataAbertura) { this.dataAbertura = dataAbertura; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public double getValorTotal() { return valorTotal; }
    public void setValorTotal(double valorTotal) { this.valorTotal = valorTotal; }
    
    public Veiculo getVeiculo() { return veiculo_id; }
    public void setVeiculo(Veiculo veiculo) { this.veiculo_id = veiculo; }
    
    public Mecanico getMecanico() { return mecanico_id; }
    public void setMecanico(Mecanico mecanico) { this.mecanico_id = mecanico; }
    
    public List<OrdemPeca> getPecas() { return pecas; }
    public void setPecas(List<OrdemPeca> pecas) { this.pecas = pecas; }
    
    public List<OrdemServicoItem> getServicos() { return servicos; }
    public void setServicos(List<OrdemServicoItem> servicos) { this.servicos = servicos; }
    
    @Override
    public String toString() {
        return "OrdemServico{" +
                "id=" + ordemId +
                ", data=" + dataAbertura +
                ", status='" + status + '\'' +
                ", valor=R$" + valorTotal +
                ", veiculo=" + veiculo_id.getPlaca() +
                ", mecanico=" + mecanico_id.getNome() +
                '}';
    }
}