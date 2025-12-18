package Model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@ToString
public class Animal {

    private final String nome;
    private final String especie;
    private final String raca;
}
