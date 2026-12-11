# Pet Shop REST

API pequena em Spring Boot feita na trilha Elas Tech para treinar rotas GET e as três formas de uma rota receber dados: sem parâmetro, por **path variable** e por **query param**.

**Stack:** Java 21 · Spring Boot 3.5 · Spring Web · JUnit 5 + MockMvc

## Demonstração

![Demonstração da API](docs/demonstracao.gif)

## Como rodar

```powershell
git clone https://github.com/raffashefc/petshop-rest.git
```

Abra a pasta no IntelliJ ou no VS Code (com o Extension Pack for Java) e rode `PetshopApplication`. A API sobe em http://localhost:8080/pets.

Pelo terminal, com Maven instalado: `mvn spring-boot:run`. Testes: `mvn test`.

## Rotas

| Rota | Exemplo | Resposta |
|---|---|---|
| `GET /pets` | `/pets` | mensagem de boas-vindas |
| `GET /pets/horario` | `/pets/horario` | horário de funcionamento |
| `GET /pets/destaque` | `/pets/destaque` | o pet em destaque, em JSON |
| `GET /pets/adotar/{nome}` | `/pets/adotar/Luna` | mensagem de adoção |
| `GET /pets/novo/{nome}` | `/pets/novo/Mia` | um gato filhote com esse nome, em JSON |
| `GET /pets/banho?pet=` | `/pets/banho?pet=Mel` | aviso do banho (sem `pet`, usa "Seu pet") |
| `GET /pets/idade-humana?anos=` | `/pets/idade-humana?anos=3` | idade em anos humanos (sem `anos`, responde 400) |
| `GET /pets/consulta?pet=&vet=` | `/pets/consulta?pet=Luna&vet=Carla` | agendamento com dois parâmetros |

O passo a passo completo está em [DOC.md](DOC.md).
