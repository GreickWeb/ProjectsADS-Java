package Controller;

import Entity.Pet;

import Service.PetService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
@AllArgsConstructor
public class Cliente {

    private PetService petService;

    @PutMapping("/update/{id}")
    public Pet update(@PathVariable long id, @RequestBody Pet pet) {
        return petService.atualizar(id, pet);
    }
}

