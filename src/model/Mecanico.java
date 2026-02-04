package model;

public class Mecanico extends Pessoa {
    // Atributos 
    private String especialidade;
    private double salario;
    private String dataAdmissao;
    private OrdemServico[] ordensAtribuidas;
    private int qtdOrdens;
    
    // Construtor
    public Mecanico(int id, String nome, String cpf, String telefone, String especialidade) {
        super(id, nome, cpf, telefone); // Chama construtor da classe pai
        this.especialidade = especialidade;
        this.ordensAtribuidas = new OrdemServico[20]; // Vetor para ordens
        this.qtdOrdens = 0;
        this.dataAdmissao = java.time.LocalDate.now().toString();
    }
    
    // Métodos
    public void atribuirOrdem(OrdemServico ordem) {
        if (qtdOrdens < ordensAtribuidas.length) {
            ordensAtribuidas[qtdOrdens] = ordem;
            qtdOrdens++;
            ordem.setMecanico(this);
        } else {
            System.out.println("Mecânico atingiu limite de ordens!");
        }
    }
    
    public void listarOrdens() {
        System.out.println("Ordens do mecânico " + nome + ":");
        for (int i = 0; i < qtdOrdens; i++) {
            System.out.println((i + 1) + ". OS #" + ordensAtribuidas[i].getId() + 
                             " - " + ordensAtribuidas[i].getVeiculo().getPlaca());
        }
    }
    
    // Sobrescrevendo método da classe pai
    @Override
    public void exibirDados() {
        super.exibirDados(); // Chama método da classe pai
        System.out.println("Especialidade: " + especialidade);
        System.out.println("Salário: R$ " + salario);
        System.out.println("Data Admissão: " + dataAdmissao);
        System.out.println("Ordens em Aberto: " + qtdOrdens);
    }
    
    // Getters e Setters específicos
    public String getEspecialidade() {
        return especialidade;
    }
    
    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }
    
    public double getSalario() {
        return salario;
    }
    
    public void setSalario(double salario) {
        this.salario = salario;
    }
    
    public String getDataAdmissao() {
        return dataAdmissao;
    }
    
    public void setDataAdmissao(String dataAdmissao) {
        this.dataAdmissao = dataAdmissao;
    }
    
    public OrdemServico[] getOrdensAtribuidas() {
        return ordensAtribuidas;
    }
    
    public int getQtdOrdens() {
        return qtdOrdens;
    }
}