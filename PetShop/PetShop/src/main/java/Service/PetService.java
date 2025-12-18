package Service;

import Entity.Pet;
import Repository.PetRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class PetService {

    private PetRepository petRepository;

    public List<Pet> listarTodos() {
        return petRepository.findAll();
    }

    public Optional<Pet> buscarPorId(Long id) {
        return petRepository.findById(id);
    }

    public Pet cadastrar(Pet pet) {
        return petRepository.save(pet);
    }

    public Pet atualizar(Long id, Pet pet) {
        pet.setId(id);
        return petRepository.save(pet);
    }

    public void remover(Long id) {
        petRepository.deleteById(id);
    }
}