package model;

public class Peca extends Item {
    // Atributos específicos da Peça
    private String fabricante;
    private String codigo;
    private int quantidadeEstoque;
    private int estoqueMinimo;
    
    // Construtor
    public Peca(int id, String nome, String descricao, double preco, String fabricante, String codigo) {
        super(id, nome, descricao, preco); // Chama construtor da classe pai
        this.fabricante = fabricante;
        this.codigo = codigo;
        this.quantidadeEstoque = 0;
        this.estoqueMinimo = 5;
    }
    
    // Métodos
    public void adicionarEstoque(int quantidade) {
        quantidadeEstoque += quantidade;
        System.out.println("Estoque atualizado: " + quantidadeEstoque + " unidades");
    }
    
    public void retirarEstoque(int quantidade) {
        if (quantidade <= quantidadeEstoque) {
            quantidadeEstoque -= quantidade;
            System.out.println("Estoque atualizado: " + quantidadeEstoque + " unidades");
            
            // Verificar estoque mínimo
            if (quantidadeEstoque < estoqueMinimo) {
                System.out.println("ALERTA: Estoque abaixo do mínimo!");
            }
        } else {
            System.out.println("Estoque insuficiente!");
        }
    }
    
    // Sobrescrevendo método da classe pai
    @Override
    public void exibirItem() {
        super.exibirItem();
        System.out.println("  Fabricante: " + fabricante);
        System.out.println("  Código: " + codigo);
        System.out.println("  Estoque: " + quantidadeEstoque + " unidades");
    }
    
    // Getters e Setters
    public String getFabricante() {
        return fabricante;
    }
    
    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }
    
    public String getCodigo() {
        return codigo;
    }
    
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    
    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }
    
    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }
    
    public int getEstoqueMinimo() {
        return estoqueMinimo;
    }
    
    public void setEstoqueMinimo(int estoqueMinimo) {
        this.estoqueMinimo = estoqueMinimo;
    }
}
