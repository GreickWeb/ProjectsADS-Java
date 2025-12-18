package com.hospital.prontuario;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class ProntuarioApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opc = -1;

        while (opc != 0) {
            System.out.println("\n=== PRONTU�RIO ELETR�NICO ===");
            System.out.println("1 - Cadastrar paciente");
            System.out.println("2 - Listar pacientes");
            System.out.println("3 - Buscar paciente por CPF");
            System.out.println("4 - Remover paciente");
            System.out.println("5 - Adicionar informa��o ao hist�rico");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opc = sc.nextInt();
            sc.nextLine();

            switch (opc) {

                case 1 -> {
                    System.out.println("Cadastro de Paciente: ");


                    String nome;
                    while (true) {
                        System.out.print("Nome: ");
                        nome = sc.nextLine().trim();
                        if (!nome.isEmpty()) break;
                        System.out.println("O nome não pode estar vazio.");
                    }


                    String cpf;
                    while (true) {
                        System.out.print("CPF (somente números): ");
                        cpf = sc.nextLine().trim();

                        if (!cpf.matches("\\d{11}")) {
                            System.out.println("CPF inválido! Digite exatamente 11 números.");
                            continue;
                        }

                        if (ProntuarioEletronico.buscarPorCPF(cpf) != null) {
                            System.out.println("Já existe um paciente com este CPF.");
                            continue;
                        }

                        break;
                    }

                    LocalDate dataNascimento = null;
                    while (dataNascimento == null) {
                        try {
                            System.out.print("Data de nascimento (dd/MM/yyyy): ");
                            String dataStr = sc.nextLine();
                            dataNascimento = LocalDate.parse(dataStr, DateTimeFormatter.ofPattern("dd/MM/yyyy"));

                            if (dataNascimento.isAfter(LocalDate.now())) {
                                System.out.println("A data não pode ser no futuro.");
                                dataNascimento = null;
                            }

                        } catch (Exception e) {
                            System.out.println("Data inválida! Digite no formato dd/MM/yyyy.");
                        }
                    }


                    sexo sx = null;
                    while (sx == null) {
                        try {
                            System.out.print("Sexo (MASCULINO/FEMININO): ");
                            sx = sexo.valueOf(sc.nextLine().trim().toUpperCase());
                        } catch (Exception e) {
                            System.out.println("Sexo inválido! Digite MASCULINO ou FEMININO.");
                        }
                    }


                    String endereco;
                    while (true) {
                        System.out.print("Endereço: ");
                        endereco = sc.nextLine().trim();
                        if (!endereco.isEmpty()) break;
                        System.out.println("O endereço não pode estar vazio.");
                    }


                    String telefone;
                    while (true) {
                        System.out.print("Telefone (somente números): ");
                        telefone = sc.nextLine().trim();
                        if (telefone.matches("\\d{8,12}")) break;
                        System.out.println("Telefone inválido. Digite entre 8 e 12 números.");
                    }

                    historicoMedico historico = new historicoMedico();

                    Cadastro_Paciente paciente = new Cadastro_Paciente();
                    paciente.setName(nome);
                    paciente.setCpf(cpf);
                    paciente.setDateBirth(dataNascimento);
                    paciente.setSexo(sx);
                    paciente.setAdress(endereco);
                    paciente.setPhone(telefone);
                    paciente.setHistoric(historico);

                    ProntuarioEletronico.adiconarPaciente(paciente);
                    System.out.println("Paciente cadastrado com sucesso!");
                }

                case 2 -> {
                    System.out.println("\n=== Lista de Pacientes ===");
                    ProntuarioEletronico.listarPacientes();
                }

                case 3 -> {
                    System.out.print("Digite o CPF para buscar: ");
                    String cpfBusca = sc.nextLine();

                    Cadastro_Paciente encontrado = ProntuarioEletronico.buscarPorCPF(cpfBusca);

                    if (encontrado != null) {
                        System.out.println("\n=== Paciente Encontrado ===");
                        System.out.println("Nome: " + encontrado.getName());
                        System.out.println("CPF: " + encontrado.getCpf());
                        System.out.println("Nascimento: " + encontrado.getDateBirth());
                        System.out.println("Sexo: " + encontrado.getSexo());
                        System.out.println("Endere�o: " + encontrado.getAdress());
                        System.out.println("Telefone: " + encontrado.getPhone());
                        encontrado.getHistoric().listarHistorico();
                    }
                }

                case 4 -> {
                    System.out.print("CPF do paciente a remover: ");
                    String cpfRemover = sc.nextLine();
                    ProntuarioEletronico.removerPaciente(cpfRemover);
                }

                case 5 -> {

                    System.out.print("CPF do paciente: ");
                    String cpfHist = sc.nextLine();

                    Cadastro_Paciente pac = ProntuarioEletronico.buscarPorCPF(cpfHist);

                    if (pac == null) {
                        System.out.println("Paciente não encontrado.");
                        break;
                    }

                    historicoMedico historicoo = pac.getHistoric();

                    int opHist = -1;

                    while (opHist != 0) {

                        System.out.println("\n=== HISTÓRICO MÉDICO ===");
                        System.out.println("1 - Adicionar doença");
                        System.out.println("2 - Adicionar alergia");
                        System.out.println("3 - Adicionar medicamento");
                        System.out.println("4 - Adicionar cirurgia");
                        System.out.println("5 - Adicionar observação");
                        System.out.println("0 - Voltar ao menu principal");
                        System.out.print("Escolha: ");
                        opHist = sc.nextInt();
                        sc.nextLine();

                        if (opHist == 0) {
                            System.out.println("Retornando ao menu principal...");
                            break;
                        }

                        System.out.print("Digite a informação: ");
                        String info = sc.nextLine();

                        switch (opHist) {
                            case 1 -> historicoo.adcionarDoenca(info);
                            case 2 -> historicoo.adcionarAlergia(info);
                            case 3 -> historicoo.adcionarMedicamento(info);
                            case 4 -> historicoo.adcionarCirurgia(info);
                            case 5 -> historicoo.adcionarObservacao(info);
                            default -> System.out.println("Opção inválida.");
                        }

                        System.out.println("Informação adicionada com sucesso!");
                    }
                }


                case 0 -> System.out.println("Encerrando o sistema...");

                default -> System.out.println("Opção inválida.");
            }
        }

        sc.close();
    }
}
