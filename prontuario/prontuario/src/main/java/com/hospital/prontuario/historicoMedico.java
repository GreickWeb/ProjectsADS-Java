package com.hospital.prontuario;

import java.util.ArrayList;

public class historicoMedico {

    private ArrayList<String> doencas = new ArrayList<>();
    private ArrayList<String> alergias = new ArrayList<>();
    private ArrayList<String> medicamentos = new ArrayList<>();
    private ArrayList<String> cirurgias  = new ArrayList<>();
    private StringBuilder  observacoes = new StringBuilder();

    //---------------------------------------------------------

    public void adcionarDoenca(String dnc) { doencas.add(dnc); }
    public void adcionarAlergia(String alrg) { alergias.add(alrg); }
    public void adcionarMedicamento(String mdcmt) { medicamentos.add(mdcmt); }
    public void adcionarCirurgia(String crg) { cirurgias.add(crg); }
    public void adcionarObservacao(String obs) { observacoes.append("- ").append(obs).append("\n"); }

    //---------------------------------------------------------

    public void removerDoenca(String dnc) { doencas.remove(dnc); }
    public void removerAlergia(String alrg) { alergias.remove(alrg); }
    public void removerMedicamento(String mdcmt) { medicamentos.remove(mdcmt); }
    public void removerCirurgia(String crg) { cirurgias.remove(crg); }

    //---------------------------------------------------------

    public void listarHistorico() {
        System.out.println("=== HISTORICO MEDICO ===");
        System.out.println("Doencas: " + doencas);
        System.out.println("Alergias: " + alergias);
        System.out.println("Medicamentos: " + medicamentos);
        System.out.println("Cirurgias: " + cirurgias);
        System.out.println("Observa��es:");
        System.out.println(observacoes.toString());
    }
}
