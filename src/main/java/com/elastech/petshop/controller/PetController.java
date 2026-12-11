package com.elastech.petshop.controller;

import com.elastech.petshop.model.Pet;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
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
}
