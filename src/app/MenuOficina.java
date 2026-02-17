package app;

import dao.*;
import entity.*;
import conexao.Conexao;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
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
        
        System.out.println("======================================");
        System.out.println("  SISTEMA DE OFICINA MECÂNICA");
        System.out.println("======================================");
        
        // Testar conexão
        if (Conexao.getConexao() == null) {
            System.err.println("❌ Falha na conexão. Encerrando.");
            return;
        }
        
        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");
            
            switch (opcao) {
                case 1 -> menuCliente();
                case 2 -> menuVeiculo();
                case 3 -> menuMecanico();
                case 4 -> menuPeca();
                case 5 -> menuServico();
                case 6 -> menuOrdemServico();
                case 7 -> relatorios();
                case 0 -> System.out.println("👋 Encerrando sistema...");
                default -> System.out.println("❌ Opção inválida!");
            }
            
        } while (opcao != 0);
        
        Conexao.fecharConexao();
        System.out.println("✅ Sistema finalizado!");
    }
    
    private static void exibirMenu() {
        System.out.println("\n======================================");
        System.out.println("  MENU PRINCIPAL");
        System.out.println("======================================");
        System.out.println("1.  Clientes");
        System.out.println("2.  Veículos");
        System.out.println("3.  Mecânicos");
        System.out.println("4.  Peças");
        System.out.println("5.  Serviços");
        System.out.println("6.  Ordens de Serviço");
        System.out.println("7.  Relatórios");
        System.out.println("0.  Sair");
        System.out.println("--------------------------------------");
    }
    
    // ==================== MENU CLIENTE ====================
    private static void menuCliente() {
        int opcao;
        do {
            System.out.println("\n--- MENU CLIENTE ---");
            System.out.println("1. Cadastrar Cliente");
            System.out.println("2. Listar Clientes");
            System.out.println("3. Buscar Cliente por ID");
            System.out.println("4. Atualizar Cliente");
            System.out.println("5. Deletar Cliente");
            System.out.println("0. Voltar");
            
            opcao = lerInteiro("Opção: ");
            
            switch (opcao) {
                case 1 -> cadastrarCliente();
                case 2 -> listarClientes();
                case 3 -> buscarCliente();
                case 4 -> atualizarCliente();
                case 5 -> deletarCliente();
                case 0 -> System.out.println("🔙 Voltando...");
                default -> System.out.println("❌ Opção inválida!");
            }
        } while (opcao != 0);
    }
    
    private static void cadastrarCliente() {
        System.out.println("\n--- CADASTRAR CLIENTE ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();
        System.out.print("Estado: ");
        String estado = scanner.nextLine();
        System.out.print("Cidade: ");
        String cidade = scanner.nextLine();
        System.out.print("Rua: ");
        String rua = scanner.nextLine();
        
        Cliente cliente = new Cliente(nome, cpf, telefone, estado, cidade, rua);
        clienteDAO.inserir(cliente);
    }
    
    private static void listarClientes() {
        System.out.println("\n--- LISTA DE CLIENTES ---");
        List<Cliente> clientes = clienteDAO.listarTodos();
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
        } else {
            for (Cliente c : clientes) {
                System.out.println(c);
            }
        }
    }
    
    private static void buscarCliente() {
        int id = lerInteiro("Digite o ID do cliente: ");
        Cliente cliente = clienteDAO.buscarPorId(id);
        if (cliente != null) {
            System.out.println(cliente);
        } else {
            System.out.println("❌ Cliente não encontrado.");
        }
    }
    
    private static void atualizarCliente() {
        int id = lerInteiro("Digite o ID do cliente a atualizar: ");
        Cliente cliente = clienteDAO.buscarPorId(id);
        if (cliente == null) {
            System.out.println("❌ Cliente não encontrado.");
            return;
        }
        
        System.out.println("Dados atuais: " + cliente);
        System.out.println("Deixe em branco para manter o valor atual.");
        
        System.out.print("Novo nome (" + cliente.getNome() + "): ");
        String nome = scanner.nextLine();
        if (!nome.isEmpty()) cliente.setNome(nome);
        
        System.out.print("Novo telefone (" + cliente.getTelefone() + "): ");
        String telefone = scanner.nextLine();
        if (!telefone.isEmpty()) cliente.setTelefone(telefone);
        
        System.out.print("Novo estado (" + cliente.getEstado() + "): ");
        String estado = scanner.nextLine();
        if (!estado.isEmpty()) cliente.setEstado(estado);
        
        System.out.print("Nova cidade (" + cliente.getCidade() + "): ");
        String cidade = scanner.nextLine();
        if (!cidade.isEmpty()) cliente.setCidade(cidade);
        
        System.out.print("Nova rua (" + cliente.getRua() + "): ");
        String rua = scanner.nextLine();
        if (!rua.isEmpty()) cliente.setRua(rua);
        
        clienteDAO.atualizar(cliente);
    }
    
    private static void deletarCliente() {
        int id = lerInteiro("Digite o ID do cliente a deletar: ");
        clienteDAO.deletar(id);
    }
    
    // ==================== MENU VEÍCULO ====================
    private static void menuVeiculo() {
        int opcao;
        do {
            System.out.println("\n--- MENU VEÍCULO ---");
            System.out.println("1. Cadastrar Veículo");
            System.out.println("2. Listar Veículos");
            System.out.println("3. Buscar Veículo por ID");
            System.out.println("4. Buscar Veículos por Cliente");
            System.out.println("5. Atualizar Veículo");
            System.out.println("6. Deletar Veículo");
            System.out.println("0. Voltar");
            
            opcao = lerInteiro("Opção: ");
            
            switch (opcao) {
                case 1 -> cadastrarVeiculo();
                case 2 -> listarVeiculos();
                case 3 -> buscarVeiculo();
                case 4 -> buscarVeiculosPorCliente();
                case 5 -> atualizarVeiculo();
                case 6 -> deletarVeiculo();
                case 0 -> System.out.println("🔙 Voltando...");
                default -> System.out.println("❌ Opção inválida!");
            }
        } while (opcao != 0);
    }
    
    private static void cadastrarVeiculo() {
        System.out.println("\n--- CADASTRAR VEÍCULO ---");
        System.out.print("Placa: ");
        String placa = scanner.nextLine();
        System.out.print("Marca: ");
        String marca = scanner.nextLine();
        System.out.print("Modelo: ");
        String modelo = scanner.nextLine();
        System.out.print("Ano: ");
        int ano = lerInteiro("");
        
        listarClientes();
        int clienteId = lerInteiro("ID do Cliente proprietário: ");
        Cliente cliente = clienteDAO.buscarPorId(clienteId);
        
        if (cliente == null) {
            System.out.println("❌ Cliente não encontrado.");
            return;
        }
        
        Veiculo veiculo = new Veiculo(placa, marca, modelo, ano, cliente);
        veiculoDAO.inserir(veiculo);
    }
    
    private static void listarVeiculos() {
        System.out.println("\n--- LISTA DE VEÍCULOS ---");
        List<Veiculo> veiculos = veiculoDAO.listarTodos();
        if (veiculos.isEmpty()) {
            System.out.println("Nenhum veículo cadastrado.");
        } else {
            for (Veiculo v : veiculos) {
                System.out.println(v);
            }
        }
    }
    
    private static void buscarVeiculo() {
        int id = lerInteiro("Digite o ID do veículo: ");
        Veiculo veiculo = veiculoDAO.buscarPorId(id);
        if (veiculo != null) {
            System.out.println(veiculo);
        } else {
            System.out.println("❌ Veículo não encontrado.");
        }
    }
    
    private static void buscarVeiculosPorCliente() {
        int clienteId = lerInteiro("Digite o ID do cliente: ");
        List<Veiculo> veiculos = veiculoDAO.buscarPorCliente(clienteId);
        if (veiculos.isEmpty()) {
            System.out.println("Cliente não possui veículos.");
        } else {
            for (Veiculo v : veiculos) {
                System.out.println(v);
            }
        }
    }
    
    private static void atualizarVeiculo() {
        int id = lerInteiro("Digite o ID do veículo a atualizar: ");
        Veiculo veiculo = veiculoDAO.buscarPorId(id);
        if (veiculo == null) {
            System.out.println("❌ Veículo não encontrado.");
            return;
        }
        
        System.out.println("Dados atuais: " + veiculo);
        System.out.println("Deixe em branco para manter o valor atual.");
        
        System.out.print("Nova placa (" + veiculo.getPlaca() + "): ");
        String placa = scanner.nextLine();
        if (!placa.isEmpty()) veiculo.setPlaca(placa);
        
        System.out.print("Nova marca (" + veiculo.getMarca() + "): ");
        String marca = scanner.nextLine();
        if (!marca.isEmpty()) veiculo.setMarca(marca);
        
        System.out.print("Novo modelo (" + veiculo.getModelo() + "): ");
        String modelo = scanner.nextLine();
        if (!modelo.isEmpty()) veiculo.setModelo(modelo);
        
        String anoStr = lerString("Novo ano (" + veiculo.getAno() + "): ");
        if (!anoStr.isEmpty()) veiculo.setAno(Integer.parseInt(anoStr));
        
        veiculoDAO.atualizar(veiculo);
    }
    
    private static void deletarVeiculo() {
        int id = lerInteiro("Digite o ID do veículo a deletar: ");
        veiculoDAO.deletar(id);
    }
    
    // ==================== MENU MECÂNICO ====================
    private static void menuMecanico() {
        int opcao;
        do {
            System.out.println("\n--- MENU MECÂNICO ---");
            System.out.println("1. Cadastrar Mecânico");
            System.out.println("2. Listar Mecânicos");
            System.out.println("3. Buscar Mecânico por ID");
            System.out.println("4. Atualizar Mecânico");
            System.out.println("5. Deletar Mecânico");
            System.out.println("0. Voltar");
            
            opcao = lerInteiro("Opção: ");
            
            switch (opcao) {
                case 1 -> cadastrarMecanico();
                case 2 -> listarMecanicos();
                case 3 -> buscarMecanico();
                case 4 -> atualizarMecanico();
                case 5 -> deletarMecanico();
                case 0 -> System.out.println("🔙 Voltando...");
                default -> System.out.println("❌ Opção inválida!");
            }
        } while (opcao != 0);
    }
    
    private static void cadastrarMecanico() {
        System.out.println("\n--- CADASTRAR MECÂNICO ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();
        System.out.print("Especialidade: ");
        String especialidade = scanner.nextLine();
        
        Mecanico mecanico = new Mecanico(nome, cpf, telefone, especialidade);
        mecanicoDAO.inserir(mecanico);
    }
    
    private static void listarMecanicos() {
        System.out.println("\n--- LISTA DE MECÂNICOS ---");
        List<Mecanico> mecanicos = mecanicoDAO.listarTodos();
        if (mecanicos.isEmpty()) {
            System.out.println("Nenhum mecânico cadastrado.");
        } else {
            for (Mecanico m : mecanicos) {
                System.out.println(m);
            }
        }
    }
    
    private static void buscarMecanico() {
        int id = lerInteiro("Digite o ID do mecânico: ");
        Mecanico mecanico = mecanicoDAO.buscarPorId(id);
        if (mecanico != null) {
            System.out.println(mecanico);
        } else {
            System.out.println("❌ Mecânico não encontrado.");
        }
    }
    
    private static void atualizarMecanico() {
        int id = lerInteiro("Digite o ID do mecânico a atualizar: ");
        Mecanico mecanico = mecanicoDAO.buscarPorId(id);
        if (mecanico == null) {
            System.out.println("❌ Mecânico não encontrado.");
            return;
        }
        
        System.out.println("Dados atuais: " + mecanico);
        System.out.println("Deixe em branco para manter o valor atual.");
        
        System.out.print("Novo nome (" + mecanico.getNome() + "): ");
        String nome = scanner.nextLine();
        if (!nome.isEmpty()) mecanico.setNome(nome);
        
        System.out.print("Novo telefone (" + mecanico.getTelefone() + "): ");
        String telefone = scanner.nextLine();
        if (!telefone.isEmpty()) mecanico.setTelefone(telefone);
        
        System.out.print("Nova especialidade (" + mecanico.getEspecialidade() + "): ");
        String especialidade = scanner.nextLine();
        if (!especialidade.isEmpty()) mecanico.setEspecialidade(especialidade);
        
        mecanicoDAO.atualizar(mecanico);
    }
    
    private static void deletarMecanico() {
        int id = lerInteiro("Digite o ID do mecânico a deletar: ");
        mecanicoDAO.deletar(id);
    }
    
    // ==================== MENU PEÇA ====================
    private static void menuPeca() {
        int opcao;
        do {
            System.out.println("\n--- MENU PEÇA ---");
            System.out.println("1. Cadastrar Peça");
            System.out.println("2. Listar Peças");
            System.out.println("3. Buscar Peça por ID");
            System.out.println("4. Atualizar Peça");
            System.out.println("5. Deletar Peça");
            System.out.println("0. Voltar");
            
            opcao = lerInteiro("Opção: ");
            
            switch (opcao) {
                case 1 -> cadastrarPeca();
                case 2 -> listarPecas();
                case 3 -> buscarPeca();
                case 4 -> atualizarPeca();
                case 5 -> deletarPeca();
                case 0 -> System.out.println("🔙 Voltando...");
                default -> System.out.println("❌ Opção inválida!");
            }
        } while (opcao != 0);
    }
    
    private static void cadastrarPeca() {
        System.out.println("\n--- CADASTRAR PEÇA ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();
        System.out.print("Preço: R$ ");
        double preco = lerDouble();
        System.out.print("Quantidade em estoque: ");
        int quantidade = lerInteiro("");
        
        Peca peca = new Peca(nome, descricao, preco, quantidade);
        pecaDAO.inserir(peca);
    }
    
    private static void listarPecas() {
        System.out.println("\n--- LISTA DE PEÇAS ---");
        List<Peca> pecas = pecaDAO.listarTodos();
        if (pecas.isEmpty()) {
            System.out.println("Nenhuma peça cadastrada.");
        } else {
            for (Peca p : pecas) {
                System.out.println(p);
            }
        }
    }
    
    private static void buscarPeca() {
        int id = lerInteiro("Digite o ID da peça: ");
        Peca peca = pecaDAO.buscarPorId(id);
        if (peca != null) {
            System.out.println(peca);
        } else {
            System.out.println("❌ Peça não encontrada.");
        }
    }
    
    private static void atualizarPeca() {
        int id = lerInteiro("Digite o ID da peça a atualizar: ");
        Peca peca = pecaDAO.buscarPorId(id);
        if (peca == null) {
            System.out.println("❌ Peça não encontrada.");
            return;
        }
        
        System.out.println("Dados atuais: " + peca);
        System.out.println("Deixe em branco para manter o valor atual.");
        
        System.out.print("Novo nome (" + peca.getNome() + "): ");
        String nome = scanner.nextLine();
        if (!nome.isEmpty()) peca.setNome(nome);
        
        System.out.print("Nova descrição (" + peca.getDescricao() + "): ");
        String descricao = scanner.nextLine();
        if (!descricao.isEmpty()) peca.setDescricao(descricao);
        
        String precoStr = lerString("Novo preço (R$ " + peca.getPreco() + "): ");
        if (!precoStr.isEmpty()) peca.setPreco(Double.parseDouble(precoStr));
        
        String qtdStr = lerString("Nova quantidade (" + peca.getQuantidadeEstoque() + "): ");
        if (!qtdStr.isEmpty()) peca.setQuantidadeEstoque(Integer.parseInt(qtdStr));
        
        pecaDAO.atualizar(peca);
    }
    
    private static void deletarPeca() {
        int id = lerInteiro("Digite o ID da peça a deletar: ");
        pecaDAO.deletar(id);
    }
    
    // ==================== MENU SERVIÇO ====================
    private static void menuServico() {
        int opcao;
        do {
            System.out.println("\n--- MENU SERVIÇO ---");
            System.out.println("1. Cadastrar Serviço");
            System.out.println("2. Listar Serviços");
            System.out.println("3. Buscar Serviço por ID");
            System.out.println("4. Atualizar Serviço");
            System.out.println("5. Deletar Serviço");
            System.out.println("0. Voltar");
            
            opcao = lerInteiro("Opção: ");
            
            switch (opcao) {
                case 1 -> cadastrarServico();
                case 2 -> listarServicos();
                case 3 -> buscarServico();
                case 4 -> atualizarServico();
                case 5 -> deletarServico();
                case 0 -> System.out.println("🔙 Voltando...");
                default -> System.out.println("❌ Opção inválida!");
            }
        } while (opcao != 0);
    }
    
    private static void cadastrarServico() {
        System.out.println("\n--- CADASTRAR SERVIÇO ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();
        System.out.print("Preço: R$ ");
        double preco = lerDouble();
        System.out.print("Tempo estimado: ");
        String tempo = scanner.nextLine();
        
        Servico servico = new Servico(nome, descricao, preco, tempo);
        servicoDAO.inserir(servico);
    }
    
    private static void listarServicos() {
        System.out.println("\n--- LISTA DE SERVIÇOS ---");
        List<Servico> servicos = servicoDAO.listarTodos();
        if (servicos.isEmpty()) {
            System.out.println("Nenhum serviço cadastrado.");
        } else {
            for (Servico s : servicos) {
                System.out.println(s);
            }
        }
    }
    
    private static void buscarServico() {
        int id = lerInteiro("Digite o ID do serviço: ");
        Servico servico = servicoDAO.buscarPorId(id);
        if (servico != null) {
            System.out.println(servico);
        } else {
            System.out.println("❌ Serviço não encontrado.");
        }
    }
    
    private static void atualizarServico() {
        int id = lerInteiro("Digite o ID do serviço a atualizar: ");
        Servico servico = servicoDAO.buscarPorId(id);
        if (servico == null) {
            System.out.println("❌ Serviço não encontrado.");
            return;
        }
        
        System.out.println("Dados atuais: " + servico);
        System.out.println("Deixe em branco para manter o valor atual.");
        
        System.out.print("Novo nome (" + servico.getNome() + "): ");
        String nome = scanner.nextLine();
        if (!nome.isEmpty()) servico.setNome(nome);
        
        System.out.print("Nova descrição (" + servico.getDescricao() + "): ");
        String descricao = scanner.nextLine();
        if (!descricao.isEmpty()) servico.setDescricao(descricao);
        
        String precoStr = lerString("Novo preço (R$ " + servico.getPreco() + "): ");
        if (!precoStr.isEmpty()) servico.setPreco(Double.parseDouble(precoStr));
        
        System.out.print("Novo tempo estimado (" + servico.getTempoEstimado() + "): ");
        String tempo = scanner.nextLine();
        if (!tempo.isEmpty()) servico.setTempoEstimado(tempo);
        
        servicoDAO.atualizar(servico);
    }
    
    private static void deletarServico() {
        int id = lerInteiro("Digite o ID do serviço a deletar: ");
        servicoDAO.deletar(id);
    }
    
    // ==================== MENU ORDEM DE SERVIÇO ====================
    private static void menuOrdemServico() {
        int opcao;
        do {
            System.out.println("\n--- MENU ORDEM DE SERVIÇO ---");
            System.out.println("1. Nova Ordem de Serviço");
            System.out.println("2. Listar Ordens");
            System.out.println("3. Buscar Ordem por ID");
            System.out.println("4. Atualizar Status");
            System.out.println("5. Deletar Ordem");
            System.out.println("0. Voltar");
            
            opcao = lerInteiro("Opção: ");
            
            switch (opcao) {
                case 1 -> novaOrdemServico();
                case 2 -> listarOrdens();
                case 3 -> buscarOrdem();
                case 4 -> atualizarStatusOrdem();
                case 5 -> deletarOrdem();
                case 0 -> System.out.println("🔙 Voltando...");
                default -> System.out.println("❌ Opção inválida!");
            }
        } while (opcao != 0);
    }
    
    private static void novaOrdemServico() {
        System.out.println("\n--- NOVA ORDEM DE SERVIÇO ---");
        
        // Listar veículos
        System.out.println("\nVeículos disponíveis:");
        listarVeiculos();
        int veiculoId = lerInteiro("ID do Veículo: ");
        Veiculo veiculo = veiculoDAO.buscarPorId(veiculoId);
        if (veiculo == null) {
            System.out.println("❌ Veículo não encontrado.");
            return;
        }
        
        // Listar mecânicos
        System.out.println("\nMecânicos disponíveis:");
        listarMecanicos();
        int mecanicoId = lerInteiro("ID do Mecânico responsável: ");
        Mecanico mecanico = mecanicoDAO.buscarPorId(mecanicoId);
        if (mecanico == null) {
            System.out.println("❌ Mecânico não encontrado.");
            return;
        }
        
        OrdemServico ordem = new OrdemServico("ABERTA", veiculo, mecanico);
        
        // Adicionar peças
        System.out.println("\n--- ADICIONAR PEÇAS (digite 0 para sair) ---");
        while (true) {
            listarPecas();
            int pecaId = lerInteiro("ID da Peça (0 para sair): ");
            if (pecaId == 0) break;
            
            Peca peca = pecaDAO.buscarPorId(pecaId);
            if (peca == null) {
                System.out.println("❌ Peça não encontrada.");
                continue;
            }
            
            int quantidade = lerInteiro("Quantidade: ");
            OrdemPeca itemPeca = new OrdemPeca(ordem, peca, quantidade);
            ordem.getPecas().add(itemPeca);
            System.out.println("✅ Peça adicionada!");
        }
        
        // Adicionar serviços
        System.out.println("\n--- ADICIONAR SERVIÇOS (digite 0 para sair) ---");
        while (true) {
            listarServicos();
            int servicoId = lerInteiro("ID do Serviço (0 para sair): ");
            if (servicoId == 0) break;
            
            Servico servico = servicoDAO.buscarPorId(servicoId);
            if (servico == null) {
                System.out.println("❌ Serviço não encontrado.");
                continue;
            }
            
            OrdemServicoItem itemServico = new OrdemServicoItem(ordem, servico);
            ordem.getServicos().add(itemServico);
            System.out.println("✅ Serviço adicionado!");
        }
        
        // Calcular valor total
        ordem.calcularValorTotal();
        System.out.println("\n💰 Valor total: R$ " + ordem.getValorTotal());
        
        String confirmar = lerString("Confirmar abertura da OS? (S/N): ");
        if (confirmar.equalsIgnoreCase("S")) {
            ordemDAO.inserir(ordem);
        } else {
            System.out.println("❌ Operação cancelada.");
        }
    }
    
    private static void listarOrdens() {
        System.out.println("\n--- LISTA DE ORDENS DE SERVIÇO ---");
        List<OrdemServico> ordens = ordemDAO.listarTodos();
        if (ordens.isEmpty()) {
            System.out.println("Nenhuma ordem cadastrada.");
        } else {
            for (OrdemServico os : ordens) {
                System.out.println(os);
            }
        }
    }
    
    private static void buscarOrdem() {
        int id = lerInteiro("Digite o ID da ordem: ");
        OrdemServico ordem = ordemDAO.buscarPorId(id);
        if (ordem != null) {
            System.out.println(ordem);
            System.out.println("\nPeças:");
            for (OrdemPeca op : ordem.getPecas()) {
                System.out.println("  - " + op.getPeca().getNome() + " x" + op.getQuantidade() + 
                                 " = R$ " + op.getSubtotal());
            }
            System.out.println("\nServiços:");
            for (OrdemServicoItem osi : ordem.getServicos()) {
                System.out.println("  - " + osi.getServico().getNome() + 
                                 " = R$ " + osi.getServico().getPreco());
            }
        } else {
            System.out.println("❌ Ordem não encontrada.");
        }
    }
    
    private static void atualizarStatusOrdem() {
        int id = lerInteiro("Digite o ID da ordem: ");
        OrdemServico ordem = ordemDAO.buscarPorId(id);
        if (ordem == null) {
            System.out.println("❌ Ordem não encontrada.");
            return;
        }
        
        System.out.println("Status atual: " + ordem.getStatus());
        System.out.println("Novos status: ABERTA, EM ANDAMENTO, CONCLUIDA, CANCELADA");
        String novoStatus = lerString("Novo status: ").toUpperCase();
        
        ordemDAO.atualizarStatus(id, novoStatus);
    }
    
    private static void deletarOrdem() {
        int id = lerInteiro("Digite o ID da ordem a deletar: ");
        ordemDAO.deletar(id);
    }
    
    // ==================== RELATÓRIOS ====================
    private static void relatorios() {
        int opcao;
        do {
            System.out.println("\n--- RELATÓRIOS ---");
            System.out.println("1. Clientes e seus Veículos");
            System.out.println("2. Ordens por Período");
            System.out.println("3. Ordens por Mecânico");
            System.out.println("4. Estoque de Peças");
            System.out.println("0. Voltar");
            
            opcao = lerInteiro("Opção: ");
            
            switch (opcao) {
                case 1 -> relatorioClientesVeiculos();
                case 2 -> relatorioOrdensPeriodo();
                case 3 -> relatorioOrdensMecanico();
                case 4 -> listarPecas();
                case 0 -> System.out.println("🔙 Voltando...");
                default -> System.out.println("❌ Opção inválida!");
            }
        } while (opcao != 0);
    }
    
    private static void relatorioClientesVeiculos() {
        System.out.println("\n--- CLIENTES E SEUS VEÍCULOS ---");
        List<Cliente> clientes = clienteDAO.listarTodos();
        for (Cliente c : clientes) {
            System.out.println("\n" + c);
            List<Veiculo> veiculos = veiculoDAO.buscarPorCliente(c.getClienteId());
            if (veiculos.isEmpty()) {
                System.out.println("  Nenhum veículo");
            } else {
                for (Veiculo v : veiculos) {
                    System.out.println("  → " + v.getMarca() + " " + v.getModelo() + 
                                     " (" + v.getPlaca() + ")");
                }
            }
        }
    }
    
    private static void relatorioOrdensPeriodo() {
        System.out.println("\n--- ORDENS POR PERÍODO ---");
        System.out.print("Data inicial (AAAA-MM-DD): ");
        String inicioStr = scanner.nextLine();
        System.out.print("Data final (AAAA-MM-DD): ");
        String fimStr = scanner.nextLine();
        
        try {
            LocalDate inicio = LocalDate.parse(inicioStr);
            LocalDate fim = LocalDate.parse(fimStr);
            
            List<OrdemServico> ordens = ordemDAO.buscarPorPeriodo(inicio, fim);
            if (ordens.isEmpty()) {
                System.out.println("Nenhuma ordem no período.");
            } else {
                double total = 0;
                for (OrdemServico os : ordens) {
                    System.out.println(os);
                    total += os.getValorTotal();
                }
                System.out.println("\n💰 Total no período: R$ " + total);
            }
        } catch (DateTimeParseException e) {
            System.out.println("❌ Data inválida! Use o formato AAAA-MM-DD");
        }
    }
    
    private static void relatorioOrdensMecanico() {
        listarMecanicos();
        // Implementar busca de ordens por mecânico
        System.out.println("🔧 Funcionalidade em desenvolvimento...");
    }
    
    // ==================== MÉTODOS AUXILIARES ====================
    private static int lerInteiro(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Digite um número válido!");
            }
        }
    }
    
    private static double lerDouble() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Digite um valor numérico válido!");
            }
        }
    }
    
    private static String lerString(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }
}