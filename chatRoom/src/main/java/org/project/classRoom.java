package org.project;


import org.project.entity.message;
import org.project.entity.user;
import org.project.repository.userRepository;
import org.project.service.chatService;
import org.project.validations.emailValidator;

import java.util.List;
import java.util.Scanner;

public class classRoom {

    private final userRepository userOfRepository = new userRepository();
    private final chatService chatzinhoService = new chatService(userOfRepository);
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        classRoom app = new classRoom();
        app.start();
    }

    public void start() {
        printHeader();
        while (true) {
            System.out.println("\nEscolha uma opção:");
            System.out.println("1 - Login");
            System.out.println("2 - Listar usuários logados");
            System.out.println("3 - Enviar mensagem");
            System.out.println("4 - Ver histórico de mensagens entre dois usuários");
            System.out.println("5 - Logout");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            String opt = scanner.nextLine().trim();

            switch (opt) {
                case "1" -> handleLogin();
                case "2" -> handleListUsers();
                case "3" -> handleSendMessage();
                case "4" -> handleShowHistory();
                case "5" -> handleLogout();
                case "0" -> {
                    System.out.println("Encerrando SalaChat. Até logo.");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }

    private void printHeader() {
        System.out.println("=================================");
        System.out.println("        SalaChat - Console       ");
        System.out.println("=================================");
    }

    private void handleLogin() {

        System.out.print("Nome de usuário: ");
        String username = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();

        if (!emailValidator.isValid(email)) {
            System.out.println("Email inválido.");
            return;
        }

        user user;
        try {
            user = new user(username, email);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return;
        }

        boolean success = userOfRepository.login(user);

        if (success) {
            System.out.println("Login realizado com sucesso.");
            System.out.println("Usuários logados: " + userOfRepository.count() + "/10");
        } else {
            System.out.println("Login falhou (usuário duplicado ou limite atingido).");
        }
    }

    private void handleListUsers() {
        List<user> users = userOfRepository.listLoggedUsers();

        if (users.isEmpty()) {
            System.out.println("Nenhum usuário logado.");
            return;
        }

        users.forEach(u ->
                System.out.println(" - " + u.getUsername() + " (" + u.getEmail() + ")"));
    }

    private void handleSendMessage() {

        System.out.print("Remetente: ");
        String sender = scanner.nextLine().trim();

        if (userOfRepository.findByUsername(sender).isEmpty()) {
            System.out.println("Remetente não está logado.");
            return;
        }

        System.out.print("Destinatário: ");
        String recipient = scanner.nextLine().trim();


        if (sender.equals(recipient)) {
            System.out.println("Você não pode enviar mensagem para você mesmo.");
            return;
        }

        if (userOfRepository.findByUsername(recipient).isEmpty()) {
            System.out.println("Destinatário não está logado.");
            return;
        }

        System.out.print("Mensagem: ");
        String content = scanner.nextLine().trim();

        boolean sent = chatzinhoService.sendMessage(sender, recipient, content);

        System.out.println(sent
                ? "Mensagem enviada."
                : "Falha ao enviar mensagem.");
    }


    private void handleShowHistory() {

        System.out.print("Usuário A: ");
        String a = scanner.nextLine().trim();

        System.out.print("Usuário B: ");
        String b = scanner.nextLine().trim();

        List<message> history = chatzinhoService.getMessagesBetween(a, b);

        if (history.isEmpty()) {
            System.out.println("Nenhuma mensagem encontrada.");
            return;
        }

        history.forEach(System.out::println);
    }

    private void handleLogout() {
        System.out.print("Usuário para logout: ");
        String username = scanner.nextLine().trim();

        boolean ok = userOfRepository.logout(username);

        System.out.println(ok
                ? "Logout realizado."
                : "Usuário não encontrado.");
    }
}
