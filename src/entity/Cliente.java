package entity;

import java.time.LocalDate;

public class Cliente {
    
    private int clienteId;
    private String nome;
    private String cpf;
    private String telefone;
    private String estado;
    private String cidade;
    private String rua;
    private LocalDate dataCadastro;
    
    public Cliente() {}
    
    public Cliente(String nome, String cpf, String telefone, String estado, String cidade, String rua) {
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.estado = estado;
        this.cidade = cidade;
        this.rua = rua;
        this.dataCadastro = LocalDate.now();
    }
    
    // Getters e Setters
    public int getClienteId() { return clienteId; }
    public void setClienteId(int clienteId) { this.clienteId = clienteId; }
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    
    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }
    
    public String getRua() { return rua; }
    public void setRua(String rua) { this.rua = rua; }
    
    public LocalDate getDataCadastro() { return dataCadastro; }
    public void setDataCadastro(LocalDate dataCadastro) { this.dataCadastro = dataCadastro; }
    
    @Override
    public String toString() {
        return "Cliente{" +
                "id=" + clienteId +
                ", nome='" + nome + '\'' +
                ", cpf='" + cpf + '\'' +
                ", telefone='" + telefone + '\'' +
                ", cidade='" + cidade + '\'' +
                '}';
    }
}