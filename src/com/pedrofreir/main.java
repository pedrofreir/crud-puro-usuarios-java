package com.pedrofreir;

import com.pedrofreir.database.DatabaseConnection;
import com.pedrofreir.models.User;
import com.pedrofreir.services.UserService;

import java.util.Scanner;

public class main {
    public static void main(String[] args){
        DatabaseConnection.createTables();
        var userService = new UserService();

        Scanner scanner = new Scanner(System.in);

        while (true){
            System.out.println("\n=== CRUD USUÁRIOS ===");
            System.out.println("1. Criar usuário");
            System.out.println("2. Listar usuários");
            System.out.println("3. Obter usuário");
            System.out.println("4. Atualizar usuário");
            System.out.println("5. Deletar usuário");
            System.out.println("6. Sair");
            System.out.print("Escolha: ");

            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao){
                case 1:
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Senha: ");
                    String senha = scanner.nextLine();

                    userService.criarUsuarios(nome, email, senha);
                    break;

                case 2:
                    var usuarios = userService.listarUsuarios();
                    for (User u : usuarios){
                        System.out.println("ID: "+u.getId() + " - " + u.getNome() + " - " + u.getEmail());
                    }
                    break;

                case 3:
                    System.out.print("ID: ");
                    int idBuscar = scanner.nextInt();

                    var user = userService.obterUsuario(idBuscar);
                    if (user != null){
                        System.out.println("ID: " + user.getId() + "\n Nome: " + user.getNome() + " \n Email: " + user.getEmail());
                    } else {
                        System.out.println("Usuário não encontrado!");
                    }
                    break;

                case 4:
                    System.out.print("ID: ");
                    int idAtualizar = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Novo nome: ");
                    String novoNome= scanner.nextLine();
                    System.out.print("Novo email: ");
                    String novoEmail = scanner.nextLine();

                    userService.atualizarUsuario(idAtualizar, novoNome, novoEmail);
                    break;

                case 5:
                    System.out.print("ID: ");
                    int idDeletar = scanner.nextInt();

                    userService.deletarUsuario(idDeletar);
                    break;

                case 6:
                    System.out.println("Saindo...");
                    scanner.close();
                    return;

                default:
                    System.out.println("opção Inválida");
            }
        }
    }

}
