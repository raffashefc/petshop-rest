package com.elastech.petshop.controller;

import com.elastech.petshop.model.Pet;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pets")
public class PetController {

    // 1. GET /pets
    @GetMapping
    public String boasVindas() {
        return "Bem-vinda ao Pet Shop Elas Tech!";
    }

    // 2. GET /pets/horario
    @GetMapping("/horario")
    public String horario() {
        return "Abrimos de segunda a sábado, das 8h às 18h.";
    }

    // 3. GET /pets/destaque -> devolve um objeto, que o Jackson vira JSON
    @GetMapping("/destaque")
    public Pet destaque() {
        return new Pet("Thor", "Cachorro", 3);
    }

    // 4. GET /pets/adotar/{nome} -> o nome vem no caminho (path variable)
    @GetMapping("/adotar/{nome}")
    public String adotar(@PathVariable String nome) {
        return "Parabéns! Você adotou " + nome + "!";
    }

    // 5. GET /pets/banho?pet=Mel -> o nome vem depois do ? (query param), opcional
    @GetMapping("/banho")
    public String banho(@RequestParam(defaultValue = "Seu pet") String pet) {
        return pet + " está tomando banho!";
    }

    // 6. GET /pets/novo/{nome} -> um gato filhote com o nome do caminho
    @GetMapping("/novo/{nome}")
    public Pet novo(@PathVariable String nome) {
        return new Pet(nome, "Gato", 1);
    }

    // 7. GET /pets/idade-humana?anos=3
    // Sem defaultValue o parâmetro é obrigatório: sem ?anos= a resposta é 400.
    @GetMapping("/idade-humana")
    public String idadeHumana(@RequestParam int anos) {
        int humanos = anos * 7;
        return anos + " anos de pet equivalem a " + humanos + " anos humanos!";
    }

    // Desafio: GET /pets/consulta?pet=Luna&vet=Carla -> dois query params separados por &
    @GetMapping("/consulta")
    public String consulta(@RequestParam String pet, @RequestParam String vet) {
        return pet + " tem consulta com a Dra. " + vet + "!";
    }
}
