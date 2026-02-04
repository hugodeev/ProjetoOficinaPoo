package model;

public class OrdemServico {
    // Atributos
    private int id;
    private String dataAbertura;
    private String status;
    private Veiculo veiculo;
    private Mecanico mecanico;
    private Item[] itens; // Vetor de itens (serviços e peças)
    private int qtdItens;
    private double valorTotal;
    
    // Construtor
    public OrdemServico(int id, Veiculo veiculo) {
        this.id = id;
        this.veiculo = veiculo;
        this.dataAbertura = java.time.LocalDate.now().toString();
        this.status = "ABERTA";
        this.itens = new Item[20]; // Vetor para até 20 itens
        this.qtdItens = 0;
        this.valorTotal = 0;
    }
    
    // Métodos
    public void adicionarItem(Item item) {
        if (qtdItens < itens.length) {
            itens[qtdItens] = item;
            qtdItens++;
            valorTotal += item.getPreco();
            System.out.println("Item adicionado: " + item.getNome());
        } else {
            System.out.println("Limite de itens atingido!");
        }
    }
    
    public void finalizarOrdem() {
        if (status.equals("ABERTA")) {
            status = "CONCLUIDA";
            System.out.println("Ordem #" + id + " finalizada!");
            System.out.println("Valor total: R$ " + valorTotal);
        } else {
            System.out.println("Ordem já está " + status);
        }
    }
    
    public void exibirOrdem() {
        System.out.println("\n=== ORDEM DE SERVIÇO #" + id + " ===");
        System.out.println("Data: " + dataAbertura);
        System.out.println("Status: " + status);
        System.out.println("Veículo: " + veiculo.getPlaca() + 
                         " - " + veiculo.getMarca() + " " + veiculo.getModelo());
        System.out.println("Cliente: " + veiculo.getProprietario().getNome());
        
        if (mecanico != null) {
            System.out.println("Mecânico: " + mecanico.getNome());
        }
        
        System.out.println("\n--- ITENS ---");
        for (int i = 0; i < qtdItens; i++) {
            System.out.print((i + 1) + ". ");
            itens[i].exibirItem();
        }
        
        System.out.println("\nValor Total: R$ " + valorTotal);
    }
    
    // Getters e Setters
    public int getId() {
        return id;
    }
    
    public String getDataAbertura() {
        return dataAbertura;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public Veiculo getVeiculo() {
        return veiculo;
    }
    
    public void setVeiculo(Veiculo veiculo) {
        this.veiculo = veiculo;
    }
    
    public Mecanico getMecanico() {
        return mecanico;
    }
    
    public void setMecanico(Mecanico mecanico) {
        this.mecanico = mecanico;
    }
    
    public Item[] getItens() {
        return itens;
    }
    
    public int getQtdItens() {
        return qtdItens;
    }
    
    public double getValorTotal() {
        return valorTotal;
    }
}