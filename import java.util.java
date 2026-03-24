import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Usuario {
    private String nome;
    private String email;

    public Usuario(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " | E-mail: " + email;
    }
}

public class SistemaCadastro {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Usuario> listaUsuarios = new ArrayList<>();
        int opcao = 0;

        while (opcao != 3) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Cadastrar Usuário");
            System.out.println("2. Listar Usuários");
            System.out.println("3. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); 

            if (opcao == 1) {
                System.out.print("Digite o nome: ");
                String nome = scanner.nextLine();
                System.out.print("Digite o e-mail: ");
                String email = scanner.nextLine();
                listaUsuarios.add(new Usuario(nome, email));
                System.out.println("Usuário cadastrado com sucesso!");
            } else if (opcao == 2) {
                System.out.println("\n--- Usuários Cadastrados ---");
                if (listaUsuarios.isEmpty()) {
                    System.out.println("Nenhum usuário cadastrado.");
                } else {
                    for (Usuario u : listaUsuarios) {
                        System.out.println(u.toString());
                    }
                }
            }
        }
        System.out.println("Sistema encerrado.");
        scanner.close();
    }
}