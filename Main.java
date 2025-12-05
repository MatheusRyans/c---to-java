import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void menuPricipal() {
        System.out.println("1. Cadastros");
        System.out.println("2. Registrar Locação (id, cnh, placa, data_locado, data_entregue, dias)");
        System.out.println("3. Registrar Entrega do Veiculo (id, data_entrega, total)");
        System.out.println("4. Relatórios");
        System.out.println("5. Sair");

    }

    public static void menuCadastro() {
        System.out.println("1. Cadastrar Veiculo (placa, modelo, ano, valor, status(locado/livre)");
        System.out.println("2.  Cadastrar Cliente (CNH, nome, telefone)");
        System.out.println("3. Menu Principal");
    }

    public static void menuRelatorio() {
        System.out.println("1. Exibir o maior Valor do carro locado");
        System.out.println("2. Exibir o menor Valor do carro locado");
        System.out.println("3. Exibir todos os carros locados");
        System.out.println("4. Menu Principal");

    }

    public static void addCarro(Scanner sc, ArrayList<Carro> listaCarros) {
        sc.nextLine();

        System.out.println("Informe a placa do veículo: ");
        String placa = sc.nextLine();
        System.out.println("Informe o modelo do veículo: ");
        String modelo = sc.nextLine();
        System.out.println("Informe o ano do veículo: ");
        String ano = sc.nextLine();
        System.out.println("Informe o valor da diária do carro: ");
        double diaria = sc.nextDouble();
        

        Carro novoCarro = new Carro(placa, modelo, ano, diaria, "Livre");
        listaCarros.add(novoCarro);
        System.out.println("✅ Carro " + modelo + " (" + placa + ") cadastrado com sucesso!");
        sc.nextLine();

    }

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        ArrayList<Carro> listaCarros = new ArrayList<>();
        ArrayList<Cliente> listaClientes = new ArrayList<>();
        ArrayList<Aluguel> listaAluguel = new ArrayList<>();

        int op = 0;
        do {
            menuPricipal();
            op = sc.nextInt();

            switch (op) {
                case 1:
                    int opCadastro = 0;
                    do {
                        menuCadastro();
                        opCadastro = sc.nextInt();

                        switch (opCadastro) {
                            case 1:
                                addCarro(sc, listaCarros);
                                break;

                            default:
                                break;
                        }
                    } while (opCadastro != 3);
                    break;

                default:
                    System.out.println(" ❌ Selecione uma opção válida !!!");
                    break;
            }

        } while (op != 5);

        sc.close();
    }
}