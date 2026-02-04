package model;
public class Cliente extends Pessoa {
    
    // Atributos
    private String dataCadastro;
    private double limiteCredito;
    private Veiculo[] veiculos;
    private int qtdVeiculos;
    
    // Construtor
    public Cliente(int id, String nome, String cpf, String telefone) {
        super(id, nome, cpf, telefone); // Chama construtor da classe pai
        this.veiculos = new Veiculo[10]; // Vetor para até 10 veículos
        this.qtdVeiculos = 0;
        this.dataCadastro = java.time.LocalDate.now().toString();
    }
    
    // Métodos específicos do Cliente
    public void adicionarVeiculo(Veiculo veiculo) {
        if (qtdVeiculos < veiculos.length) {
            veiculos[qtdVeiculos] = veiculo;
            qtdVeiculos++;
        } else {
            System.out.println("Limite de veículos atingido!");
        }
    }
    
    public void listarVeiculos() {
        System.out.println("Veículos do cliente " + nome + ":");
        for (int i = 0; i < qtdVeiculos; i++) {
            System.out.println((i + 1) + ". " + veiculos[i].getPlaca() + 
                             " - " + veiculos[i].getMarca() + " " + veiculos[i].getModelo());
        }
    }
    
    // Sobrescrevendo método da classe pai
    @Override
    public void exibirDados() {
        super.exibirDados(); // Chama método da classe pai
        System.out.println("Data Cadastro: " + dataCadastro);
        System.out.println("Limite Crédito: R$ " + limiteCredito);
        System.out.println("Quantidade de Veículos: " + qtdVeiculos);
    }
    
    // Getters e Setters específicos
    public String getDataCadastro() {
        return dataCadastro;
    }
    
    public void setDataCadastro(String dataCadastro) {
        this.dataCadastro = dataCadastro;
    }
    
    public double getLimiteCredito() {
        return limiteCredito;
    }
    
    public void setLimiteCredito(double limiteCredito) {
        this.limiteCredito = limiteCredito;
    }
    
    public Veiculo[] getVeiculos() {
        return veiculos;
    }
    
    public int getQtdVeiculos() {
        return qtdVeiculos;
    }
}