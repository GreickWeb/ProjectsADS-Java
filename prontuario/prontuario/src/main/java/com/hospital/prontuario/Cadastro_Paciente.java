package com.hospital.prontuario;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class Cadastro_Paciente {

    private LocalDate dateBirth;
    private sexo sexo;
    private String adress;
    private String phone;
    private String name;
    private String cpf;
    private historicoMedico historic;

//    @SuppressWarnings("unused")
//    private boolean isDateOfBirth(){
//        return this.getDataNascimento().isAfter(LocalDate.now());
//    }

}