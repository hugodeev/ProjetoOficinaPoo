package app;

import dao.*;
import entity.*;
import conexao.Conexao;

import java.util.List;

public class Main {
    
    public static void main(String[] args) {
        
        System.out.println("🚀 SISTEMA DE OFICINA MECÂNICA\n");
        
        // Testar conexão
        if (Conexao.getConexao() == null) {
            System.err.println("❌ Falha na conexão. Encerrando.");
            return;
        }
        
        // Criar DAOs
        ClienteDAO clienteDAO = new ClienteDAO();
        VeiculoDAO veiculoDAO = new VeiculoDAO();
        MecanicoDAO mecanicoDAO = new MecanicoDAO();
        PecaDAO pecaDAO = new PecaDAO();
        ServicoDAO servicoDAO = new ServicoDAO();
        OrdemServicoDAO ordemDAO = new OrdemServicoDAO();
        
        // 1. INSERIR CLIENTES
        System.out.println("\n📌 1. INSERINDO CLIENTES");
        Cliente cliente1 = new Cliente("João Silva", "123.456.789-00", "(11)9999-8888", 
                                       "SP", "São Paulo", "Rua A, 123");
        clienteDAO.inserir(cliente1);
        
        Cliente cliente2 = new Cliente("Maria Santos", "987.654.321-00", "(11)9777-6666",
                                       "SP", "Guarulhos", "Rua B, 456");
        clienteDAO.inserir(cliente2);
        
        // 2. INSERIR MECÂNICOS
        System.out.println("\n📌 2. INSERINDO MECÂNICOS");
        Mecanico mec1 = new Mecanico("Carlos Souza", "111.222.333-44", "(11)9555-4444", "Motor");
        mecanicoDAO.inserir(mec1);
        
        Mecanico mec2 = new Mecanico("Ana Lima", "555.666.777-88", "(11)9444-3333", "Freios");
        mecanicoDAO.inserir(mec2);
        
        // 3. INSERIR VEÍCULOS
        System.out.println("\n📌 3. INSERINDO VEÍCULOS");
        Veiculo veic1 = new Veiculo("ABC-1234", "Ford", "Fiesta", 2020, cliente1);
        veiculoDAO.inserir(veic1);
        
        Veiculo veic2 = new Veiculo("XYZ-5678", "Volkswagen", "Gol", 2019, cliente2);
        veiculoDAO.inserir(veic2);
        
        // 4. INSERIR PEÇAS
        System.out.println("\n📌 4. INSERINDO PEÇAS");
        Peca peca1 = new Peca("Filtro de Óleo", "Filtro para motor 1.0", 25.90, 50);
        pecaDAO.inserir(peca1);
        
        Peca peca2 = new Peca("Pastilha de Freio", "Pastilha dianteira", 120.00, 30);
        pecaDAO.inserir(peca2);
        
        // 5. INSERIR SERVIÇOS
        System.out.println("\n📌 5. INSERINDO SERVIÇOS");
        Servico serv1 = new Servico("Troca de Óleo", "Troca de óleo e filtro", 80.00, "1 hora");
        servicoDAO.inserir(serv1);
        
        Servico serv2 = new Servico("Troca de Pastilhas", "Troca de pastilhas de freio", 150.00, "2 horas");
        servicoDAO.inserir(serv2);
        
        // 6. CRIAR ORDEM DE SERVIÇO
        System.out.println("\n📌 6. CRIANDO ORDEM DE SERVIÇO");
        
        OrdemServico ordem = new OrdemServico("ABERTA", veic1, mec1);
        
        // Adicionar peças
        OrdemPeca itemPeca1 = new OrdemPeca(ordem, peca1, 1); // 1 filtro
        OrdemPeca itemPeca2 = new OrdemPeca(ordem, peca1, 4); // 4L de óleo (considerando que peca1 é óleo)
        ordem.getPecas().add(itemPeca1);
        ordem.getPecas().add(itemPeca2);
        
        // Adicionar serviços
        OrdemServicoItem itemServ1 = new OrdemServicoItem(ordem, serv1); // Troca de óleo
        ordem.getServicos().add(itemServ1);
        
        // Calcular valor total
        ordem.calcularValorTotal();
        
        ordemDAO.inserir(ordem);
        
        // 7. LISTAR TODOS OS CLIENTES
        System.out.println("\n📌 7. LISTA DE CLIENTES");
        List<Cliente> clientes = clienteDAO.listarTodos();
        for (Cliente c : clientes) {
            System.out.println(c);
        }
        
        // 8. LISTAR ORDENS DE SERVIÇO
        System.out.println("\n📌 8. ORDENS DE SERVIÇO");
        List<OrdemServico> ordens = ordemDAO.listarTodos();
        for (OrdemServico os : ordens) {
            System.out.println(os);
            System.out.println("   Peças: " + os.getPecas().size() + ", Serviços: " + os.getServicos().size());
        }
        
        // Fechar conexão
        Conexao.fecharConexao();
        System.out.println("\n✅ SISTEMA FINALIZADO!");
    }
}