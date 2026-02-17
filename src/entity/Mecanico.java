package entity;

public class Mecanico {
    
    private int mecanicoId;
    private String nome;
    private String cpf;
    private String telefone;
    private String especialidade;
    
    public Mecanico() {}
    
    public Mecanico(String nome, String cpf, String telefone, String especialidade) {
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.especialidade = especialidade;
    }
    
    // Getters e Setters
    public int getMecanicoId() { return mecanicoId; }
    public void setMecanicoId(int mecanicoId) { this.mecanicoId = mecanicoId; }
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    
    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }
    
    @Override
    public String toString() {
        return "Mecanico{" +
                "id=" + mecanicoId +
                ", nome='" + nome + '\'' +
                ", especialidade='" + especialidade + '\'' +
                '}';
    }
}