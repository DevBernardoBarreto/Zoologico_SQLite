
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HabitatDAO habitatDAO = new HabitatDAO();
        AnimalDAO animalDAO = new AnimalDAO();
        FuncionarioDAO funcDAO = new FuncionarioDAO();
        AlimentacaoDAO alimDAO = new AlimentacaoDAO();
        CuidaDAO cuidaDAO = new CuidaDAO();

        int opc;
        do {
            System.out.println("\n=== ZOO - MENU PRINCIPAL ===");
            System.out.println("1 - Gerenciar Animais");
            System.out.println("2 - Gerenciar Habitats");
            System.out.println("3 - Gerenciar Funcionarios");
            System.out.println("4 - Alimentacao");
            System.out.println("5 - Atribuir Cuidador");
            System.out.println("0 - Sair");
            System.out.print("Opcao: ");
            while (!sc.hasNextInt()) sc.nextLine();
            opc = sc.nextInt(); sc.nextLine();

            switch (opc) {
                case 1 -> menuAnimais(sc, animalDAO, habitatDAO);
                case 2 -> menuHabitats(sc, habitatDAO);
                case 3 -> menuFuncionarios(sc, funcDAO);
                case 4 -> menuAlimentacao(sc, alimDAO, animalDAO);
                case 5 -> {
                    System.out.println("Lista de animais:"); animalDAO.listar().forEach(System.out::println);
                    System.out.println("Lista de funcionarios:"); funcDAO.listar().forEach(System.out::println);
                    System.out.print("ID do animal: "); int aid = sc.nextInt(); sc.nextLine();
                    System.out.print("ID do funcionario: "); int fid = sc.nextInt(); sc.nextLine();
                    cuidaDAO.atribuir(aid, fid);
                }
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opcao invalida.");
            }

        } while (opc != 0);

        sc.close();
    }

    private static void menuAnimais(Scanner sc, AnimalDAO animalDAO, HabitatDAO habitatDAO) {
        int op;
        do {
            System.out.println("\n--- Animais ---");
            System.out.println("1 - Inserir");
            System.out.println("2 - Listar");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Deletar");
            System.out.println("0 - Voltar");
            System.out.print("Opcao: ");
            while (!sc.hasNextInt()) sc.nextLine();
            op = sc.nextInt(); sc.nextLine();
            switch (op) {
                case 1 -> {
                    System.out.print("Nome: "); String nome = sc.nextLine();
                    System.out.print("Especie: "); String esp = sc.nextLine();
                    System.out.print("Data Nasc (yyyy-mm-dd): "); String dn = sc.nextLine();
                    System.out.print("Sexo (M/F): "); String sx = sc.nextLine();
                    System.out.println("Habitats:"); habitatDAO.listar().forEach(System.out::println);
                    System.out.print("Habitat ID: "); int hid = sc.nextInt(); sc.nextLine();
                    animalDAO.inserir(new Animal(nome, esp, dn, sx, hid));
                }
                case 2 -> animalDAO.listar().forEach(System.out::println);
                case 3 -> {
                    System.out.print("ID do animal: "); int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Nome: "); String nome = sc.nextLine();
                    System.out.print("Especie: "); String esp = sc.nextLine();
                    System.out.print("Data Nasc: "); String dn = sc.nextLine();
                    System.out.print("Sexo: "); String sx = sc.nextLine();
                    System.out.println("Habitats:"); habitatDAO.listar().forEach(System.out::println);
                    System.out.print("Habitat ID: "); int hid = sc.nextInt(); sc.nextLine();
                    animalDAO.atualizar(new Animal(id, nome, esp, dn, sx, hid));
                }
                case 4 -> {
                    System.out.print("ID do animal a deletar: "); int id = sc.nextInt(); sc.nextLine();
                    animalDAO.deletar(id);
                }
                case 0 -> {}
                default -> System.out.println("Opcao invalida.");
            }
        } while (op != 0);
    }

    private static void menuHabitats(Scanner sc, HabitatDAO dao) {
        int op;
        do {
            System.out.println("\n--- Habitats ---");
            System.out.println("1 - Inserir");
            System.out.println("2 - Listar");
            System.out.println("0 - Voltar");
            System.out.print("Opcao: ");
            while (!sc.hasNextInt()) sc.nextLine();
            op = sc.nextInt(); sc.nextLine();
            switch (op) {
                case 1 -> {
                    System.out.print("Nome: "); String nome = sc.nextLine();
                    System.out.print("Tipo ambiente: "); String tipo = sc.nextLine();
                    System.out.print("Area m2: "); double area = Double.parseDouble(sc.nextLine());
                    System.out.print("Capacidade max: "); int cap = Integer.parseInt(sc.nextLine());
                    dao.inserir(new Habitat(nome,tipo,area,cap));
                }
                case 2 -> dao.listar().forEach(System.out::println);
                case 0 -> {}
                default -> System.out.println("Opcao invalida.");
            }
        } while (op != 0);
    }

    private static void menuFuncionarios(Scanner sc, FuncionarioDAO dao) {
        int op;
        do {
            System.out.println("\n--- Funcionarios ---");
            System.out.println("1 - Inserir");
            System.out.println("2 - Listar");
            System.out.println("0 - Voltar");
            System.out.print("Opcao: ");
            while (!sc.hasNextInt()) sc.nextLine();
            op = sc.nextInt(); sc.nextLine();
            switch (op) {
                case 1 -> {
                    System.out.print("Nome: "); String nome = sc.nextLine();
                    System.out.print("Cargo: "); String cargo = sc.nextLine();
                    System.out.print("Data contratacao: "); String dt = sc.nextLine();
                    System.out.print("Salario: "); double sal = Double.parseDouble(sc.nextLine());
                    dao.inserir(new Funcionario(nome,cargo,dt,sal));
                }
                case 2 -> dao.listar().forEach(System.out::println);
                case 0 -> {}
                default -> System.out.println("Opcao invalida.");
            }
        } while (op != 0);
    }

    private static void menuAlimentacao(Scanner sc, AlimentacaoDAO dao, AnimalDAO animalDAO) {
        int op;
        do {
            System.out.println("\n--- Alimentacao ---");
            System.out.println("1 - Inserir registro");
            System.out.println("2 - Listar");
            System.out.println("0 - Voltar");
            System.out.print("Opcao: ");
            while (!sc.hasNextInt()) sc.nextLine();
            op = sc.nextInt(); sc.nextLine();
            switch (op) {
                case 1 -> {
                    System.out.println("Animais:"); animalDAO.listar().forEach(System.out::println);
                    System.out.print("Animal ID: "); int aid = sc.nextInt(); sc.nextLine();
                    System.out.print("Tipo alimento: "); String tipo = sc.nextLine();
                    System.out.print("Quantidade (g): "); double q = Double.parseDouble(sc.nextLine());
                    System.out.print("Horario (HH:MM): "); String horario = sc.nextLine();
                    dao.inserir(new Alimentacao(aid,tipo,q,horario));
                }
                case 2 -> dao.listar().forEach(System.out::println);
                case 0 -> {}
                default -> System.out.println("Opcao invalida.");
            }
        } while (op != 0);
    }
}
