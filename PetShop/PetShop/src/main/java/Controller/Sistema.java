package Controller;


import Entity.Pet;

import Service.PetService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/admin")
public class Sistema {

    private PetService petService;

    @GetMapping("/listartodos")
    public List<Pet> listarTodos() {
        return petService.listarTodos();
    }

    @GetMapping("/listar/{id}")
    public Pet listarId(@PathVariable Long id) {
        return petService.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Pet não encontrado"));
    }

    @PostMapping("/singUp")
    public Pet singUp(@RequestBody Pet pet) {
        return petService.cadastrar(pet);
    }

    @PutMapping("/update/{id}")
    public Pet update(@PathVariable Long id, @RequestBody Pet pet) {
        return petService.atualizar(id, pet);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        petService.remover(id);
        return ResponseEntity.ok("Deletado com sucesso");
    }
}
