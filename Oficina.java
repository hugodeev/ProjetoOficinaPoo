
import java.util.Scanner;

public class Oficina {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Vetores básicos
        String[] clientes = new String[10];
        String[] cpfs = new String[10];
        int qtdClientes = 0;
        
        String[] veiculos = new String[10];
        String[] placas = new String[10];
        int qtdVeiculos = 0;
        
        boolean rodando = true;
        
        System.out.println("=== SISTEMA OFICINA ===");
        
        while (rodando) {
            System.out.println("\nMENU:");
            System.out.println("1. Cadastrar Cliente");
            System.out.println("2. Listar Clientes");
            System.out.println("3. Cadastrar Veículo");
            System.out.println("4. Listar Veículos");
            System.out.println("5. Serviços Disponíveis");
            System.out.println("0. Sair");
            System.out.print("Opção: ");
            
            int op = sc.nextInt();
            sc.nextLine(); // Limpar buffer
            
            switch (op) {
                case 1:
                    if (qtdClientes < 10) {
                        System.out.print("Nome: ");
                        clientes[qtdClientes] = sc.nextLine();
                        System.out.print("CPF: ");
                        cpfs[qtdClientes] = sc.nextLine();
                        qtdClientes++;
                        System.out.println("Cliente cadastrado!");
                    } else {
                        System.out.println("Limite de clientes atingido!");
                    }
                    break;
                    
                case 2:
                    System.out.println("\nCLIENTES:");
                    for (int i = 0; i < qtdClientes; i++) {
                        System.out.println((i+1) + ". " + clientes[i] + " - CPF: " + cpfs[i]);
                    }
                    break;
                    
                case 3:
                    if (qtdVeiculos < 10) {
                        System.out.print("Modelo: ");
                        veiculos[qtdVeiculos] = sc.nextLine();
                        System.out.print("Placa: ");
                        placas[qtdVeiculos] = sc.nextLine();
                        qtdVeiculos++;
                        System.out.println("Veículo cadastrado!");
                    } else {
                        System.out.println("Limite de veículos atingido!");
                    }
                    break;
                    
                case 4:
                    System.out.println("\nVEÍCULOS:");
                    for (int i = 0; i < qtdVeiculos; i++) {
                        System.out.println((i+1) + ". " + veiculos[i] + " - Placa: " + placas[i]);
                    }
                    break;
                    
                case 5:
                    System.out.println("\nSERVIÇOS:");
                    System.out.println("1. Troca de óleo - R$ 120,00");
                    System.out.println("2. Alinhamento - R$ 80,00");
                    System.out.println("3. Balanceamento - R$ 60,00");
                    System.out.println("4. Pastilhas de freio - R$ 200,00");
                    break;
                    
                case 0:
                    rodando = false;
                    System.out.println("Saindo...");
                    break;
                    
                default:
                    System.out.println("Opção inválida!");
            }
        }
        
        sc.close();
    }
}