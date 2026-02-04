package model;

public class Servico extends Item {
    // Atributos
    private int tempoEstimado; // horas
    private String categoria;
    
    // Construtor
    public Servico(int id, String nome, String descricao, double preco, int tempoEstimado) {
        super(id, nome, descricao, preco); // Chama construtor da classe pai
        this.tempoEstimado = tempoEstimado;
    }
    
    // Sobrescrevendo método da classe pai
    @Override
    public void exibirItem() {
        super.exibirItem();
        System.out.println("  Tempo estimado: " + tempoEstimado + " horas");
        System.out.println("  Categoria: " + categoria);
    }
    
    // Getters e Setters 
    public int getTempoEstimado() {
        return tempoEstimado;
    }
    
    public void setTempoEstimado(int tempoEstimado) {
        this.tempoEstimado = tempoEstimado;
    }
    
    public String getCategoria() {
        return categoria;
    }
    
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}