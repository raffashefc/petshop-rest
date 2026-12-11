package com.elastech.petshop.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// Confere todas as rotas da atividade, como se fosse o navegador chamando.
@WebMvcTest(PetController.class)
class PetControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void boasVindas() throws Exception {
        mvc.perform(get("/pets"))
                .andExpect(status().isOk())
                .andExpect(content().string("Bem-vinda ao Pet Shop Elas Tech!"));
    }

    @Test
    void horario() throws Exception {
        mvc.perform(get("/pets/horario"))
                .andExpect(content().string("Abrimos de segunda a sábado, das 8h às 18h."));
    }

    @Test
    void destaqueVoltaOThorEmJson() throws Exception {
        mvc.perform(get("/pets/destaque"))
                .andExpect(jsonPath("$.nome").value("Thor"))
                .andExpect(jsonPath("$.especie").value("Cachorro"))
                .andExpect(jsonPath("$.idade").value(3));
    }

    @Test
    void adotarUsaONomeDoCaminho() throws Exception {
        mvc.perform(get("/pets/adotar/Luna"))
                .andExpect(content().string("Parabéns! Você adotou Luna!"));
    }

    @Test
    void banhoComESemNome() throws Exception {
        mvc.perform(get("/pets/banho").param("pet", "Mel"))
                .andExpect(content().string("Mel está tomando banho!"));
        mvc.perform(get("/pets/banho"))
                .andExpect(content().string("Seu pet está tomando banho!"));
    }

    @Test
    void novoGatoFilhote() throws Exception {
        mvc.perform(get("/pets/novo/Frajola"))
                .andExpect(jsonPath("$.nome").value("Frajola"))
                .andExpect(jsonPath("$.especie").value("Gato"))
                .andExpect(jsonPath("$.idade").value(1));
    }

    @Test
    void idadeHumana() throws Exception {
        mvc.perform(get("/pets/idade-humana").param("anos", "3"))
                .andExpect(content().string("3 anos de pet equivalem a 21 anos humanos!"));
    }

    @Test
    void idadeHumanaSemAnosDa400() throws Exception {
        mvc.perform(get("/pets/idade-humana"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void consultaComDoisParametros() throws Exception {
        mvc.perform(get("/pets/consulta").param("pet", "Luna").param("vet", "Carla"))
                .andExpect(content().string("Luna tem consulta com a Dra. Carla!"));
    }
}
