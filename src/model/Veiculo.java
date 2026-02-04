package model;

public class Veiculo {
    // Atributos
    private int id; 
    private String placa;
    private String marca;
    private String modelo;
    private int ano;
    private Cliente proprietario;
    
    // Construtor
    public Veiculo(int id, String placa, String marca, String modelo, Cliente proprietario) {
        this.id = id;
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.proprietario = proprietario;
    }
    
    // Métodos
    public void exibirDados() {
        System.out.println("=== DADOS DO VEÍCULO ===");
        System.out.println("ID: " + id);
        System.out.println("Placa: " + placa);
        System.out.println("Marca/Modelo: " + marca + " " + modelo);
        System.out.println("Ano: " + ano);
        System.out.println("Proprietário: " + proprietario.getNome());
        System.out.println("CPF: " + proprietario.getCpf());
    }
    
    // Getters e Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getPlaca() {
        return placa;
    }
    
    public void setPlaca(String placa) {
        this.placa = placa;
    }
    
    public String getMarca() {
        return marca;
    }
    
    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    public String getModelo() {
        return modelo;
    }
    
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    
    public int getAno() {
        return ano;
    }
    
    public void setAno(int ano) {
        this.ano = ano;
    }
    
    public Cliente getProprietario() {
        return proprietario;
    }
    
    public void setProprietario(Cliente proprietario) {
        this.proprietario = proprietario;
    }
}