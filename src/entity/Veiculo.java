package entity;

public class Veiculo {
    
    private int veiculoId;
    private String placa;
    private String marca;
    private String modelo;
    private int ano;
    private Cliente cliente; // Associação com Cliente
    
    public Veiculo() {}
    
    public Veiculo(String placa, String marca, String modelo, int ano, Cliente cliente) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.cliente = cliente;
    }
    
    // Getters e Setters
    public int getVeiculoId() { return veiculoId; }
    public void setVeiculoId(int veiculoId) { this.veiculoId = veiculoId; }
    
    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }
    
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    
    public int getAno() { return ano; }
    public void setAno(int ano) { this.ano = ano; }
    
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    
    @Override
    public String toString() {
        return "Veiculo{" +
                "id=" + veiculoId +
                ", placa='" + placa + '\'' +
                ", " + marca + " " + modelo +
                ", " + ano +
                ", cliente=" + cliente.getNome() +
                '}';
    }
}