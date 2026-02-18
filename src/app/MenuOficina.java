package app;

import dao.*;
import entity.*;
import conexao.Conexao;

import java.util.List;
import java.util.Scanner;

public class MenuOficina {
    
    private static Scanner scanner = new Scanner(System.in);
    private static ClienteDAO clienteDAO = new ClienteDAO();
    private static VeiculoDAO veiculoDAO = new VeiculoDAO();
    private static MecanicoDAO mecanicoDAO = new MecanicoDAO();
    private static PecaDAO pecaDAO = new PecaDAO();
    private static ServicoDAO servicoDAO = new ServicoDAO();
    private static OrdemServicoDAO ordemDAO = new OrdemServicoDAO();
    
    public static void main(String[] args) {
        
        if (Conexao.getConexao() == null) {
            System.out.println("Erro de conexão");
            return;
        }
        
        while (true) {
            System.out.println("\n=== OFICINA MECÂNICA ===");
            System.out.println("1. Clientes");
            System.out.println("2. Veículos");
            System.out.println("3. Mecânicos");
            System.out.println("4. Peças");
            System.out.println("5. Serviços");
            System.out.println("6. Ordens de Serviço");
            System.out.println("0. Sair");
            
            int opcao = lerInt("Opção: ");
            
            switch (opcao) {
                case 1 -> menuCliente();
                case 2 -> menuVeiculo();
                case 3 -> menuMecanico();
                case 4 -> menuPeca();
                case 5 -> menuServico();
                case 6 -> menuOrdemServico();
                case 0 -> {
                    System.out.println("Sistema finalizado");
                    return;
                }
                default -> System.out.println("Opção inválida");
            }
        }
    }
    
    // ========== CLIENTE ==========
    private static void menuCliente() {
        while (true) {
            System.out.println("\n--- CLIENTES ---");
            System.out.println("1. Cadastrar");
            System.out.println("2. Listar");
            System.out.println("3. Buscar");
            System.out.println("4. Atualizar");
            System.out.println("5. Deletar");
            System.out.println("0. Voltar");
            
            int op = lerInt("Opção: ");
            
            if (op == 1) {
                Cliente c = new Cliente();
                System.out.print("Nome: "); c.setNome(scanner.nextLine());
                System.out.print("CPF: "); c.setCpf(scanner.nextLine());
                System.out.print("Telefone: "); c.setTelefone(scanner.nextLine());
                System.out.print("Estado: "); c.setEstado(scanner.nextLine());
                System.out.print("Cidade: "); c.setCidade(scanner.nextLine());
                System.out.print("Rua: "); c.setRua(scanner.nextLine());
                clienteDAO.inserir(c);
            }
            else if (op == 2) {
                List<Cliente> lista = clienteDAO.listarTodos();
                System.out.println("\n=== LISTA DE CLIENTES ===");
                for (Cliente c : lista) {
                    System.out.println(c.getClienteId() + " - " + c.getNome() + " - " + c.getCpf() + " - " + c.getTelefone());
                }
            }
            else if (op == 3) {
                int id = lerInt("ID do cliente: ");
                Cliente c = clienteDAO.buscarPorId(id);
                if (c != null) {
                    System.out.println("ID: " + c.getClienteId());
                    System.out.println("Nome: " + c.getNome());
                    System.out.println("CPF: " + c.getCpf());
                    System.out.println("Telefone: " + c.getTelefone());
                    System.out.println("Endereço: " + c.getRua() + ", " + c.getCidade() + " - " + c.getEstado());
                } else {
                    System.out.println("Cliente não encontrado");
                }
            }
            else if (op == 4) {
                int id = lerInt("ID do cliente: ");
                Cliente c = clienteDAO.buscarPorId(id);
                if (c != null) {
                    System.out.println("Deixe em branco para manter o valor atual");
                    System.out.print("Nome (" + c.getNome() + "): ");
                    String nome = scanner.nextLine();
                    if (!nome.isEmpty()) c.setNome(nome);
                    
                    System.out.print("Telefone (" + c.getTelefone() + "): ");
                    String tel = scanner.nextLine();
                    if (!tel.isEmpty()) c.setTelefone(tel);
                    
                    clienteDAO.atualizar(c);
                } else {
                    System.out.println("Cliente não encontrado");
                }
            }
            else if (op == 5) {
                int id = lerInt("ID do cliente: ");
                clienteDAO.deletar(id);
            }
            else if (op == 0) break;
        }
    }
    
    // ========== VEÍCULO ==========
    private static void menuVeiculo() {
        while (true) {
            System.out.println("\n--- VEÍCULOS ---");
            System.out.println("1. Cadastrar");
            System.out.println("2. Listar");
            System.out.println("3. Buscar por ID");
            System.out.println("4. Buscar por Cliente");
            System.out.println("5. Atualizar");
            System.out.println("6. Deletar");
            System.out.println("0. Voltar");
            
            int op = lerInt("Opção: ");
            
            if (op == 1) {
                Veiculo v = new Veiculo();
                System.out.print("Placa: "); v.setPlaca(scanner.nextLine());
                System.out.print("Marca: "); v.setMarca(scanner.nextLine());
                System.out.print("Modelo: "); v.setModelo(scanner.nextLine());
                System.out.print("Ano: "); v.setAno(lerInt(""));
                
                System.out.print("ID do Cliente: ");
                int idCli = lerInt("");
                v.setCliente(clienteDAO.buscarPorId(idCli));
                
                veiculoDAO.inserir(v);
            }
            else if (op == 2) {
                System.out.println("\n=== LISTA DE VEÍCULOS ===");
                for (Veiculo v : veiculoDAO.listarTodos()) {
                    System.out.println(v.getVeiculoId() + " - " + v.getPlaca() + " - " + 
                                     v.getMarca() + " " + v.getModelo() + " (" + v.getAno() + ")");
                }
            }
            else if (op == 3) {
                int id = lerInt("ID do veículo: ");
                Veiculo v = veiculoDAO.buscarPorId(id);
                if (v != null) {
                    System.out.println("Placa: " + v.getPlaca());
                    System.out.println("Marca: " + v.getMarca());
                    System.out.println("Modelo: " + v.getModelo());
                    System.out.println("Ano: " + v.getAno());
                    System.out.println("Proprietário: " + v.getCliente().getNome());
                }
            }
            else if (op == 4) {
                int idCli = lerInt("ID do Cliente: ");
                List<Veiculo> lista = veiculoDAO.buscarPorCliente(idCli);
                System.out.println("\n=== VEÍCULOS DO CLIENTE ===");
                for (Veiculo v : lista) {
                    System.out.println(v.getPlaca() + " - " + v.getMarca() + " " + v.getModelo());
                }
            }
            else if (op == 5) {
                int id = lerInt("ID do veículo: ");
                Veiculo v = veiculoDAO.buscarPorId(id);
                if (v != null) {
                    System.out.println("Deixe em branco para manter");
                    System.out.print("Placa (" + v.getPlaca() + "): ");
                    String placa = scanner.nextLine();
                    if (!placa.isEmpty()) v.setPlaca(placa);
                    
                    veiculoDAO.atualizar(v);
                }
            }
            else if (op == 6) {
                int id = lerInt("ID do veículo: ");
                veiculoDAO.deletar(id);
            }
            else if (op == 0) break;
        }
    }
    
    // ========== MECÂNICO ==========
    private static void menuMecanico() {
        while (true) {
            System.out.println("\n--- MECÂNICOS ---");
            System.out.println("1. Cadastrar");
            System.out.println("2. Listar");
            System.out.println("3. Buscar");
            System.out.println("4. Atualizar");
            System.out.println("5. Deletar");
            System.out.println("0. Voltar");
            
            int op = lerInt("Opção: ");
            
            if (op == 1) {
                Mecanico m = new Mecanico();
                System.out.print("Nome: "); m.setNome(scanner.nextLine());
                System.out.print("CPF: "); m.setCpf(scanner.nextLine());
                System.out.print("Telefone: "); m.setTelefone(scanner.nextLine());
                System.out.print("Especialidade: "); m.setEspecialidade(scanner.nextLine());
                mecanicoDAO.inserir(m);
            }
            else if (op == 2) {
                System.out.println("\n=== LISTA DE MECÂNICOS ===");
                for (Mecanico m : mecanicoDAO.listarTodos()) {
                    System.out.println(m.getMecanicoId() + " - " + m.getNome() + " - " + m.getEspecialidade());
                }
            }
            else if (op == 3) {
                int id = lerInt("ID do mecânico: ");
                Mecanico m = mecanicoDAO.buscarPorId(id);
                if (m != null) {
                    System.out.println("Nome: " + m.getNome());
                    System.out.println("CPF: " + m.getCpf());
                    System.out.println("Especialidade: " + m.getEspecialidade());
                }
            }
            else if (op == 4) {
                int id = lerInt("ID do mecânico: ");
                Mecanico m = mecanicoDAO.buscarPorId(id);
                if (m != null) {
                    System.out.println("Deixe em branco para manter");
                    System.out.print("Nome (" + m.getNome() + "): ");
                    String nome = scanner.nextLine();
                    if (!nome.isEmpty()) m.setNome(nome);
                    
                    mecanicoDAO.atualizar(m);
                }
            }
            else if (op == 5) {
                int id = lerInt("ID do mecânico: ");
                mecanicoDAO.deletar(id);
            }
            else if (op == 0) break;
        }
    }
    
    // ========== PEÇA ==========
    private static void menuPeca() {
        while (true) {
            System.out.println("\n--- PEÇAS ---");
            System.out.println("1. Cadastrar");
            System.out.println("2. Listar");
            System.out.println("3. Buscar");
            System.out.println("4. Atualizar");
            System.out.println("5. Deletar");
            System.out.println("0. Voltar");
            
            int op = lerInt("Opção: ");
            
            if (op == 1) {
                Peca p = new Peca();
                System.out.print("Nome: "); p.setNome(scanner.nextLine());
                System.out.print("Descrição: "); p.setDescricao(scanner.nextLine());
                System.out.print("Preço: R$ "); p.setPreco(lerDouble());
                System.out.print("Estoque: "); p.setQuantidadeEstoque(lerInt(""));
                pecaDAO.inserir(p);
            }
            else if (op == 2) {
                System.out.println("\n=== LISTA DE PEÇAS ===");
                for (Peca p : pecaDAO.listarTodos()) {
                    System.out.println(p.getPecaId() + " - " + p.getNome() + 
                                     " - R$" + p.getPreco() + " - Estoque: " + p.getQuantidadeEstoque());
                }
            }
            else if (op == 3) {
                int id = lerInt("ID da peça: ");
                Peca p = pecaDAO.buscarPorId(id);
                if (p != null) {
                    System.out.println("Nome: " + p.getNome());
                    System.out.println("Descrição: " + p.getDescricao());
                    System.out.println("Preço: R$" + p.getPreco());
                    System.out.println("Estoque: " + p.getQuantidadeEstoque());
                }
            }
            else if (op == 4) {
                int id = lerInt("ID da peça: ");
                Peca p = pecaDAO.buscarPorId(id);
                if (p != null) {
                    System.out.println("Deixe em branco para manter");
                    System.out.print("Nome (" + p.getNome() + "): ");
                    String nome = scanner.nextLine();
                    if (!nome.isEmpty()) p.setNome(nome);
                    
                    pecaDAO.atualizar(p);
                }
            }
            else if (op == 5) {
                int id = lerInt("ID da peça: ");
                pecaDAO.deletar(id);
            }
            else if (op == 0) break;
        }
    }
    
    // ========== SERVIÇO ==========
    private static void menuServico() {
        while (true) {
            System.out.println("\n--- SERVIÇOS ---");
            System.out.println("1. Cadastrar");
            System.out.println("2. Listar");
            System.out.println("3. Buscar");
            System.out.println("4. Atualizar");
            System.out.println("5. Deletar");
            System.out.println("0. Voltar");
            
            int op = lerInt("Opção: ");
            
            if (op == 1) {
                Servico s = new Servico();
                System.out.print("Nome: "); s.setNome(scanner.nextLine());
                System.out.print("Descrição: "); s.setDescricao(scanner.nextLine());
                System.out.print("Preço: R$ "); s.setPreco(lerDouble());
                System.out.print("Tempo estimado: "); s.setTempoEstimado(scanner.nextLine());
                servicoDAO.inserir(s);
            }
            else if (op == 2) {
                System.out.println("\n=== LISTA DE SERVIÇOS ===");
                for (Servico s : servicoDAO.listarTodos()) {
                    System.out.println(s.getServicoId() + " - " + s.getNome() + " - R$" + s.getPreco());
                }
            }
            else if (op == 3) {
                int id = lerInt("ID do serviço: ");
                Servico s = servicoDAO.buscarPorId(id);
                if (s != null) {
                    System.out.println("Nome: " + s.getNome());
                    System.out.println("Descrição: " + s.getDescricao());
                    System.out.println("Preço: R$" + s.getPreco());
                    System.out.println("Tempo: " + s.getTempoEstimado());
                }
            }
            else if (op == 4) {
                int id = lerInt("ID do serviço: ");
                Servico s = servicoDAO.buscarPorId(id);
                if (s != null) {
                    System.out.println("Deixe em branco para manter");
                    System.out.print("Nome (" + s.getNome() + "): ");
                    String nome = scanner.nextLine();
                    if (!nome.isEmpty()) s.setNome(nome);
                    
                    servicoDAO.atualizar(s);
                }
            }
            else if (op == 5) {
                int id = lerInt("ID do serviço: ");
                servicoDAO.deletar(id);
            }
            else if (op == 0) break;
        }
    }
    
    // ========== ORDEM DE SERVIÇO (COMPLETO) ==========
    private static void menuOrdemServico() {
        while (true) {
            System.out.println("\n--- ORDENS DE SERVIÇO ---");
            System.out.println("1. Nova Ordem");
            System.out.println("2. Listar Todas");
            System.out.println("3. Buscar por ID");
            System.out.println("4. Atualizar Status");
            System.out.println("5. Deletar");
            System.out.println("6. Ver Peças da Ordem");
            System.out.println("7. Ver Serviços da Ordem");
            System.out.println("8. Todas as Peças (geral)");
            System.out.println("9. Todos os Serviços (geral)");
            System.out.println("0. Voltar");
            
            int op = lerInt("Opção: ");
            
            if (op == 1) {
                novaOrdem();
            }
            else if (op == 2) {
                List<OrdemServico> lista = ordemDAO.listarTodos();
                System.out.println("\n=== TODAS AS ORDENS ===");
                for (OrdemServico os : lista) {
                    System.out.println(os.getOrdemId() + " - " + os.getDataAbertura() + " - " + 
                                     os.getStatus() + " - R$" + os.getValorTotal() + 
                                     " - Veículo: " + os.getVeiculo().getPlaca() +
                                     " - Mecânico: " + os.getMecanico().getNome());
                }
            }
            else if (op == 3) {
                int id = lerInt("ID da ordem: ");
                OrdemServico os = ordemDAO.buscarPorId(id);
                if (os != null) {
                    System.out.println("\n=== ORDEM " + id + " ===");
                    System.out.println("Data: " + os.getDataAbertura());
                    System.out.println("Status: " + os.getStatus());
                    System.out.println("Total: R$" + os.getValorTotal());
                    System.out.println("Veículo: " + os.getVeiculo().getPlaca() + " - " + 
                                     os.getVeiculo().getMarca() + " " + os.getVeiculo().getModelo());
                    System.out.println("Mecânico: " + os.getMecanico().getNome() + 
                                     " (" + os.getMecanico().getEspecialidade() + ")");
                } else {
                    System.out.println("Ordem não encontrada");
                }
            }
            else if (op == 4) {
                int id = lerInt("ID da ordem: ");
                OrdemServico os = ordemDAO.buscarPorId(id);
                if (os != null) {
                    System.out.println("Status atual: " + os.getStatus());
                    System.out.print("Novo status (ABERTA/ANDAMENTO/CONCLUIDA/CANCELADA): ");
                    String status = scanner.nextLine().toUpperCase();
                    ordemDAO.atualizarStatus(id, status);
                } else {
                    System.out.println("Ordem não encontrada");
                }
            }
            else if (op == 5) {
                int id = lerInt("ID da ordem: ");
                ordemDAO.deletar(id);
            }
            else if (op == 6) {
                verPecasDaOrdem();
            }
            else if (op == 7) {
                verServicosDaOrdem();
            }
            else if (op == 8) {
                verTodasPecasOrdem();
            }
            else if (op == 9) {
                verTodosServicosOrdem();
            }
            else if (op == 0) break;
        }
    }
    
    private static void novaOrdem() {
        System.out.println("\n--- NOVA ORDEM DE SERVIÇO ---");
        
        // Listar veículos
        System.out.println("\nVeículos disponíveis:");
        for (Veiculo v : veiculoDAO.listarTodos()) {
            System.out.println(v.getVeiculoId() + " - " + v.getPlaca() + " - " + 
                             v.getMarca() + " " + v.getModelo() + " (" + v.getAno() + ")");
        }
        int idVeiculo = lerInt("ID do Veículo: ");
        Veiculo veiculo = veiculoDAO.buscarPorId(idVeiculo);
        
        // Listar mecânicos
        System.out.println("\nMecânicos disponíveis:");
        for (Mecanico m : mecanicoDAO.listarTodos()) {
            System.out.println(m.getMecanicoId() + " - " + m.getNome() + " - " + m.getEspecialidade());
        }
        int idMecanico = lerInt("ID do Mecânico: ");
        Mecanico mecanico = mecanicoDAO.buscarPorId(idMecanico);
        
        if (veiculo == null || mecanico == null) {
            System.out.println("Veículo ou mecânico inválido!");
            return;
        }
        
        OrdemServico ordem = new OrdemServico("ABERTA", veiculo, mecanico);
        
        // Adicionar peças
        System.out.println("\n--- ADICIONAR PEÇAS (0 para sair) ---");
        while (true) {
            System.out.println("\nPeças disponíveis:");
            for (Peca p : pecaDAO.listarTodos()) {
                System.out.println(p.getPecaId() + " - " + p.getNome() + 
                                 " - R$" + p.getPreco() + " (estoque: " + p.getQuantidadeEstoque() + ")");
            }
            
            int idPeca = lerInt("ID da Peça (0 sair): ");
            if (idPeca == 0) break;
            
            Peca peca = pecaDAO.buscarPorId(idPeca);
            if (peca != null) {
                int qtd = lerInt("Quantidade: ");
                ordem.getPecas().add(new OrdemPeca(ordem, peca, qtd));
                System.out.println("Peça adicionada!");
            }
        }
        
        // Adicionar serviços
        System.out.println("\n--- ADICIONAR SERVIÇOS (0 para sair) ---");
        while (true) {
            System.out.println("\nServiços disponíveis:");
            for (Servico s : servicoDAO.listarTodos()) {
                System.out.println(s.getServicoId() + " - " + s.getNome() + " - R$" + s.getPreco());
            }
            
            int idServico = lerInt("ID do Serviço (0 sair): ");
            if (idServico == 0) break;
            
            Servico servico = servicoDAO.buscarPorId(idServico);
            if (servico != null) {
                ordem.getServicos().add(new OrdemServicoItem(ordem, servico));
                System.out.println("Serviço adicionado!");
            }
        }
        
        // Calcular e mostrar total
        ordem.calcularValorTotal();
        System.out.println("\n💰 Valor total: R$" + ordem.getValorTotal());
        
        String conf = lerString("Confirmar abertura da OS? (S/N): ");
        if (conf.equalsIgnoreCase("S")) {
            ordemDAO.inserir(ordem);
        }
    }
    
    private static void verPecasDaOrdem() {
        int idOrdem = lerInt("ID da ordem: ");
        OrdemServico os = ordemDAO.buscarPorId(idOrdem);
        
        if (os == null) {
            System.out.println("Ordem não encontrada");
            return;
        }
        
        System.out.println("\n=== PEÇAS DA ORDEM " + idOrdem + " ===");
        if (os.getPecas().isEmpty()) {
            System.out.println("Nenhuma peça nesta ordem");
        } else {
            double totalPecas = 0;
            for (OrdemPeca op : os.getPecas()) {
                double subtotal = op.getPeca().getPreco() * op.getQuantidade();
                System.out.println("Peça: " + op.getPeca().getNome());
                System.out.println("  Quantidade: " + op.getQuantidade());
                System.out.println("  Preço unit.: R$" + op.getPeca().getPreco());
                System.out.println("  Subtotal: R$" + subtotal);
                System.out.println("  --------------------");
                totalPecas += subtotal;
            }
            System.out.println("💰 Total em peças: R$" + totalPecas);
        }
    }
    
    private static void verServicosDaOrdem() {
        int idOrdem = lerInt("ID da ordem: ");
        OrdemServico os = ordemDAO.buscarPorId(idOrdem);
        
        if (os == null) {
            System.out.println("Ordem não encontrada");
            return;
        }
        
        System.out.println("\n=== SERVIÇOS DA ORDEM " + idOrdem + " ===");
        if (os.getServicos().isEmpty()) {
            System.out.println("Nenhum serviço nesta ordem");
        } else {
            double totalServicos = 0;
            for (OrdemServicoItem osi : os.getServicos()) {
                System.out.println("Serviço: " + osi.getServico().getNome());
                System.out.println("  Preço: R$" + osi.getServico().getPreco());
                System.out.println("  Tempo: " + osi.getServico().getTempoEstimado());
                System.out.println("  --------------------");
                totalServicos += osi.getServico().getPreco();
            }
            System.out.println("💰 Total em serviços: R$" + totalServicos);
        }
    }
    
    private static void verTodasPecasOrdem() {
        System.out.println("\n=== TODAS AS PEÇAS EM ORDENS ===");
        List<OrdemServico> ordens = ordemDAO.listarTodos();
        boolean encontrou = false;
        
        for (OrdemServico os : ordens) {
            if (!os.getPecas().isEmpty()) {
                encontrou = true;
                System.out.println("\nOrdem " + os.getOrdemId() + " - " + os.getDataAbertura());
                for (OrdemPeca op : os.getPecas()) {
                    System.out.println("  → " + op.getQuantidade() + "x " + 
                                     op.getPeca().getNome() + " (R$" + 
                                     op.getPeca().getPreco() + " cada)");
                }
            }
        }
        
        if (!encontrou) {
            System.out.println("Nenhuma peça cadastrada em ordens");
        }
    }
    
    private static void verTodosServicosOrdem() {
        System.out.println("\n=== TODOS OS SERVIÇOS EM ORDENS ===");
        List<OrdemServico> ordens = ordemDAO.listarTodos();
        boolean encontrou = false;
        
        for (OrdemServico os : ordens) {
            if (!os.getServicos().isEmpty()) {
                encontrou = true;
                System.out.println("\nOrdem " + os.getOrdemId() + " - " + os.getDataAbertura());
                for (OrdemServicoItem osi : os.getServicos()) {
                    System.out.println("  → " + osi.getServico().getNome() + 
                                     " (R$" + osi.getServico().getPreco() + ")");
                }
            }
        }
        
        if (!encontrou) {
            System.out.println("Nenhum serviço cadastrado em ordens");
        }
    }
    
    // ========== UTILITÁRIOS ==========
    private static int lerInt(String msg) {
        System.out.print(msg);
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.print("Número inválido. Tente: ");
            }
        }
    }
    
    private static double lerDouble() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (Exception e) {
                System.out.print("Valor inválido. Tente: ");
            }
        }
    }
    
    private static String lerString(String msg) {
        System.out.print(msg);
        return scanner.nextLine();
    }
}